package com.multithreading;

public class TestThread extends Thread {
	
	@Override
	public void run() {
		System.out.println("Run");
	}

	public static void main(String[] args) {
///		If we call start method with the same object reference variable it will throw the Exception,
///		java.lang.IllegalThreadStateException
		TestThread t1 = new TestThread();
		t1.start();
		t1.start();
	}

}
