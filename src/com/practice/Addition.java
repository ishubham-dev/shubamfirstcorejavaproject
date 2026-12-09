package com.practice;

import java.util.Scanner;

public class Addition {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the value of SUM");
		int n = sc.nextInt();
		int sum = 0;

		for (int i = 1; i <= n; i = i + 1) {
			sum = sum + i;
			System.out.println("VALUE OF N " + sum);
		}

	}

}
