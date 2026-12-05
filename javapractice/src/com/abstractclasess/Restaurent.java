package com.abstractclasess;

import java.util.Scanner;

abstract class FoodOrder {
	
	abstract void calculateBill();
	
	abstract void prepareOrder();
	
}

class PizzaOrder extends FoodOrder{
	Scanner sc=new Scanner(System.in);
	
	double pizzaPrice=200;
	int quantity;
	
	@Override
	void calculateBill() {
		double Total=pizzaPrice*quantity;
		System.out.println("Your Pizza Order is PLaced With the Amount:"+Total+"rs");
		
	}

	@Override
	void prepareOrder() {
		System.out.println("Pizza Ordering ************************");
		System.out.println("Enter the Quantity of Pizzas:");
		 quantity=sc.nextInt();
	}
	
}

class BurgerOrder extends FoodOrder{
	
	double burgerPrice;


	@Override
	void calculateBill() {
		// TODO Auto-generated method stub
		
	}

	@Override
	void prepareOrder() {
		// TODO Auto-generated method stub
		
	}
	
}

class BiryaniOrder extends FoodOrder{
	
	double biriyaniPrice;


	@Override
	void calculateBill() {
		// TODO Auto-generated method stub
		
	}

	@Override
	void prepareOrder() {
		// TODO Auto-generated method stub
		
	}
	
}


public class Restaurent {

	public static void main(String[] args) {

		FoodOrder p1=new PizzaOrder();
		p1.prepareOrder();
		p1.calculateBill();
		
	}

}
