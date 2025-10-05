
### (Java 8,9) Item 55: Optional로 적절히 반환하라

Java8 이전의 값을 반환할 수 없는 상황일 때의 선택들은 완벽하지 않았다.

- Exception 던지기 : 비싼비용의 Strack trace
- Null 반환 : 받는 쪽에서 잘 처리하지 못하면 NPE

#### Optional 예제

```java
	static <E extends Comparable<E>> E max(Collection<E> c) {
		if (c.isEmpty())
			throw new IllegalArgumentException("Empty collection");

		E result = null;
		for (E e : c)
			if (result == null || e.compareTo(result) > 0)
				result = Objects.requireNonNull(e);

		return result;
	}
```

->

```java
	public static <E extends Comparable<E>> Optional<E> max(Collection<E> c) {
		if (c.isEmpty())
			return Optional.empty();

		E result = null;
		for (E e : c)
			if (result == null || e.compareTo(result) > 0)
				result = Objects.requireNonNull(e);

		return Optional.of(result);
	}
```

->

```java
	public static <E extends Comparable<E>> Optional<E> max(Collection<E> c) {
		return c.stream().max(Comparator.naturalOrder());
	}
```

- Optional을 반환하는 메서드에서 null을 반환하지 마라

#### 클라이언트의 처리 방법
- 디폴트값 : `String lastWordInLexicon = max(word).orElse("No words....");`
- Exceptoin : `Toy myToy = max(toys).orElseThrow(TemperTantrumException::new);`
- 직접 값 얻기 : `Element lastNoblesGas = max(Elements.NOBLE_GASES).get()`
	- 값이 있다는 것을 알 때만. 없으면 `NoSuchElementException`
- [Javadoc 참조](https://docs.oracle.com/javase/9/docs/api/java/util/Optional.html)
	- `map`, `orElseGet` , `orElseCompute` ..
	- Java9에서 `or`, `ifPresentOrElse` 추가
- `isPresent` 검사문을 대체할수 있는 방법이 많다.

```java
Optional<ProcessHandle> parentProcess = ph.parent();
System.out.println(“Parent PID: " + 
		(parentProcess.isPresent() ?
		String.valueOf(parentProcess.get().pid()) :
		“N/A"));
```
->
```java
System.out.println("Parent PID: " +
	ph.parent().map(h -> String.value0f(h.pid())).orElse("N/A"));
```

#### Optinal Stream 처리
Java8에서

```java
streamOfOptionals
	.filter(Optional::isPresent)
	.map(Optional::get)
```

Java9에서는

```java
streamOfOptionals
	.flatMap(Optional::stream)
```


####  언제 Optional을 쓰고 쓰지 말아야하나?
- 사용자에게 값이 없는 상황에 대한 처리를 강제화 ( Checked Exception의 정신과 유사)
- value가 없을 때 사용자가 특별한 처리를 해야할 때
- 비용이 없는 것이 아니다. (인지적, 성능적)
- Container type과 Optional을 함께 쓰지 마라
	- Collections, maps, streams, arrays, optionals
	- `Optional<List<T>>` 보다는 빈 `List<T>`
- boxed primitive type에 대한 Optional을 반환하지 마라 ( 예: `Optional<Integer>` )
	- `Optional<T>` 는 primitive type을 반환하는 것이 비해서는 비싼 처리이다.
	- OptionalInt, OptionalLong, OptionalDouble가 대안
	- Minor primitive type일 떄는 예외이다. (Boolean, Byte, Charater, Short, Float)
- Map의 key나 value, Collection이나 배열의 요소로 Optional을 쓰는 것은 적절하지 않다.
- 인스턴스 필드에 Optional을 쓰는 것은 
	-  종종 나쁜 냄새이다.
	-  필수값이 아닌 필드 Optional 필드를 가진 Sub class를 만들수 있다.
	- getter에서 Optional을 반환하는것이 적절할 때, 필드에 직접 저장하는 것도 합당하다.
