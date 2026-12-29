package com.practice;

public class TestMethods2 {
	static {
		System.out.println("static block called");
	}

	{
		System.out.println("instance block called");

	}

	public static void hi() {
		System.out.println("Method1 called");
		method3();

	}

	void method2() {
		System.out.println("Method2 CALLED");

	}

	static void method3() {
		System.out.println("Method3 called");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		hi();
		TestMethods2 t = new TestMethods2();
		t.method2();
		System.out.println("Main Method Ended");

	}

}
