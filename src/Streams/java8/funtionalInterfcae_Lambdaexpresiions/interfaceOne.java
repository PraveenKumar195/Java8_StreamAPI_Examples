package Streams.java8.funtionalInterfcae_Lambdaexpresiions;

@FunctionalInterface
public interface interfaceOne {

	int operation(int a, int b);
	
	
	default void printLine() {
		System.out.println("This is default method in interfaceOne");
	}
	
}
