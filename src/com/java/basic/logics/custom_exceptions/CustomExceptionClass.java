package com.java.basic.logics.custom_exceptions;

import java.util.Scanner;

@SuppressWarnings("serial")
public class CustomExceptionClass extends Exception {

	
		
		public  CustomExceptionClass(String message) {
			super(message);
		}
		
		public  void findById(int id) throws CustomExceptionClass {
			
			
				throw new CustomExceptionClass(id+" not caccessable");
			
		}
		
}

