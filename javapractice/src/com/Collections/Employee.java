package com.Collections;

public class Employee implements Comparable<Employee> {

	private int empid;
	private String name;
	private double sal;

	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", name=" + name + ", sal=" + sal + "]";
	}

	public Employee(int empid, String name, double sal) {
		this.empid = empid;
		this.name = name;
		this.sal = sal;
	}

	@Override
	public int compareTo(Employee o) {
		if (this.sal < o.sal) {
			return -1;
		} else if (this.sal > o.sal) {
			return 1;
		} else {
			return 0;
		}
	}

}
