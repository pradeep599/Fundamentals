package com.multithreading;

class MyThread1 extends Thread {

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			try {
				System.out.println("Loading.........");
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class MyThread2 extends Thread {

	@Override
	public void run() {
		for (int i = 0; i < 3; i++) {
			try {
				System.out.println("Please Wait.....");
				Thread.sleep(2000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class SimulateThreads {

	public static void main(String[] args) {

		MyThread1 m1 = new MyThread1();
		m1.start();
		MyThread2 m2 = new MyThread2();
		m2.start();
	}

}
