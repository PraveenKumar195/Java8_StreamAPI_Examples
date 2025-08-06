package com.java.basic.logics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 5, 6, 3};
        
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        
        // Find duplicates
        for (int num : arr) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        
        System.out.println("Duplicates in the array: " + duplicates);
        
        //Even numbers from list
        //-------------------------------------
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
        List<Integer> evenList= list.stream()
        							.filter(n->n%2==0)
        							.sorted()
        							.collect(Collectors.toList());
        System.out.println(evenList);
        
       // -------------------------------------
        int sum = list.stream()
        			.mapToInt(Integer::intValue)
        			.sum();
        System.out.println("Sum of map elements "+sum);
        
        Scanner sc = new Scanner(System.in);
       // int num=sc.nextInt();
       // String str=sc.next();
        
        int[] arr1 = {1,2,3,4,3,1,2,2,6};
        Map<Integer,Integer> map1 = new HashMap<>();
        
        for(int num1: arr1)
        	map1.put(num1, map1.getOrDefault(num1, 0)+1);
        //System.out.println("Array to Map: ");
        System.out.println("Array to Map: "+map1);
        	List<Integer> list1 = new ArrayList<>();
        for(int num1: arr1)
        	if(map1.get(num1)==1)
        		list1.add(num1);
        System.out.println("First uniqe elemet in the List "+list1);
        		
        
        
    }
}
