### (Java 7) Item9 : try-finally 보다 try-with-resources를 선호하라.
2007년 Java 라이브러리 안의 close 메서드 중 2/3는 틀렸었다.

```java
static String firstLineOffFile(String path) throws IOException {
	BufferedReader br = new BufferedReader(new FileReader(path));
	try {
		return br.readLine();
	} finally {
		br.close();
	}
}
```
->

```java
static String firstLineOffFile(String path) throws IOException {
	try (BufferedReader br = new BufferedReader(new FileReader(path))) {
		return br.readLine();
	}
}
```

여러개의 try catch

```java
static void copy(String src, String dst) throws IOException {
	InputStream in = new FileInputStream(src);
	try {
		OutputStream out = new FileOutputStream(dst);
		try {
			byte[] buf = new byte[BUFFER_SIZE];
			int n;

			while ((n = in.read(buf)) >= 0)
				out.write(buf, 0, n);
		} finally {
			out.close();
		}
	} finally {
		in.close();

	}
}
```

->

```java
	static void copy(String src, String dst) throws IOException {
		try (InputStream in = new FileInputStream(src);
			OutputStream out = new FileOutputStream(dst)) {
			byte[] buf = new byte[BUFFER_SIZE];
			int n;
			while ((n = in.read(buf)) >= 0)
				out.write(buf, 0, n);
		}
	}
```

- AutoClosable을 구현한 클래스를 자동으로 닫아 준다.
- 더 간결하고 안전한 코드
- supress 된 Exception까지 보여준다.
	- try-finally에서는 fiannly안에서 exception이 나면 try 안의 Exception은 안 보이게됨.
	- Throws.getSuppressed() 가 JDK7부터 정의됨

try-fiannly 를 쓰면
```java

public class SuppressedExceptionTest {

	public static void main(String[] args) {
		MyResource resource = new MyResource();

		try  {
			resource.read();
		} finally {
			resource.close();
		}
	}
	
	static class MyResource implements AutoCloseable {

		public void read() {
			throw new RuntimeException("cannot read");

		}
		@Override
		public void close() {
			throw new RuntimeException("cannot close");

		}
	}
```

```
Exception in thread "main" java.lang.RuntimeException: cannot close
	at item9.SuppressedExceptionTest2$MyResource.close(SuppressedExceptionTest2.java:22)
	at item9.SuppressedExceptionTest2.main(SuppressedExceptionTest2.java:11)
```

try-with-resource를 쓰면

```java
public class SuppressedExceptionTest {

	public static void main(String[] args) {
		try (MyResource resource = new MyResource()) {
			resource.read();
		}
	}


}
```

```
Exception in thread "main" java.lang.RuntimeException: cannot read
	at item9.SuppressedExceptionTest$MyResource.read(SuppressedExceptionTest.java:14)
	at item9.SuppressedExceptionTest.main(SuppressedExceptionTest.java:7)
	Suppressed: java.lang.RuntimeException: cannot close
		at item9.SuppressedExceptionTest$MyResource.close(SuppressedExceptionTest.java:19)
		at item9.SuppressedExceptionTest.main(SuppressedExceptionTest.java:8)
```
