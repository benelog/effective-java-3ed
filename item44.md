### (Java 8) : Item 44 : 표준 함수 인터페이스를 선호하라
- [java.util.fuction](https://docs.oracle.com/javase/8/docs/api/java/util/function/package-summary.html) 패키지 아래의 인터페이스는  43개
- 있는 것을 활용할 수 있다면 굳이 새로 정의하지 마라.
- Primitive type을 선호해라
- 있는 것도 정의하는 것이 의미가 있는 경우
	- 이름, Documentation 제공
	- 계약 준수 요구사항이 강할 때
	- 디폴트 메서드 제공
	- 예) `Compartor<T>`는 `ToIntoBiFuction<T,T>`와 동일하지만 존재가치가 있음.
- `@FunctionInterface`를 항상 붙여라. 메서드를 추가하는 실수 예방
- Functional interface를 같은 위치의 파라미터로 받는 메서드의 overloading을 주의해라
	- 예) `ExecutorService.submit()`은 Callable, Runnable을 다 받는다.

```java
@FunctionInterface
EledestEntryRemovelFucntion<K,V> {
	boolean remove(Map<K,V> map, Map.Entry<K,V> eldest);
}
```

->
```java
BiPredicate<Map<K,V>, Map.Entry<<K,V>>
```
### 명명규칙
- Operator : 결과와  argument가 똑같은 타입
	- UnaryOperator : argment 1개
	- BinaryOperator : arguement 2개
- Predicate : argument를 받고 boolean을 반환
- Function : arguement와 반환형이 다름
- Supplier :  argument를 받지 않고 값을 반환
- Consumer : argument를 받고 아무것도 반환않음.

| 인터페이스 | 함수 시그니처 | 예 |
| -------- | -------- | -------- |
| UnaryOperator<T> | T apply(T t) | String::toLowerCase |
| BinaryOperator<T> | T apply(T t1, T t2) | BigInteger::add |
| Predicate<T> | boolean test(T t) | Collection::isEmpty |
| Function<T,R> | R apply(T t) | Arrays::asList |
| Supplier<T> | T get() | Instant::now |
| Consumer<T> | void accept(T t) | Sysetm.out::println |


```java
public interface Supplier<T> { 
    T get();
}
public interface Predicate<T> { 
    boolean test(T t);
}
public interface Function<T, R> { 
    R apply(T t);
}
public interface BiFunction<T, U, R> { 
    R apply(T t, U u);
}
public interface Consumer<T> { 
    void accept(T t);
}
public interface BiConsumer<T, U> { 
    void accept(T t, U u);
}
```

- primative type 지원 : int, long, double
	- 이것 때문에 인터페이스 갯수가 많아졌음
	- IntPredicate,  LongToIntFuction 등
	- BooleanSuplier -> Predicate 와 동일
