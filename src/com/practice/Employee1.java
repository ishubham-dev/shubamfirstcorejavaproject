package com.practice;

public class Employee1 {
	int empid;
	String empName;
	int Salary;

	static String companyName = "Wipro";

	public static void company() {
		System.out.println("Commapany name : " + companyName);
	}

	void emp() {
		System.out.println("Employee Details");
		System.out.println(companyName);
		System.out.println(empid);
		System.out.println(empName);
		System.out.println(Salary);
	}

	public static void main() {

		company();

		Employee1 emp = new Employee1();
		emp.empid = 101;
		emp.empName = "MSOFFICE ";
		emp.Salary = 35000;
		emp.emp();

		Employee1 emp1 = new Employee1();
		emp1.empid = 101;
		emp1.empName = "SHUBHAM";
		emp1.Salary = 25000;
		emp1.emp();

		Employee1 emp2 = new Employee1();
		emp2.empid = 103;
		emp2.empName = "FREAKS";
		emp2.Salary = 40000;
		emp2.emp();

	}

}
