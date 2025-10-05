### (Java 8) : Item 45 : Stream을 적절히 써라

#### 특성
- Stream pipelien은 중간 연산( 예:map, filter)과 종료연산(예: sum, count, collection에 저장)
	- 지연 평가. 종료 연산이 호출되는 시점에 평가.
	- 무한 Stream이 가능.
- Fluent API
- 디폴트로 순차적으로 실행

#### 남용하면 가독성/유지보수성을 떨어뜨림
특정 크기 이상의 anagram 그룹을 출력하는 예제

반복문을 활용한 구현

```java
public class Anagrams {
	public static void main(String[] args) throws IOException {
		File deictionary = new File(args[0]);
		int minGroupSize = Integer.parseInt(args[1]);

		Map<String, Set<String>> groups = new HashMap<>();
		try (Scanner s = new Scanner(dictionary)) {
			while (s.hasNext()) {
				String word = s.next();
				groups.computeIfAbsent(alphabetize(word),
					(unused) -> new TreeSet<>()).add(word);
			}
		}

		for (Set<String> group : groups.values()) {
			if (group.size() >= minGroupSize) {
				System.out.println(group.size() + ": " + group);
			}
		}
	}

	private static String alphabetize(String s) {
		char[] a = s.toCharArray();
		Arrays.sort(a);
		return new String(a);
	}
}

```

( JDK8에 추가된 Map.computeIfAbsent를 활용함)

과하게 Stream을 이용한 예제

```java

public class Anagrams {
	public static void main(String[] args) throws IOException {
			Path dictionary = Paths.get(args[0]);
			int minGroupSize = Integer.parseInt(args[1]);

			try (Stream<String> words = Files.lines(dictionary)) {
				words.collect(
					groupingBy(word -> word.chars().sorted()
														.collect(StringBuilder::new,
																(sb, c) -> sb.append((char) c),
																StringBuilder::append).toString()))
					.values().stream()
						.filter(group -> group.size() >= minGroupSize)
						.map(group -> group.size() + ": " + group)
						.forEach(System.out::println);
			}
	}
}
```
절절히 사용한 예제

```java
public class Anagrams {
	public static void main(String[] args) throws IOException {
			Path dictionary = Paths.get(args[0]);
			int minGroupSize = Integer.parseInt(args[1]);

			try (Stream<String> words = Files.lines(dictionary)) {
				words.collect(groupingBy(word -> alphabetize(word)))
					.values().stream()
						.filter(group -> group.size() >= mingGroupSize)
						.forEach(g -> System.out.println(g.size() + ": " + g));
			}
	}

	private static String alphabetize(String s) {
		char[] a = s.toCharArray();
		Arrays.sort(a);
		return new String(a);
	}
}
```

primitive char stream 을 지원하지 않는다.

```java
"Hello world!".chars().forEach(System.out::print);
```
->
```
72101108108111
```

아래와 같이 바꿔야 의도대로 동작한다.
```java
"Hello world!".chars().forEach(x -> System.out.print((char) x));
```

그외 내용은 https://yobi.navercorp.com/effective_java_3ed/boards/41 참조
