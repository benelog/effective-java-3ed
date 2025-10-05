### (Java 9) Item 8: Avoid finalizers and cleaners
Java9에서 추가된 [Cleaner](https://docs.oracle.com/javase/9/docs/api/java/lang/ref/Cleaner.html) 에 대한 내용 추가

- Cleaner도 finalizer와 마찬가지로 사용을 권장하지는 않음.
- [Cleaner.create(ThreadFactory)](https://docs.oracle.com/javase/9/docs/api/java/lang/ref/Cleaner.html#create-java.util.concurrent.ThreadFactory-)를 통해 Thread pool 정책을 지정할수 있다는 점에서 finalizer 대비 상대적인 장점은 있음.

