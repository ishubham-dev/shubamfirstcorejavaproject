package com.practice;

public class StaticBlocksDemo {

	static {

		System.out.println("Good Morning ");
	}
	{
		System.out.println("Hello Guys ");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started ");
		StaticBlocksDemo d1 = new StaticBlocksDemo();
		System.out.println("Main Method Ended");

	}

	{
		System.out.println("Hello Guys 2F");
	}
	static {
		System.out.println("Good Afternoon");
	}

}
