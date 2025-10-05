### (Java 8) : Item 43: 람다보다 메서드 레퍼런스를 선호하라

java8의 Map에 추가된 `merge()` 메서드

```java
map.merge(key, 1, (count, incr)-> count + incr);
```
->
```java
map.merge(key, 1, Integer::sum);
```

메서드 참조로는 가능한데 람다표현식으로는 안되는 경우가 딱 1가지(책에는 안 나옴) : Generic Function Types을 다룰 때

https://docs.oracle.com/javase/specs/jls/se8/html/jls-9.html#jls-9.9 참조

> A generic function type for a functional interface may be implemented by a method reference expression (§15.13), but not by a lambda expression (§15.27) as there is no syntax for generic lambda expressions.

람다가 더 간결한 경우도 있다. 이름이 긴 클래스 내부에서의 호출일 때

```java
service.execute(GoshThisClassNameIsHumongous::action);
```
->

```java
service.execute(()-> action()).;
```

`Function.identify()`  : `x->x`

#### 메서드 레퍼런스의 종류

| 메서드 레퍼런스 유형 | 예제 | 동일한 Lambda 표현식 |
| -------- | -------- | -------- |
| Static | Integer::parseInt | str -> Integer.parseInt(str) |
| Bound | Instatant.now()::isAfter | Instant then = Instant.now(); <br> t- -> then.isAfter(t); |
| Unbound | String::toLowerCase | str -> str.toLowerCase(); |
| Class Constructor | TreeMap<K,V>::new | () -> new TreeMap<K,V> |
| Array Constructor | int[]::new | len -> new int[len] |

