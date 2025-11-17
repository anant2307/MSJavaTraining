package com.tcs.training;

public class TestEnums {

	public static void main(String[] args) {
		
		
		Currency currency = Currency.DOLLAR;
		double amountINR = currency.toINR(100);
		


		System.out.println("Currency: "+currency+" ,Symbol "+ currency.getSYmbol()+" ,100 " +currency + " in INR: "+ amountINR);
		System.out.println("-----------------------------------------------------------------------------");


		Fruit fruit = Fruit.MANGO;
		System.out.println("Fruit: "+fruit +" , Origin: "+fruit.getOrigin());
		
		for(Fruit f : Fruit.values()) {
			int count = f.ordinal()+1;
			System.out.println("value@ "+count+" "+f.name() +" ,Origin: "+f.getOrigin());
		}
		
		
		System.out.println("-----------------------------------------------------------------------------");
		
		WeekDays day1 = WeekDays.MONDAY;
		WeekDays day2= WeekDays.TUSEDAY;
		
		System.out.println("Day1: "+day1);
		
		for(WeekDays day : WeekDays.values()) {
			int count = day.ordinal() + 1;
			System.out.println("value@ "+count +". "+day.name());
		}
		
		
		
		
	}

}
