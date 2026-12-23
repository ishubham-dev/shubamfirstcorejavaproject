package com.practice;

public class Student {
	static int a = 10;
	int b = 20;

	public static void main(String[] args) {
		Student s1 = new Student();
		System.out.println(a);
		a = a + 10;
		System.out.println(a);
		System.out.println(s1.b);
		s1.b = a + 10;
		Student s2 = new Student();
		System.out.println(a);
		System.out.println(s2.b);

	}

}
