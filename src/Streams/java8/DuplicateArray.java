package Streams.java8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DuplicateArray {

	public static void main(String[] args) {
		
		String[] arr= {"Alice", "Bob", "Charlie", "Alice", "David",
	            "Eve", "Frank", "Charlie", "Grace", "Bob",
	            "Hannah", "Ivy", "Jack", "Kevin", "Liam"};
		
		Map<String, Integer> hmap = new HashMap<>();
		
	/*	for (int i=0; i<arr.length;i++) 
			
			if (!hmap.containsKey(arr[i]))
				hmap.put(arr[i], 1);
			else 	
				hmap.put(arr[i], hmap.get(arr[i])+1);	
			
*/
		for(String key : arr)
			hmap.put(key, hmap.getOrDefault(key, 0)+1);
		
		System.out.println(hmap);
		
		String[] keys = hmap.entrySet()
						.stream()
						.filter(entry -> entry.getValue()>1)
						.map(Map.Entry::getKey)
						.toArray(String[]::new);
		
		//System.out.println(keys);
		
		for(String key: keys)
		System.out.print(key+" ");
	}
	
}
