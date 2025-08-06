package Streams.java8.streams;

public class Employee {

	
	private int id;
	private String name;
	private String city;
	private int age;
	private String gender;
	private String department;
	private int yearOfJoining;
	private double salary;
	
	
	

	public Employee(int id, String name, int age, String gender, String department, int yearOfJoining, double salary,
			String city) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.department = department;
		this.yearOfJoining = yearOfJoining;
		this.salary = salary;
		this.city = city;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public void setYearOfJoining(int yearOfJoining) {
		this.yearOfJoining = yearOfJoining;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getCity() {
		return city;
	}
	public int getAge() {
		return age;
	}
	public String getGender() {
		return gender;
	}
	public String getDepartment() {
		return department;
	}
	public int getYearOfJoining() {
		return yearOfJoining;
	}
	public double getSalary() {
		return salary;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", city=" + city + ", age=" + age + ", gender=" + gender
				+ ", department=" + department + ", yearOfJoining=" + yearOfJoining + ", salary=" + salary + "]";
	}
	
	
	
}
/*
--------------------------------
employee.stream().skip(3);

map(),filter(),limit(3),skip(),count(),anyMatch(),allMatch(),nonMatch(), findAny()

boolean isUndeAge= employee.stream().anyMatch(e->e.getAge()<18);


allMatch() - checks for all objects satisfy predicate condition;
 boolean yearjoined = employee.stream().allMatch(e->e.getYearOfJoining()>2010)

//noneMatch()- opposite to the allMatch()
boolean nonmatch= employee.stream().noneMatch(emp->emp.getSlary()<10000)
	
//findAny() - get one value from out of all values;
Optinal<Employee> exitsOrnot = employee.stream().findAny().get()


//findFirst() - get first element of list 
employee.stream().findFirst().get();
		
		
//sorted()
Get employee id's in sorted order

employees.streams().map(e-> e.getIds())
					.sorted() // stream of intergers 
					.toList();

//sorted() , comparartor argument

//Define sorting based on employee id's

List<Employee> sortedEMployee=  employees.stream()
			.sort((e1,e2) -> {
				
				return e.getId()-e2.getId()
			}).toList()
			
		
//minimum salary  employee details
			employees.stream().min((e1,e2)->(int)(e1.getSalary()-e2.getSalary()))
			.get();
		

//maximum salary employee deatils 
			employees.stream()
				.max((e1,e2)->(int) (e1.getSalary()-e2.salary()))
				.get();
			
//average () - average salary of employees
			

*/
