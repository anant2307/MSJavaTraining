package com.training.collection;


import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;


public class TestTreeSetEmp {
	
	public static void main(String[] args) {
		
		String s1 = "FB";
		String s2 = "Ea";
		boolean result = s1.equals(s2);
		
		System.out.println(result);
		result = s1.hashCode() == s2.hashCode();
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println("hashcode: "+result);
		
		byte bytes[] = s1.getBytes();
		int h1 = 1;
		for(byte b : bytes) {
			
			h1 *= b*32;
		}
		byte bytes2[] = s2.getBytes();
		int h2 = 1;
		for(byte b : bytes2) {
			
			h2 *= b*32;
		}
		result = h1==h2;
		System.out.println("h1==h2: "+ result);
		
		System.out.println("===================================================");
	
		
		
		
		Employee e1 = new Employee(102,"Anant Shukla",60000);
		Employee e2 = new Employee(101,"Naman",400000);
		Employee e3 = new Employee(106,"John Snow",45000);
		Employee e4 = new Employee(101,"Anant ",600);
		Employee e5 = new Employee(109,"Zutu ",600);
		
		TreeSet<Employee> empSet = new TreeSet<>();
		
		empSet.add(e4); // == for an object of employee unique or not
		empSet.add(e3);
		empSet.add(e2);
		empSet.add(e1);
		
		System.out.println(empSet.size());
		System.out.println(empSet);
		System.out.println(empSet.contains(e1));
		
		Employee x = empSet.ceiling(e1);
		System.out.println(x);
		
		Iterator<Employee> iterator = empSet.descendingIterator();
		
		
		while(iterator.hasNext()) {
			Employee employee = iterator.next();
			System.out.println(employee);
			
		}
		
		TreeSet<Employee> empSet2 = new TreeSet<>(new EmpComparator());
		empSet2.add(e5);
		empSet2.add(e1);
		empSet2.add(e3);
		
		System.out.println(empSet2);
		
		
	
	}
}
