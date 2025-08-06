package Streams.java8.default_static_methods;

public interface interfaceTwo {

	public void animal_two();
	
	default void tiger() {
		System.out.println("This is tiger default method in interfacetwo");
	}
	
	static void tiger_static() {
		System.out.println("This is tiger_ static method in interfaceTwo");
	}
}
