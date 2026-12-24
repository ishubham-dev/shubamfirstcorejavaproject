package com.practice;

public class Employee {
	static String EmployeeName = "King";
	static int empSal = 5000;
	static int pfa = empSal % 3 / 100;
	static int Emp_PF = 150;
	static int Emp_GST = 150;
	static int Emp_Allowances = 100;

	static int Salary = (empSal - Emp_PF);

	static int Salary1 = (Salary - Emp_GST);
	static int Total_Salary = (Salary1 + Emp_Allowances);

	public static void main(String[] args) {

		System.out.println("Total Salary = " + Total_Salary);

	}

}
