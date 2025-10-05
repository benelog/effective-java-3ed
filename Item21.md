### (Java7) Item 21 : 후세를 위해 인터페이스를 디자인하라
- 기존 구현체를 유지하는 디폴트 메서드를 추가하는 것이 불가능할 떄도 있다.
	- 컴파일 에러는 안 나지만 runtime에 문제를 만들수 있다.

#### Collection.removeIf()  사례
Java8에 추가된 Collection.removeIf() 디폴트 메서드
```java
    default boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        boolean removed = false;
        final Iterator<E> each = iterator();
        while (each.hasNext()) {
            if (filter.test(each.next())) {
                each.remove();
                removed = true;
            }
        }
        return removed;
    }
```

Apache commons의 [SynchronizedCollection](https://commons.apache.org/proper/commons-collections/apidocs/org/apache/commons/collections4/collection/SynchronizedCollection.html)은 위의 removeIf()를 override 하지 않았다.  removeIf() 를 호출하면
 ConcurrentModificationException이 발생할 수 있다.
- JDK의 Collections.sychronizaedCollection() 을 removedIf() 를 override 해서 문제가 없다.

#### 디폴트 메서드 활용 지침
- 인터페이스에 새로운 메서드를 추가하기 위해 디폴트 메서드를 넣는 것은 꼭 필요하지 않으면 피해라.
- 추가해야할 경우에는 주의 깊게 기존 구현체에 영향을 생각해야한다.
- 디폴트 메서드는 메서드 표준 구현을 제공하거나 인터페이스 구현을 돕기 위한 용도로는 유용하다. 
- 인터페이스 릴리즈전에 결함을 발견하기
	- 새로운 인터페이스는 적어도 3개의 구현체를 만들어보아라. 
	- 여러개의 클라이언트 프로그램을 작성해보아라

