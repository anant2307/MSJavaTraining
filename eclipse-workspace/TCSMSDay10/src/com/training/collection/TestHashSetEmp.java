package com.training.collection;


import java.util.HashSet;


public class TestHashSetEmp {
	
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
	
		
		
		
		Employee e1 = new Employee(101,"Anant Shukla",60000);
		Employee e2 = new Employee(102,"Naman",400000);
		Employee e3 = new Employee(103,"John Snow",45000);
		Employee e4 = new Employee(101,"Anant Shukla",600);
		
		HashSet<Employee> empSet = new HashSet<>();
		
		empSet.add(e4); // == for an object of employee unique or not
		empSet.add(e3);
		empSet.add(e2);
		empSet.add(e1);
		
		System.out.println(empSet.size());
		System.out.println(empSet);
		System.out.println(empSet.contains(e1));
		
	
	}
}
