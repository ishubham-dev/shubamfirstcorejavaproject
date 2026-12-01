package com.practice;

import java.util.Scanner;

public class DecimalSquare {
	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number n");
		double n = sc.nextDouble();

		for (double i = 1; i <= n; i = i + 0.1) {

			if (i * i == n) {
				System.out.println("Square of Decimal number is "+i);

			}

		}
	}
}
