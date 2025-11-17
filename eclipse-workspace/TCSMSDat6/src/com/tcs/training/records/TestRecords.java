package com.tcs.training.records;

public class TestRecords {
	public static void main(String[] args) {
		
		Employee emp = new Employee(101,"Anant Shukla",70000.0);
		System.out.println(emp);
		System.out.println(emp.empname());
		System.out.println(emp.empno());
		System.out.println(emp.empslary());
		
		Employee emp2 = new Employee(101,"Anant Shukla",70000.0);
		System.out.println(emp == emp2);
		System.out.println(emp.equals(emp2));
		
	}
}
