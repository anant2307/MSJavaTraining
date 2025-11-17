package com.training.tcs;
import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.sql.SQLException;

// clause
// checked exception - compile time verification
// unchecked exception - runtime exception the compiler does not check for them
// in either case the exception may or may not be handled
// if handled the program continues gracefully otherwise it terminates abnormally
// throws in method signature is a declaration that the method may throw an listed exception
// throws indicates that the method does not handle the listed exception
// clause

public class AllProblems {
	
	static void m() throws ArithmeticException {
		
		throw new ArithmeticException("from m()");
	}
    static void m1() {
        try {
			FileInputStream fs = new FileInputStream("file.txt");
			System.out.println("m1()");
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
        

        System.out.println("m1() exited normally");

    }
    
    static void m2() throws FileNotFoundException {
    	System.out.println("m2()");
		FileInputStream fs = new FileInputStream("file.txt");
		
		

        System.out.println("m2() exited normally");

    }
  
    
    

    public static void main(String[] args) throws FileNotFoundException ,SQLException,Exception{
       // m();
        m1();
        try {
			m2();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
        
        m2();
        System.out.println("main() exited normally");
        
        
    }
}
