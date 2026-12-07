package com.practice;

import java.util.Scanner;

public class DecimalSquare {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Number");
		double n = sc.nextDouble();
		double ans = 0.0;

		int i = 1;
		while (i * i <= n) {
			ans = i;
			i++;

		}
		double value = 0.1;
		while (ans * ans <= n) {
			ans = ans + value;
		}
		ans = ans - value;

		value = 0.01;
		while (ans * ans <= n) {
			ans = ans + value;

		}
		ans = ans - value;

		value = 0.001;
		while (ans * ans <= n) {
			ans = ans + value;

		}
		ans = ans - value;

		System.out.println("Sqaure root of Given Decimal : " + ans);

	}

}