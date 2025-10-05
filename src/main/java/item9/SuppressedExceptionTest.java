package item9;

public class SuppressedExceptionTest {

	public static void main(String[] args) {
		try (MyResource resource = new MyResource()) {
			resource.read();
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
}
