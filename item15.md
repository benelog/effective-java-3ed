### (Java 9) Item  15: class와 멤버의 접근성을 최소화 하라
(2ED에서는 Item 13)

Java9의 Module System은 강제적이지는 않고 JDK 그자체에 더 의미가 있다.

- module의 package들의 그룹
- `module-info.java`에 관련 선언
- unexported module의 Public, Protected 멤버들은 모듈 밖에서 접근될 수 없음
- module을 jar를 Module path가 아닌 classpath에 놓으면 이런 특성들이 없어진다.
- 모듈로 인한 접근 제한은 JDK 그 자체에는 엄격히 접근된다.
- JDK 외부 모듈에도 모듈화가 효용이 있을지는 아직 초기라서 알 수 없다.
	- 추가 비용이 있다. 모듈선언, 소스 트리 재배열 등.
	- 강력한 필요성이 없다면 피하라

책 외의 예) java9의 http2 client를 쓰기 위해서는 module-info.java에 아래 선언 필요

```
module example {
    requires jdk.incubator.httpclient;
}
```

