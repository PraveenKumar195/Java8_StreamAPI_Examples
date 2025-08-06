package Streams.java8.default_static_methods;

public class ImplementationClass implements interfaceOne, interfaceTwo {

	
	@Override
	public void tiger() {
		interfaceOne.super.tiger();
		interfaceTwo.super.tiger();
	}

	@Override
	public void animal_two() {
		
		interfaceOne.tiger_static();
	}

	@Override
	public void animal_one() {
		
		interfaceTwo.tiger_static();
	}
	

	

	

}
