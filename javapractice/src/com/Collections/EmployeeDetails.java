package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeDetails {

	public static void main(String[] args) {

		Employee e1 = new Employee(1, "Pradeep", 50000);
		Employee e2 = new Employee(2, "Rahul", 45000);
		Employee e3 = new Employee(3, "Suresh", 60000);
		Employee e4 = new Employee(4, "Kiran", 35000);
		Employee e5 = new Employee(5, "Arjun", 55000);
		Employee e6 = new Employee(6, "Vamsi", 40000);
		Employee e7 = new Employee(7, "Pavan", 70000);
		Employee e8 = new Employee(8, "Rohit", 65000);
		Employee e9 = new Employee(9, "Charan", 30000);
		Employee e10 = new Employee(10, "Manoj", 80000);
		
		List<Employee> emp = new ArrayList<>();
		emp.add(e1);
		emp.add(e2);
		emp.add(e3);
		emp.add(e4);
		emp.add(e5);
		emp.add(e6);
		emp.add(e7);
		emp.add(e8);
		emp.add(e9);
		emp.add(e10);
		
		Collections.sort(emp);
		
		for(Employee Emp:emp) {
			System.out.println(Emp);
		}
		
		
	}

}
