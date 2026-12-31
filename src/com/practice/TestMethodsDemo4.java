package com.practice;

public class TestMethodsDemo4 {
	static void Method1() {
		System.out.println("Method 1 Called");
		Method2();
	}

	// Cannot make a static reference to the non-static method Method3() from the
	// type TestMethodsDemo4
	static void Method2() {

		System.out.println("Method 2 Called");
	}

	void Method3() {
		Method1();
		System.out.println("Method 3 Called");
		Method4();

	}

	void Method4() {
		System.out.println("Method 4 Called");

	}

	public static void main(String[] args) {
		TestMethodsDemo4 t1 = new TestMethodsDemo4();
		t1.Method3();

	}

}
