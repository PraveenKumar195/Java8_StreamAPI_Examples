package Streams.java8.optional_class;

import java.util.Optional;

public class Optional_class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> name1 = getName();
		try {
		if(Optional.empty() != null) {
			System.out.println(name1.get());
		}}
		catch(Exception e) {
			System.out.println("Exception occured");
		}
		StringBuilder str = new StringBuilder();
		str.append("praveen ");
		str.toString().trim();
		System.out.println(str.toString().trim());
		
		
	}
	
	

	static public Optional<String> getName() {
		
		return null;
	}
	

}
