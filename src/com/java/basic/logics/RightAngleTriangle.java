package com.java.basic.logics;

public class RightAngleTriangle {

	public static void main(String[] args) {
		int limit=10;
		int counter=0;
		
		for(int i=1; i<=limit; i++) {
			
			for(int j=1; j<=limit-i; j++) {
				System.out.print("  ");
			}
			
			for(int k=1; k<=i+counter; k++) {
				System.out.print("* ");
			}
			counter++;
			System.out.println();
		}
		
		
	/*	
		System.out.println("----------------------------------------------------");
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		System.out.println("----------------------------------------------------"); */
	}
	
}
