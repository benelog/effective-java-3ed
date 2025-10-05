### (Java7) Item 1: 생성자 대신에 static factory 메서드를 고려하라

- 2ED에서는 static factory method이 4번째 장점이 generics에 대한 타입 추론이였었음.
	- Java7의 다이아몬드 문법이 들어가서 더 이상 장점이 아님.

```java
Map<String, List<String>> m = HashMap.newInstance();

....

public static <K, V> HashMap<K,V> newInstance() {
	return HashMap<K,V>();
}
```

- 3ED에서는 대신 4,5번째 장점까지 세분화해서 분류함.
