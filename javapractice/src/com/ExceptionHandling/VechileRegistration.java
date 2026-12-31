package com.ExceptionHandling;

import java.util.Scanner;



class InvalidLicenseNumberException  extends Exception{
	InvalidLicenseNumberException(String msg){
		super(msg);
	}
}

class InvalidAgeForRegistratonException  extends Exception{
	InvalidAgeForRegistratonException(String msg){
		super(msg);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	DrivingTestNotQualifiedException(String msg){
		super(msg);
	}
}

class InsufficientAmountException  extends Exception{
	InsufficientAmountException(String msg){
		super(msg);
	}
}

public class VechileRegistration {
	static String lN;
	static int age;
	static boolean test;
	static double amount;
	
	
	static void vehicleRegistration() {
		System.out.println("*****************************************");
		System.out.println("License Number:"+lN);
		System.out.println("Age:"+age);
		System.out.println("Qualified/Not Qualified:"+ test);
		System.out.println("Amount:"+amount);
	}



	public static void main(String[] args) throws Exception {
		
		

		Scanner sc = new Scanner(System.in);
		System.out.println("*****************WELCOMEE TO VCUBE SHOWROOM***********************");
		
		
		System.out.println("Enter your age:");
		age = sc.nextInt();
		if(age>18) {
			System.out.println("Continue the Next Step");
			
			System.out.println("Enter the License Number:");
			 lN= sc.next();
			if(lN.length()>8 && lN.length()<=15){
				System.out.println("Continue the Next Step ");
				
				System.out.println("Are you Qualify the test...?");
				test=sc.nextBoolean();
				if(test) {
					System.out.println("Continue the Next Step");
					
					System.out.println("Enter your amount");
					amount=sc.nextDouble();
					if(amount>=1500) {
						System.out.println("Your Registration is Completed");
						vehicleRegistration();
					}else {
						throw new InsufficientAmountException("Entered Amount is Insufficient...");
					}
				}else {
					throw new DrivingTestNotQualifiedException("You are not Qualified the test So, please Qualify the test..");
				}
				
			}else {
				throw new InvalidLicenseNumberException("Entered License Number is Invalid.. Check once...");
			}
		}else {
			throw new InvalidAgeForRegistratonException("Your Age is Invalid...");
			
		}
		
	}

}
