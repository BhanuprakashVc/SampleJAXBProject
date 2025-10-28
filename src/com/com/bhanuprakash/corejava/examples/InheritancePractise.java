package com.bhanuprakash.corejava.examples;

public class InheritancePractise {

	public static void main(String... args) {
		A a = new A();
		A.print(); // print is static method 
		a.print(); // print is static method
		a.read(); // read is non-static method
		printLine();
		
		AChild ac = new AChild();
		AChild.print(); // print is static method
		ac.print();  // print is static method
		ac.read(); // read is non-static method
		ac.output();
		printLine();

		System.out.println("\n");

// Here, ac = a ; // will throw Compile time error.
		
//****** // ac = (AChild) a; 
//	==> child object = parent object will throw ClassCastException.
		
	a = new AChild(); 
	AChild.print(); 
	a.print(); // print is static method
	a.read(); // read is non-static method
	if(a instanceof AChild) {
		
		//a = new AChild();
		((AChild)a).output(); 
		//**** //((child object) parent object).method is valid.
			
	// Downcasting means 
			// => child ref/object = parent object will throw compile error with implicit casting / direct assigning.
	// Downcasting means 
			// => child ref/object = parent object with explicit casting 
		}
		printLine();
			
		// CONCLUSION: 
		// Static binding is overridden by Parent but Dynamic binding is overridden by Child class 
		// though parent instance is used to call methods.
	}
	
	static void printLine() {
		String s = "********************************************************";
		System.out.println(s);
	}
	
}

class A {
	
	public A() {
		System.out.println("A's constructor is called");
	}
	
	public static void print() {
		System.out.println("A's print method is called***");
	}
	
	public void read() {
		System.out.println("A's read method is called");
	}
}

class AChild extends A{

	public AChild() {
		//super();
		System.out.println("AChild's constructor is called");
	}
	public static void print() {
		System.out.println("AChild's print method is called**");
	}
	
	public void read() {
		System.out.println("AChild's read method is called");
	}
	
	public void output() {
		System.out.println("output(): ============================");
	}
}
