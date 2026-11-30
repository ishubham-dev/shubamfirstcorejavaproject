package com.practice;

import java.util.Scanner;

public class SquareRoot {
	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();

		for (int i = 1; i < n; i++) {

			if (i * i == n) {
				System.out.println("Square root of given number is:" + i);
			}
		}

	}

}
