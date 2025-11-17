package com.training.collection;

import java.util.HashMap;

public class TestMapEmp {
	private static String sqlReadder(String sql, HashMap<Integer, Employee> empMap) {
	    String[] words = sql.trim().split("\\s+"); 
	    if (words.length < 6) {
	        return "Invalid query format!";
	    }

	    String selectField = words[1]; 
	    String conditionPart = words[words.length - 2]; 
	    String conditionValue = words[words.length - 1]; 

	   

	    
	}

	public static void main(String[] args) {

		HashMap<Integer, Employee> empMap = new HashMap<>();

		Employee e6 = new Employee(110, "Priya Sharma", 75000);
		Employee e7 = new Employee(111, "Rahul Verma", 82000);
		Employee e8 = new Employee(112, "Sneha Kapoor", 95000);
		Employee e9 = new Employee(113, "Vikram Singh", 67000);
		Employee e10 = new Employee(114, "Meera Nair", 88000);
		
		empMap.put(e6.getEmpNo(), e6);
		empMap.put(e7.getEmpNo(), e7);
		empMap.put(e8.getEmpNo(), e8);
		empMap.put(e9.getEmpNo(), e9);
		empMap.put(e10.getEmpNo(), e10);

//		System.out.println(empMap.size());
//		System.out.println(empMap);

		String sql1 = "select * from empMap where name=Priya Sharma";
		String sql2 = "select * empMap where  empno=113";
		String sql3 = "select salary empMap where  empno=111";
		
		System.out.println(sqlReadder(sql3,empMap));

	}


}
