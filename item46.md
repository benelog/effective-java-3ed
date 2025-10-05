### (Java 8) : Item 46 : Stream 안에서 부작용이 없는 함수를 선호하라


스트림을 구성하는 변환단계는 순수 함수로 구성되어야 한다. 순수함수는 오직 입력만이 결과에 영향을 주는 함수

순수함수가 아닌 경우
(텍스트 파일에서 단어별 수를 세어 표로 만드는 경우)

```java
Map<String, Long> freq = new HashMap<>();
try (Stream<String> words = new Scanner(file).tokens()) {
	words.forEach(word -> {
		freq.merge(word.toLowerCase(), 1L, Long::sum);
	});
}
```

(`Scanner().tokens()` 는 Java9 부터 지원한다.)


위의 코드를 바람직하게 고치면

```java
Map<String, Long> freq;
try (Stream<String> words = new Scanner(file).tokens()) {
    freq = words.collect(groupingBy(String::toLowerCase, counting()));
}
```

forEach 연상능 스트림 계산 결과를 보고할 때만 사용하고, 계산하는데는 쓰지 말자.

Collectors 의 모든 멤버들을 static import 하는 것을 권장함.


- `toList()`
- `toSet()`
- `toCollection(colletionFacttory)`



## `toList()`` 활용
빈도표에서 가장 흔한 단어 10개를 뽑아내는 파이프라인

```java
List<String> topTen = freq.keySet().stream()
   .sorted(comparing(freq::get).reversed())
   .limit(10)
   .collect(toList()));
```

#### `toMap()` 활용

```java
private static final Map<String, Operation> stringToEnum = Stream.of(values()).collect(toMap(Object::toString, e -> e));

```

음악가와 음악가의 베스트 앨범.

```java
Map<Artist, Album> topHits = albums.collect(
	toMap(Album::artist, a->a, maxBy(comparing(Album::sales))));
```

마지막에 쓴 값을 취하는 수집기 (last-write-wins)

```java
toMap(keyMapper, valueMapper, (oldVal, newVal) -> newVal);

```

### `groupBy()` 활용

Item 45의 Anagram 예제에서 사용했던 코드

```java
words.collect(groupingBy(word -> alphabetize(word)));
```

Downstream collector 활용
```java
Map<String, Long> freq = words.collect(groupingBy(String::toLowerCase, counting()));
```


### `joining` 활용
CharSequence 인스턴스 (String 과 같은) 스트림들에만 작동한다.

