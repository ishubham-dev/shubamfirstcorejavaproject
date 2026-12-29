package com.practice;

public class TestMethodsDemo3 {
	static {
		System.out.println("static block called");
	}
	{
		System.out.println("Instance Block Called");
	}

	static void Hi() {

		System.out.println("Hi Method Called");
	}

	void method1() {

		System.out.println("Method1 called");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started ");
		TestMethodsDemo3 d = new TestMethodsDemo3();
		Hi();
		d.method1();
		System.out.println("Main Method Ended ");

	}

	static {
		System.out.println("Hello JVM");
	}

}
