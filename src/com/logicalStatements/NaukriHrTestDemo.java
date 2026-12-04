package com.logicalStatements;

import java.util.Scanner;

public class NaukriHrTestDemo {
	public static void main(String[] args) {
		System.out.println("-------------Main Method Started--------------");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your name");
		String name = sc.nextLine();

		System.out.println("Enter Your CGPA");
		float cgpa = (float) sc.nextDouble();

		if (cgpa >= 5) {
			System.out.println("---------You are Eligible for the role-----------");
		} else {
			System.out.println("CGPA NOT AS PER EXPECTATION");
			return;
		}
		System.out.println("Enter your age");
		int age = sc.nextInt();
		sc.nextLine();

		if (age >= 18) {
			System.out.println("--------You Can Apply for the job----------");
		} else {
			System.out.println("Not Elgible for job");
			return;

		}

		System.out.println("Enter Your College Course");
		String course = sc.nextLine();

		if (course.equalsIgnoreCase("BTECH") || course.equalsIgnoreCase("M-TECH")
				|| course.equalsIgnoreCase("MASTERS")) {
			System.out.println("-------Course ACCEPTED------	");
		} else {
			System.out.println("PROFILE NOT MATCHING");
			return;
		}

		System.out.println("ENTER YEARS OF EXPERIANCE");
		double exp = sc.nextDouble();
		sc.nextLine();

		if (exp >= 3) {
			System.out.println("GREAT PERFECT!!");

		} else {
			System.out.println("OH NEED TO BE EXPERIANCED");
			return;

		}

		System.out.println("Enter your email");
		String mail = sc.nextLine();

		if (mail.contains("@") && mail.endsWith(".com") && mail.charAt(0) >= 'a' && mail.charAt(0) <= 'z') {
			System.out.println("Email verified");

		}

		else {
			System.out.println("Invalid Email");
			return;

		}

		System.out.println("Enter Your Mobile Number");
		String number = sc.nextLine();

		if (number.length() == 10 || number.charAt(0) == '9' || number.charAt(0) == '6' || number.charAt(0) == '7') {

			System.out.println("Mobile number Valid");
		} else {
			System.out.println("Enter a valid number");
			return;
		}

		System.out.println("Enter your Location  ");
		String Loc = sc.next();

		if (Loc.equalsIgnoreCase("Hyderabad") || Loc.equalsIgnoreCase("Mumbai") || Loc.equalsIgnoreCase("Banglore")
				|| Loc.equalsIgnoreCase("pune")) {
			System.out.println("You Can apply further");

		} else {
			System.out.println("Sorry we cannot hire from your location");
			return;
		}

		System.out.println("Wiling to Relocate");
		String Reloc = sc.next();

		if (Loc.equalsIgnoreCase("yes")) {
		}

		System.out.println("Notice Peroid");
		int np = sc.nextInt();

		if (np >= 30) {
		}

		System.out.println("Enter the expected salary");
		int sal = sc.nextInt();
		if (sal >= 10) {
			System.out.println("Great Entry level package");

		}

		System.out.println("--------Main Method Ended------");

	}
}
