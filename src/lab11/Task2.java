package lab11;

class Counter {
	private int count = 0;

	public synchronized void increment() {
		count++;
	}

	public int getCount() {
		return count;
	}
}

public class Task2 {
	public static void main(String[] args) throws InterruptedException {
		Counter counter = new Counter();

		Runnable task = () -> {
			for (int i = 0; i < 100; i++) {
				counter.increment();
			}
		};

		Thread t1 = new Thread(task, "Thread-1");
		Thread t2 = new Thread(task, "Thread-2");
		Thread t3 = new Thread(task, "Thread-3");

		t1.start();
		t2.start();
		t3.start();

		t1.join();
		t2.join();
		t3.join();

		System.out.println("Expected counter value: 300");
		System.out.println("Final synchronized counter value: " + counter.getCount());
	}
}
