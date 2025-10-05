package item9;

public class SuppressedExceptionTest2 {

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
}
