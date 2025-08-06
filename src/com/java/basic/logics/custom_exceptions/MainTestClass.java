package com.java.basic.logics.custom_exceptions;

import java.util.Scanner;

public class MainTestClass {

	@SuppressWarnings("resource")
	public static void main(String[] args) throws Exception {
		
		CustomExceptionClass exp = new CustomExceptionClass("Praveen");
		
		System.out.print("Enter id: ");
		exp.findById(new Scanner(System.in).nextInt());
		
		
	}
}
