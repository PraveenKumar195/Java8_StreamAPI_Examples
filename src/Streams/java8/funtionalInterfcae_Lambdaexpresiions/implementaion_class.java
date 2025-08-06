package Streams.java8.funtionalInterfcae_Lambdaexpresiions;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.WeakHashMap;

public class implementaion_class  {

	public static void main(String[] args) {
		
		
		interfaceOne addition =  (x,y)-> x+y;
		
		System.out.println(addition.operation(2, 6));
		
		addition.printLine();
		
		interfaceOne mutliplication = (int x, int y)-> {
										
												System.out.print("This is multiplication :");
												return x*y;
												};
		int result = mutliplication.operation(2, 3);
		System.out.println(result);
		mutliplication.printLine();
		
		//printLine();
		
		String str2= "Have a nice day";
		StringBuilder sb1 = new StringBuilder();
		StringBuilder sb2 = new StringBuilder();
		
		
		
		String[] words=str2.split(" ");
		
		for(String str: words) {
	
		sb2.append(sb1.append(str).reverse()).append(" ");	
			
		sb1.delete(0, sb1.toString().length());	
			
		}

		System.out.println(sb2.deleteCharAt(sb2.length()-1).toString());
		
		//First non- repeat character in given string
		String str="GeeksForGeeks";
		
		//LinkedHashMap return map in order of read , while HashMap returns non-order
		Map<Character, Integer> map = new LinkedHashMap<>();
		
		Set< Integer> set = new LinkedHashSet<>();
		for(Character c: str.toCharArray()) {
		//	System.out.println(c+" ");
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		System.out.println(map);
		
		for(Character c: map.keySet()) {
			if(map.get(c)==1) {
				System.out.println("First non-repeat character in the given string "+ c);
				break;
			}
				
		}
		
		
		
		
	}

	
	
}
