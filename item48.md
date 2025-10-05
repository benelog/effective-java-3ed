### (Java 8) : Item 48 : Stream을 병렬로 만들 때 주의하라

- Stream 병렬화가 적합하지 않은 경우
    - 데인터 소스가 `Stream.iterate`인 경우
    - 중간 연산으로 limit인 경우
    - stream의 뒤로 갈수록 연산비용이 기하급수적으로 늘어나는 경우
- 병렬화에 좋은 경우
    - 데이터 지역성이 좋은 경우
        - 스트림의 소스가 ArrayList, HashMap, HashSet, ConcurrentHashMap, 배열, int 범위 등일 때는 참조 지역성이 좋다.
        - 참조 지역성이 좋지 못하면 스레드는 데이터가 주 메모리에서 캐쉬 메모리로 전송도어 오기를 기다리며 많은 시간을 허비한다.
    - 축소(reduction)연산 : Stream.reduce, min, max, count, sun()
    - 조건에 맞으면 바로 반환하는 메서드 ( `anyMatch`, `allMatch`, `nonMatch`)

### 구현 규칙
- 구현 조언직접 구현한 Stream, Iterable, Collection이 병렬화에 유리하게 하려면  spilterator 메서드를 반드시 재정의하고 병렬화 성능을 강하게 테스트하라.
- 병렬로 실행되어야 한다면 reduce 연산에 건네지는 accumulator와 combiner함수는 아래 조건을 만족해야 한다.
    - 결합 법칙을 만족 (associative)
    - 간섭받지 않아야 한다. (onon-interfering)
    - 상태를 갖지 않아야 한다. (stateless)
- 난수 스트림을 병렬화하려면 `SplittableRandom` 을 이용하라.

#### 예제
```java
import static java.math.BigInteger.*;

// 병렬 스트림을 사용해 처음 20개의 메르센 소수를 생성하는 프로그램 (291쪽 코드 48-1의 병렬화 버전)
// 주의: 병렬화의 영향으로 프로그램이 종료하지 않는다.
public class ParallelMersennePrimes {
    public static void main(String[] args) {
        primes().map(p -> TWO.pow(p.intValueExact()).subtract(ONE))
                .parallel() // 스트림 병렬화
                .filter(mersenne -> mersenne.isProbablePrime(50))
                .limit(20)
                .forEach(System.out::println);
    }

    static Stream<BigInteger> primes() {
        return Stream.iterate(TWO, BigInteger::nextProbablePrime);
    }
}
```

```java

public class ParallelPrimeCounting {
    // 코드 48-3 소수 계산 스트림 파이프라인 - 병렬화 버전 (295쪽)
    static long pi(long n) {
        return LongStream.rangeClosed(2, n)
                .parallel()
                .mapToObj(BigInteger::valueOf)
                .filter(i -> i.isProbablePrime(50))
                .count();
    }

    public static void main(String[] args) {
        System.out.println(pi(10_000_000));
    }
}

```
