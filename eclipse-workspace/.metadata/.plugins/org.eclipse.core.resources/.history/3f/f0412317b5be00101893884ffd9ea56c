package com.tcs.training.exceptions;



//Robust - does not break - WORA
//Type safe - 1. all type are strictly verified during compile time
//            2. there should be no CodeCastException at runtime
// Exception handling - the program recovers from failure and continue as if no exception occurred - graceful exit
//there are two program flows in java: 1.abnormal termination 2. graceful termination
// Type object  -> Throwable -> sub class of Object
//Throwable causes new program flow in a method or block - abnormal path -> the program is abruptly terminated
// they are also confided as jump statements - return, break,continue, throw
// when an exception occurs the normal flow of execution is disrupted and the program terminates abnormally
//but before termination the runtime system creates an object which contains the details of the exception
//the object is called an exception object 
// then the runtime system [jumps] searches the call stack to find a method or block that can handle the exception
// if such a method or block is found the exception is handled and the program is allowed to continue
// if such a method or block is not found the program is abruptly terminated
// multiple catch blocks are allowed but only one will be executed because of the order of catch blocks
// finally block is optional
public class TestException {
//	
//	static Exception method() {
//		return new RuntimeException("gone....");
//	}


   static void m(){
        System.out.println("m()");
        throw new ArithmeticException("gone....");
    }
    static void m1(){
       System.out.println("m1()");
       m();
    }
    static void m2(){
        System.out.println("m2()");
        m1();
    }
	public static void main(String[] args) {


       System.out.println("main()");
      try{
          m2();
      } 
      catch (ArithmeticException e) {
           System.out.println("Arithmetic Exception");
           e.printStackTrace();
      }
      catch (RuntimeException e) {
          System.out.println("RunTimeException");
      } catch (Exception e) {
          System.out.println("Exception");
      }catch (Throwable e){
          System.out.println("Throwable");
      }
      finally {
          System.out.println("finally");
      }
      System.out.println("Exiting main()");
		
//		int a = 10;
//        int b = 0;
//        try {
//            System.out.println("Before Exception");
//            int c = a/b;
//            System.out.println("Result: "+ c);
//
//
//		}catch(ArrayIndexOutOfBoundsException e){
//			System.out.println("Exceptiopn msg:"+ e.getMessage());
//			System.out.println("Exception toString"+e.toString());
//			e.printStackTrace();
//			throw new RuntimeException("Unable to handle");
//		}
//        catch (ArithmeticException e) {
//			System.out.println("Cant devide by zero");
//			System.out.println("Exceptiopn msg:"+ e.getMessage());
//			System.out.println("Exception toString"+e.toString());
//			e.printStackTrace();
//		}finally {
//			System.out.println("finally block");
//		}
		
	}
}
