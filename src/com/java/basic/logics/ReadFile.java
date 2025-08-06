package com.java.basic.logics;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Optional;
import java.util.Scanner;

public class ReadFile {

	public static void main(String[] args) throws FileNotFoundException {
		
		String path= "D:\\logs\\test_sample.txt";
		
		File file = new File(path);
		
		Scanner sc = new Scanner(file);
		
		//System.out.println(sc.nextLine());
		
		String[] arr= sc.nextLine().split(";");
		
		for(String str: arr)
		System.out.print(str+" ");
		
		System.out.println(sc.nextLine());
		try {
		if(sc.next()==null)
		System.out.println("End of file ");
		}catch (Exception e) {
			System.out.println("End of file");
		}
	}
}
