### (Java 8) : Item 42: 익명 클래스보다 람다를 선호하라
2ED의 'Item 21 : Use function objects to present strategies'가 제외됨

```java
public void sort1(List<String> words) {
	// Anonymous class instance as a function object - obsolete!
	Collections.sort(words, new Comparator<String>() {
		public int compare(String s1, String s2) {
			return Integer.compare(s2.length(), s2.length());
		}
	});
}

public void sort2(List<String> words) {
	// Lambda expression as function object (replaces anonymous class)
	Collections.sort(words,
			(s1, s2) -> Integer.compare(s1.length(), s2.length()));
}

public void sort3(List<String> words) {
	Collections.sort(words, Comparator.comparingInt(String::length));
}

public void sort4(List<String> words) {
	words.sort(Comparator.comparingInt(String::length));
}
```

#### Enum + Lamdba
```java
// Enum type with constant-specific class bodies a data (Item 34)
public enum Operation1 {
	PLUS("+") {
		public double apply(double x, double y) { return x + y; }

	},
	MINUS("-") {
		public double apply(double x, double y) { return x - y; }
	},
	TIMES("*") {
		public double apply(double x, double y) { return x * y; }
	},
	DIVIDE("/") {
		public double apply(double x, double y) { return x / y; }
	};

	private final String symbol;

	Operation1 (String symbol) {
		this.symbol = symbol;
	}

	@Override
	public String toString() {
		return symbol;
	}

	public abstract double apply(double x, double y);
}

```

->

```java
// Enum type with constant-specific class bodies a data (Item 34)
public enum Operation2 {
	PLUS("+", (x, y) -> x + y),
	MINUS("-", (x, y) -> x - y),
	TIMES("*", (x, y) -> x * y),
	DIVIDE("/", (x, y) -> x / y);

	private final String symbol;
	private final DoubleBinaryOperator op;

	Operation2(String symbol, DoubleBinaryOperator op) {
		this.symbol = symbol;
		this.op = op;
	}

	@Override
	public String toString() {
		return symbol;
	}

	public double apply(double x, double y) {
		return op.applyAsDouble(x, y);
	}
}
```

-  사례
	- [SpiralArray](https://gist.github.com/benelog/e58577dc57b6641cb104#file-matrix-java-L29)
	- Yobi의 [Deactivated.java](https://oss.navercorp.com/communication-service/yobi/blob/master/yobi-server/src/main/java/com/navercorp/yobi/components/account/domains/Deactivated.java)

#### 지침
- 람다에서는 파라미터의 타입이 프로그램을 더 명확하게 해주지 않는한 가급적 이를 생략하라.
- 람다를 쓰지 말아야할 경우
	- 연산 자체가 스스로 설명할수 없는 경우. 람다는 이름과 문서가 없다. 
	- 몇줄을 넘어 갈 때. 1~3줄이라면 적당
- 익명 클래스가 아직 유용한 경우
	- Abstract 클래스의 인스턴스를 만들어야 할때
	- this로 스스로를 참조해야할 때
- Lambda는 Serialize 하지 마라

