package com.practice;

public class ObjectCountDemo {
	static String SchoolName = "NOBLE HIGH SCHOOL";
	static int School_Id = 101;

	String StudentName;
	int Student_ID;
	static int n = 0;

	{
		n = n + 1;
	}

	public static void main(String[] args) {
		System.out.println("SCHOOL NAME : " + SchoolName);
		System.out.println("SCHOOL ID : " + School_Id);
		System.out.println("*************************************");

		ObjectCountDemo school = new ObjectCountDemo();
		school.StudentName = "SHUBHAM";
		school.Student_ID = 301;
		System.out.println("StudentName : " + school.StudentName);
		System.out.println("StudentName : " + school.Student_ID);
		System.out.println("Object Count : " + n);

		System.out.println("*************************************");

		ObjectCountDemo school1 = new ObjectCountDemo();
		school1.StudentName = "FREAKS";
		school1.Student_ID = 302;
		System.out.println("StudentName : " + school1.StudentName);
		System.out.println("StudentName : " + school1.Student_ID);
		System.out.println("Object Count : " + n);

		System.out.println("*************************************");

		ObjectCountDemo school2 = new ObjectCountDemo();
		school2.StudentName = "MS OFFICE";
		school2.Student_ID = 303;
		System.out.println("StudentName : " + school2.StudentName);
		System.out.println("StudentName : " + school2.Student_ID);
		System.out.println("Object Count : " + n);

		System.out.println("*************************************");

		ObjectCountDemo school3 = new ObjectCountDemo();
		school3.StudentName = "ZENETESU";
		school3.Student_ID = 304;
		System.out.println("StudentName : " + school3.StudentName);
		System.out.println("StudentName : " + school3.Student_ID);
		System.out.println("Object Count : " + n);

		System.out.println("*************************************");

	}
}
