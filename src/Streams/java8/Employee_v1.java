package Streams.java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Employee_v1 {

	
		// TODO Auto-generated method stub
			//System.out.println("praveen");
		
		private String Ename;
		private int sal;
		
		public Employee_v1(String ename, int sal) {
			super();
			this.Ename  = ename;
			this.sal = sal;
		}
		public String getEname() {
			return Ename;
		}
		public void setEname(String ename) {
			Ename = ename;
		}
		public int getSal() {
			return sal;
		}
		public void setSal(int sal) {
			this.sal = sal;
		}
		@Override
		public String toString() {
			return "Employee [Ename=" + Ename + ", sal=" + sal + "]";
		}
		
		public static void main(String[] args) {
			
			List<Employee_v1> empList = new ArrayList<>();
			
			empList.add(new Employee_v1("Raju", 6000));
			empList.add(new Employee_v1("Ravi", 7000));
			empList.add(new Employee_v1("Ragu", 4000));
			empList.add(new Employee_v1("Ramu", 8000));  
			
			// Extract list of employee whose income is more than 5000 using java 8
			
			List<Employee_v1> newList = empList.stream()
									.filter(emp -> emp.getSal()>5000)
									.collect(Collectors.toList());
			/*for(Employee e: newList)
				System.out.println(e.getEname());*/
			newList.forEach(System.out::println);
			
			
			System.out.println();
			
			List<Employee_v1> sortList = empList.stream()
										.sorted(Comparator.comparingInt(Employee_v1::getSal))
										.collect(Collectors.toList());
			sortList.forEach(System.out::println);
			
			System.out.println();
			
			List<Employee_v1> nameList = empList.stream()	
										.sorted(Comparator.comparing(Employee_v1::getEname))
										.collect(Collectors.toList());
			
			nameList.forEach(System.out::println);
			
			
		}

}

/*
 * List<Employee> empList = new ArrayList<>();
 * 
 * empList.add(new Employee("Praveen0", 4000));
 * empList.add(new Employee("Praveen1", 7000));
 * 
 * List<Employee> filerList = empList.stream()
 * 								.filer(emp -> emp.getSal()>50000)
 * 								.collect(Collectors.toList());
 * 
 * filerList.forEach(System.out::println));
 * 
 * 
 * 
 * 
 * List<Employee> sortList = empList.stream()
 * 								.sorted(comparator.comparingInt(Employee::getSal))
 * 								.collect(Collectors.toList());
 * sortList.forEach(System.out::println);
 * 
 */


