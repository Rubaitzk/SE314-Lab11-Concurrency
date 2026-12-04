package lab11;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Task3 {
	public static void main(String[] args) throws InterruptedException {
		List<String> sharedList = new CopyOnWriteArrayList<>();

		Runnable writer = () -> {
			String name = Thread.currentThread().getName();
			for (int i = 1; i <= 4; i++) {
				String item = name + "-Item" + i;
				sharedList.add(item);
				System.out.println(name + " wrote: " + item);
				try {
					Thread.sleep(40);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		};

		Runnable reader = () -> {
			String name = Thread.currentThread().getName();
			for (int i = 1; i <= 4; i++) {
				System.out.println(name + " read list: " + sharedList);
				try {
					Thread.sleep(50);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		};

		Thread w1 = new Thread(writer, "Writer-1");
		Thread w2 = new Thread(writer, "Writer-2");
		Thread r1 = new Thread(reader, "Reader-1");
		Thread r2 = new Thread(reader, "Reader-2");

		w1.start();
		w2.start();
		r1.start();
		r2.start();

		w1.join();
		w2.join();
		r1.join();
		r2.join();

		System.out.println("Final sharedList size: " + sharedList.size());
		System.out.println("Final sharedList contents: " + sharedList);
	}
}
