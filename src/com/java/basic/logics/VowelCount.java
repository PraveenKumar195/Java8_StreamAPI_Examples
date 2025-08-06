package com.java.basic.logics;

import java.util.ArrayList;
import java.util.List;

public class VowelCount {

	
	
	
	public static void main(String[] args) {
		
		String str = "Praveen KumAr";
	
		int vowel_count = vowelCount(str.toLowerCase());
		System.out.println("count: "+ vowel_count);
		

	}

	private static int vowelCount(String str) {
		
		List<Character> list = List.of('a', 'e', 'i', 'o', 'u');
		int count = 0;
		
		for(char c: str.toCharArray()) {
			
			if(list.contains(c))
				count++;
			
		}
		
		
		return count;
	}

}
