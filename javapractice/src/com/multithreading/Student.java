package com.multithreading;

public class Student extends Thread {
	String name;
	int percentage;

	@Override
	public void run() {
		System.out.println("Name:" + name + " Aura: " + percentage);

	}

	public static void main(String[] args) {

		Student s = new Student("hero", 100);
		Student s1 = new Student("heroine", 98);
		Student s2 = new Student("vilan", 99);

		s.start();
		s1.start();
		s2.start();
	}

	
	public Student(String name, int percentage) {
		this.name = name;
		this.percentage = percentage;
	}

}
