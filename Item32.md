### (Java 7) Item 32: Generics와 가변인자(varargs) 를 적절하게 결합하라.
( non-refiable 타입은 런타임에 컴파일타임에서보다 적은 정보를 가지고 있다. 대부분의 Generic이나 타입 파라미터가 이에 해당)

non-refiable 타입이  가변인자로 오면 컴파일 경고가 뜬다.

```
warning: [unchecked] Possible heap pollution from parameterized vararg type List<String>
```

#### 문제 사례
가변인자로 인해 캐스팅하는 코드가 없어도 ClassCastException이 발생하는 경우

##### 배열에 값 저장
```java
	// Mixing generics and varargs can violate type safety!
	static void dangerous(List<String>... stringLists) {
		List<Integer> intList = List.of(42);
		Object[] objects = stringLists;
		objects[0] = intList; // Heap pollution
		String s = stringLists[0].get(0); // ClassCastException
	}
```

##### 배열 노출

```java
	// UNSAFE - Exposes a reference to its generic parameter array!
	static <T> T[] toArray(T... args) {
		return args;
	}

	static <T> T[] pickTwo(T a, T b, T c) {
		switch (ThreadLocalRandom.current().nextInt(3)) {
			case 0:
				return toArray(a, b);
			case 1:
				return toArray(a, c);
			case 2:
				return toArray(b, c);
		}
		throw new AssertionError(); // Can't get here
	}

	public static void main(String[] args) {
		String[] attributes = pickTwo("Good", "Fast", "Cheap");
	}

```

```
Exception in thread "main" java.lang.ClassCastException: java.base/[Ljava.lang.Object; cannot be cast to java.base/[Ljava.lang.String;
```

가변인자 대신 List를 이용해서 안전하게 할 수 있다.

```java
	static <T> List<T> pickTwo(T a, T b, T c) {
		switch (ThreadLocalRandom.current().nextInt(3)) {
			case 0:
				return List.of(a, b);
			case 1:
				return List.of(a, c);
			case 2:
				return List.of(b, c);
		}
		throw new AssertionError(); // Can't get here
	}

	public static void main(String[] args) {
		List<String> attributes = pickTwo("Good", "Fast", "Cheap");
	}
```

#### 유용한 경우
Generic , 타입파라미터와 가변인자를 함께 쓰는 것이 유용한 경우

- `Arrays.asList(T .. a)`
- `Collections.addAll(Collection<? superT> c, T ... elements)`
- `EnumSet.of(E first, E ... rest)`

#### `@SafeVarsgs`
Java7 이전에는 Generic 가변인자 파라미터가 있는 메서드를 호출할때마다 `@SupressWarnings("unchecked")`를 선언해야 했다.
- `@SafeVarags` 를 쓰면 메서드 저자가 안전하다는 것을 표시할 수 있다.
	- 컴파일러가 경고하지 않는다.
- 안전하게 사용하고 `@SafeVarags`을 붙여라
- 어떻게 써야 안전한가? : 가변인자를 배열로 재변환하지 않기
	- 배열로 전환된 가변인자에 다른 값을 저장하지 않기
	- 배열을 밖으로 노출하지 않기
-  `@SafeVarags`는 overriding 할 수 없는 경우메나 붙일수 있다.
	- Java8에서는 static 메서드와 final 인스턴스 메서드에만
	- java9에서는 private 인스턴스 메서드에도


```java
// Safe method with a generic varargs parameter
@SafeVarargs
static <T> List<T> flatten(List<? extends T>... lists) {
	List<T> result = new ArrayList<>();
	for (List<? extends T> list: lists)
		result.addAll(list);
	return result;
}
```

