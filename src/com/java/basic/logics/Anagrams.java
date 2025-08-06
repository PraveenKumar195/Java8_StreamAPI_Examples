package com.java.basic.logics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Anagrams {

	
	public static void main(String[] args) {
		
		
		String str = "123212";
	//	String str = "478566785";
		int count = getOperationsCount(str);
		
		System.out.println("Count: "+ count);

	}

	private static int getOperationsCount(String str) {
		
		//String str2;
		StringBuilder str1 = new StringBuilder();
		StringBuilder str2 = new StringBuilder();
		for(int i=(str.length()/2), j=0 ; i<str.length(); i++, j++) {
			
			str1.append(str.charAt(j));
			str2.append(str.charAt(i));
		}
		
		char[] arr1 = str1.toString().toCharArray();
		char[] arr2 = str2.toString().toCharArray();
	//	System.out.println(arr2);
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		System.out.println(arr1);
		System.out.println(arr2);
		
		List<Integer> l1 = new ArrayList<>();
		List<Integer> l2 = new ArrayList<>();
		
		for(int i=0; i<arr2.length; i++) {
			
			l1.add((int)arr1[i]);
			l2.add((int)arr2[i]);	
		}
		System.out.println(l1);
		System.out.println(l2);
		
		
		for(int i:l2) {
			for(int j=0; j<l1.size(); j++) {
				
				if (i == l1.get(j))
					l1.remove(j);
				
			}
			
		}
		
		
		return l1.size();
	}

}
