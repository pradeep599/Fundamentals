package com.multithreading;

class Even extends Thread {
	@Override
	public void run() {
		for(int i=0;i<=20;i++) {
			if(i%2==0) {
				System.out.println("Even:"+i);				
			}
		}
	}
	
}

class Odd extends Thread {
	@Override
	public void run() {
		for(int i=0;i<=20;i++) {
			if(i%2==1) {
				System.out.println("Odd:"+i);				
			}
		}
	}
}

public class TestMultithread {

	public static void main(String[] args) {

		Even e = new Even();
		e.start();
		Odd o = new Odd();
		o.start();
	}

}
