package Streams.java8.default_static_methods;

public interface interfaceOne {

	public void animal_one();
	
	default void tiger() {
		System.out.println("This is tiger default method in interfaceOne");
	}
	
	static void tiger_static() {
		System.out.println("This is tiger static method in interfaceOne");
		
	
	}
	
	default void tiger5() {
		System.out.println("This is tiger5 default method in interfaceOne");
	}
	
	
}
