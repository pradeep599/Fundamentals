package com.ExceptionHandling;

class A{
	
}

class B extends A{
	
}

public class ClassCastException {

	public static void main(String[] args) {

		A a = new A();
		
		B b = new B();
		
		A a1 = new B();
		try {
			B b1 = (B) new A();			
		}catch(Throwable ce) {
			System.out.println("Class Cast Exception");
			System.err.println(ce.toString());
		}
		System.out.println("Closed");
	}

}
