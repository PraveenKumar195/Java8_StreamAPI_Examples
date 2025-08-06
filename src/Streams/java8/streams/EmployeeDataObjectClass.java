package Streams.java8.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;import java.util.TooManyListenersException;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import Streams.java8.streams.Employee;

public class EmployeeDataObjectClass {

	
	@SuppressWarnings("unchecked")
	public static void main(String[] args) throws InterruptedException {
		
	List<Employee> employees= new ArrayList<>();
	
/*	//Employee(
				int id, String name, 
				int age, String gender, 
				String department, int yearOfJoining, 
				double salary, String city)
	 */
	employees.add(new Employee(6,"praveen", 43 , "Male", "Security", 2016, 19500.0, "Pune"));
	employees.add(new Employee(7,"yesh", 35 , "Male", "Finance", 2010, 27000.0, "Pune"));
	employees.add(new Employee(3,"arjun", 29 , "Male", "Infra", 2012, 18000.0, "Hyderabad"));
	employees.add(new Employee(8,"ragu", 31 , "Male", "Development", 2015, 34500.0, "Pune"));
	employees.add(new Employee(9,"ramu", 24 , "Female", "Sales", 2016, 11500.0, "Hyderabad"));
	employees.add(new Employee(10,"raju", 25 , "Female", "Sales", 2009, 22500.0, "pune"));
	employees.add(new Employee(2,"revanth", 25 , "Male", "Sales", 2015, 13500.0, "Hyderabad"));
	employees.add(new Employee(4,"ramesh", 28 , "Female", "Development", 2014, 32500.0, "pune"));
	employees.add(new Employee(5,"ramudu", 27 , "Female", "HR", 2013, 22700.0, "pune"));
	employees.add(new Employee(1,"ramarao", 32 , "Female", "HR", 2011, 25000.0, "Hyderabad"));
	//employees.add(new Employee(6,"six", 43 , "Male", "Security", 2016, 10500.0, "pune"));

	System.out.println(employees);
	
	
	System.out.println();
	
	//department wise highest salary
	Map<String, Optional<Employee>> dept_1st_Sal= 
			
			employees.stream().collect(
			Collectors.groupingBy( 
					Employee::getDepartment
					, Collectors.collectingAndThen(
							Collectors.toList()
							, list->list.stream()
											.sorted(
									                Comparator.comparingDouble(Employee::getSalary)
									                .reversed()
									                )
											.findFirst()
							)));
							
	System.out.println(dept_1st_Sal);
	//get minimum salary employee details;
	
	Employee emp = employees.stream()
								.min((e1,e2) -> (int)(e1.getSalary()-e2.getSalary()))
								.get();
	System.out.println(emp);
					
	//sort the employee objects based on employee id's
	
	List<Employee> employeeSortedObjects = employees.stream()
														.sorted((e1,e2)-> e1.getId()-e2.getId())
														.toList();
	System.out.println(employeeSortedObjects)	;								
	
	
	//sort the employee objects based on employee names
	
		List<Employee> employeeSortedObjectsname = employees.stream()
															.sorted((e1,e2)-> e1.getName().compareTo(e2.getName()))
															.toList();
		System.out.println(employeeSortedObjectsname)	;	
		
	//get employee names in a sorted order
		
		System.out.println("Employee names in sorted order "+employees.stream()
				.sorted((e1,e2)-> (e1.getName().compareTo(e2.getName())))
				.map(e->e.getName())
				//.forEachOrdered(System.out::print);
				.toList());
		
		
		//average salary of employees
		
		double avg = employees.stream()
					.mapToDouble(e->e.getSalary())
					.average().getAsDouble();
		
		System.out.println("Average salary of Employees "+avg);
		
		
		//mapToInt, mapToDouble, mapToLong
		
		//peek() - find the employee objects whose joined before 2015 and track the number of objects 
		
		employees.stream().peek(System.out::print)
					.filter(e->e.getYearOfJoining()<2015)
					.toList();
		System.out.println();
		//average salary by each department of employee objects;
		
		Map<String, Double> dept_sal=  employees.stream()
					.collect(Collectors.groupingBy(Employee::getDepartment,
								Collectors.averagingDouble(Employee::getSalary)));
		
		
		System.out.println(dept_sal);
		
		
		//partioned by sal::
//		employees.stream().collect(Collectors.partitioningBy(Employee::getDepartment,
	//									Collectors.averagingDouble(Employee::getSalary)));
	
		
		//get the list of departments and count of employees a in a each city
		
		Map<String, Long> dept_emp_count = employees.stream().collect(
					Collectors.groupingBy(e->e.getDepartment()
											,Collectors.counting()));
		
		System.out.println("dept and count of emp's in each dept "+dept_emp_count);
		
		//get the list of cities and count of employees a in a each city
		
				Map<String, Long> cities_emp_count = employees.stream().collect(
							Collectors.groupingBy(e->e.getCity()
													,Collectors.counting()));
				
				System.out.println("cities and count of emp's in each city "+cities_emp_count);
				
				
				
		// get highest salary in each department
				
			Map<Object, Optional<Employee>>  emp_list=	employees.stream().collect(Collectors.groupingBy(

						emp1->emp1.getDepartment()
						, Collectors.maxBy((e1,e2)-> (int)(e1.getSalary()-e2.getSalary()))
						
						
						));
			
		/*	for( emp : emp_list){
				System.out.print("department "+ emp.getDepartment());
				System.out.println(" highest salary "+emp.getSalary());
			}
			
			*/
			System.out.println();
		emp_list.forEach((dept, emp2)-> {
			System.out.print("department "+dept);
			System.out.print(" name "+emp2.get().getName());
			System.out.print(" salary "+emp2.get().getSalary());
			System.out.println();
		});
			
		
		
		
		// get 2nd highest salary in each department
		
	Map<Object, Optional<Employee>> emp2nd_list = employees.stream().collect(Collectors.groupingBy(emp2->emp2.getDepartment(),
				Collectors.collectingAndThen(Collectors.toList()
						, list->list.stream()
						.sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).skip(1)
						.findFirst())
				
						)) ;  
	System.out.println();
	emp2nd_list.forEach((dept,emp1)->{
		System.out.print("department "+dept);
		System.out.print(" name "+ ( emp1.isPresent()?emp1.get().getName():"No 2nd Highest name"));
		System.out.print(" salary "+( emp1.isPresent()?emp1.get().getSalary():"No 2nd Highest salary"));
		System.out.println();
	});
		
	//	---------------
		List<String> fruits= List.of("Apple", "Banana", "Orange", "Grape", "Apple", "Banana", "Orange", "Grape"
				, "Orange", "Grape", "Apple", "Banana", "Orange");
		
		Map<String, Long> fruit_map= fruits.stream().collect(Collectors.groupingBy(
							Function.identity(),
							Collectors.counting()
							));
		System.out.println();
		System.out.println(fruit_map);
		
		// Convert list of string to uppercase
		
	List<String> upperCaseStringList=	fruits.stream()
											.map(s->s.toUpperCase())
											.toList();
	System.out.println();
	System.out.println(upperCaseStringList);
	
	
	//Count the number of strings starting with a specific letter Eg: "A"
	
	Long count = fruits.stream().map(s->s.startsWith("A"))
		//	.peek(System.out::println)
			.filter(s->s.booleanValue()==true)
			.collect(Collectors.counting());
	
	System.out.println();
	System.out.println("Number strings starts with 'A' is "+count);
	
	System.out.println();
	
	//Get names of top 3 highest-paid employees
	
		employees.stream()
			.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
			.peek(System.out::println)
			.limit(3)
			.map(e->e.getName())
			.forEach(System.out::println);
	
	//Find the second-highest salary using streams
		
	Optional<Employee> employee= 	employees.stream()
			.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
			.skip(1)
			.findFirst();
	System.out.println ("Second highest salary "+ 
			(employee.isPresent()?
					employee.get().getSalary()
						:"No such 2nd hihest salary"));
			
	
	
	
	String str = "Have a nice day";
	String[] str_arr= str.split(" ");
	//StringBuilder sb= new StringBuilder();
	for(String i: str_arr) {
	//	System.out.println(i);
		
		reverse(i);
		if (!i.equals(str_arr[str_arr.length-1])) {
			System.out.print(" ");
		}	
	}
	
	
	System.out.println();
	
	//Flatten a list of lists using flatMap
	List<List<Integer>> list= List.of(Arrays.asList(1,2,3,4), Arrays.asList(5,6,7,8));
	
	List<Integer> flaterList = list.stream()
								.flatMap(List::stream)
								.toList();
	
	System.out.println();
		System.out.println("FlatMap "+flaterList);
	
	
	//Find duplicate elements in a list
		
		System.out.println();
		
		List<Integer> list1 = List.of(1,2,3,4,3,2,5,4,5,7);
		
		Set<Integer> set1 = new HashSet<>();
		List<Integer> dup_list = list1.stream()
										.filter(l-> !set1.add(l))
										.toList();
		System.out.println("Given List: "+list1);
		System.out.println("Duplicate elements: "+dup_list);
		System.out.println("Set elements: "+set1);
		
	
	
	// Find the Longest Name
		
		System.out.println();
		
		employees.stream()
				
					.sorted(Comparator.comparing(e->((Employee) e).getName().length()).reversed())
					.peek(System.out::println)
					.limit(1)
					.map(e->e.getName())
					.forEach(System.out::print);
	
	System.out.println();
	//array - contains duplicate and unique elements, display duplicate elements:
		
		int[] arr_ = {4, 2, 3, 7, 4, 9, 2, 1, 3, 7, 6};
		
		Set<Integer> seen = new HashSet<>();
		
		Set<Integer> dup = new LinkedHashSet<>();
		
		
		
		for(int i=0; i< arr_.length;i++) {
			if(!seen.add(arr_[i])) {
				dup.add(arr_[i]);
		}}
		System.out.println("Duplicate elements "+ dup);
				
		//	String contains duplicate characters remove duplicate characters from the string
		
		String input = "programming";
		char[] char_arr= input.toCharArray();
		StringBuilder sb_str = new StringBuilder();
		
		Set<Character> seen1 = new LinkedHashSet<>();
		
		for(char c : char_arr) 			
			if(seen1.add(c))
				sb_str.append(c);
		System.out.println("input string: "+input+" After removing duplicates :"+sb_str.toString());
			
		//reverse a string without any pre-defined methods:
	
		String str_input1 = "praveen";		
		String rtr = "";
		for(int i =str_input1.length()-1 ; i>=0; i--)
			rtr +=str_input1.charAt(i);
		
		System.out.println(rtr);
		
		//string contains duplicate words and unique words , count words
		String sentance = "ram sam ram sam hello hari hari hello sam ravi";
		String[] word_arr  = sentance.split(" ");
		Map<String, Integer> map2 = new LinkedHashMap<>();
		
		for(String st: word_arr)
			map2.put(st, map2.getOrDefault(st, 0)+1);
	
		System.out.println(map2);
		
		for(Map.Entry<String, Integer> ent: map2.entrySet())
			System.out.println(ent.getKey()+" : "+ent.getValue());
	
		//string contains duplicate words and unique words , count words and sort the words based on count
		Map<String, Integer> map3 = new HashMap<>();
		
		for(String st: word_arr)
			map3.put(st, map3.getOrDefault(st, 0)+1);
	
		System.out.println(map3);
		
	List<Map.Entry<String, Integer>> list2  = new ArrayList<>(map3.entrySet());
	
	list2.sort((v1,v2)-> v2.getValue().compareTo(v1.getValue()));

	System.out.println("Sorted list: "+list2);
	
	for(Map.Entry<String, Integer> entry: list2)
		System.out.println(entry.getKey() +" : "+entry.getValue());
	
	//-----------amstrong number (153) = 1^3 + 5^3 + 3^3 
	
	int number = 153;
	int sum =0;
	int exp = String.valueOf(number).length();
	int check = number;
	while (check >0) {
		int digit = check%10;
		sum += Math.pow(digit, exp);
		check /=10;
	}
	System.out.println ("Amstrog number : "+sum);
	
	//sort number in the array without using pre-difined methods
	
	int[] a = {9, 3, 5, 1, 7, 9, 4, 8, 2, 6};
	for (int i =0; i<a.length; i++) {
		
		for(int j=0; j<a.length-i-1; j++) {
			
			if(a[j]>a[j+1]) {
				int temp = a[j];
				a[j] = a[j+1];
				a[j+1] = temp;
			}
				
		}
		
	}
	for(int a1: a) {
		System.out.print(a1+ " ");
	//	Thread.sleep(1000);
	}
	System.out.println();
	//sort employee objects based on names
	
	List<Employee> emp_name_sorted = employees.stream()
											.sorted((e1,e2)-> e1.getName().compareTo(e2.getName()))
											.toList();
	
	System.out.println("Employee objects sorted based on name "+ emp_name_sorted);
	
	
	
	
	String[] str_arr1 = {"Praveen", "Kumar", "Naveen", "Ram", "Ravi"};
	List<Integer> l12 = new ArrayList<>();
	Stream.of(str_arr1)
		.forEach(
				s-> System.out.print(s.length()+" ")
				);
	System.out.println();
	
/*	Stream.of(str_arr1)
	.forEach(
			s-> l12.add(s.length())
			);
	System.out.println(l12);  */
	
	Stream.of(str_arr1)
	.filter(s-> s.length()>3)
	.forEach(
			s-> System.out.print(s.length()+ " ")
			);
	
	
	System.out.println(); 
	
	
	
	
	
	
	}

	
	
	private static void reverse(String str) {
		int length = str.length();
		for(int i=length-1;i>=0;i--)
			System.out.print(str.charAt(i));
		
	}
	
	
	
	
	
	
	
}
