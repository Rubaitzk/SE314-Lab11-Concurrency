package lab11;

class NumberThread extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println("Number: " + i);
			try {
				Thread.sleep(50);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}
}

class SquareRunnable implements Runnable {
	@Override
	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println("Square of " + i + ": " + (i * i));
			try {
				Thread.sleep(50);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}
}

public class Task1 {
	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new NumberThread();
		Thread t2 = new Thread(new SquareRunnable());

		t1.start();
		t2.start();

		t1.join();
		t2.join();
		System.out.println("Both threads finished execution.");
	}
}
