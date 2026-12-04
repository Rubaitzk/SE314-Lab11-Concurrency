package lab11;

import java.util.Random;

class BankAccount {
	private int balance;

	public BankAccount(int initialBalance) {
		this.balance = initialBalance;
	}

	public synchronized void deposit(int amount) {
		balance += amount;
		System.out.println(Thread.currentThread().getName()
				+ " deposited " + amount + " | Balance: " + balance);
	}

	public synchronized boolean withdraw(int amount) {
		if (amount <= balance) {
			balance -= amount;
			System.out.println(Thread.currentThread().getName()
					+ " withdrew  " + amount + " | Balance: " + balance);
			return true;
		}
		System.out.println(Thread.currentThread().getName()
				+ " failed to withdraw " + amount + " (Insufficient funds | Balance: " + balance + ")");
		return false;
	}

	public synchronized int getBalance() {
		return balance;
	}
}

class Client extends Thread {
	private final BankAccount account;
	private final Random random = new Random();
	int totalDeposited = 0;
	int totalWithdrawn = 0;

	public Client(BankAccount account, String name) {
		super(name);
		this.account = account;
	}

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			int amount = random.nextInt(300) + 50;
			if (random.nextBoolean()) {
				account.deposit(amount);
				totalDeposited += amount;
			} else if (account.withdraw(amount)) {
				totalWithdrawn += amount;
			}
			try {
				Thread.sleep(30);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}
}

public class Task4 {
	public static void main(String[] args) throws InterruptedException {
		int initialBalance = 1000;
		BankAccount account = new BankAccount(initialBalance);
		System.out.println("Initial Balance: " + initialBalance);

		Client[] clients = {
			new Client(account, "Client-1"),
			new Client(account, "Client-2"),
			new Client(account, "Client-3")
		};

		for (Client c : clients) c.start();

		int totalDeposited = 0, totalWithdrawn = 0;
		for (Client c : clients) {
			c.join();
			totalDeposited += c.totalDeposited;
			totalWithdrawn += c.totalWithdrawn;
		}

		System.out.println("Total Deposited: " + totalDeposited + " | Total Withdrawn: " + totalWithdrawn);
		System.out.println("Expected Final Balance: " + (initialBalance + totalDeposited - totalWithdrawn));
		System.out.println("Actual Final Balance:   " + account.getBalance());
	}
}
