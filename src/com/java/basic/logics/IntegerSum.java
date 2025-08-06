package com.java.basic.logics;

public class IntegerSum {
	
	
	
	public static void main(String[] args) {
		
		
		String str = "ab12pq43";
		int value = sumOfIntegers2(str);
		System.out.println(value);
		
	}

	private static int sumOfIntegers2(String str) {
		
		int sum =0;
		
		for(char c : str.toCharArray()) {
			
			if( Character.isDigit(c) ) {
				
				sum += Character.getNumericValue(c);
			}
			
		}
		
		
		return sum;
	}

	private static int sumOfIntegers1(String str) {
		
		int sum=0;
		for(int i=0 ; i<str.length(); i++) {
			
			if( Character.isDigit(str.charAt(i)) ) {
				sum += Character.getNumericValue(str.charAt(i));
			}
		}
		
		return sum;
	}
	
	

	private static int sumOfIntegers(String str) {
		
	//	int c = '9';
	//	System.out.println(c);
		int sum=0;
		
		for(int i=0 ; i<str.length(); i++) {
			
			if( str.charAt(i)>= '0' && str.charAt(i)<= '9') {
				 sum += str.charAt(i)- '0';
				
			}
			
		}
		
		return sum;
	}

}
