package Streams.java8.default_static_methods;

public class TestExecutableClass {

	
	public static void main(String[] args) {
		
		ImplementationClass obj = new ImplementationClass();
		
		//calling default methods from interfaces of same method signature, in order to achieve
		//this configure method in implementation class and call default methods, that configured method is 
		//called below 
		obj.tiger();
		
		//calling static method
		obj.animal_one();
		obj.animal_two();
		
		interfaceOne.tiger_static();
		interfaceTwo.tiger_static();
		
	}
	
}
