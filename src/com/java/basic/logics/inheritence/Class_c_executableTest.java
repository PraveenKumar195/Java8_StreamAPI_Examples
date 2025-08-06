package com.java.basic.logics.inheritence;

public class Class_c_executableTest {

	public static void main(String[] args) {
		
	//	Class_A a = new Class_A();
	//	a.m1();
		
	//	Class_B b =  new Class_A();  //compiletime error
	//	b.m1();
		
	//	Class_B b = new Class_B();
	//	b.m1();
		
		Class_A a = new Class_B();
		a.m1();
	}

}
