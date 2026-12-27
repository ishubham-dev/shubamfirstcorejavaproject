package com.practice;

public class BlocksDemo {
	static {
		System.out.println("static Block Loaded");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Loaded");
		BlocksDemo d2 = new BlocksDemo();
		d2.main();
		System.out.println("Main Method Ended");

	}

	void main() {
		System.out.println("instance method Loaded");

	}

	{
		System.out.println(" instance Block Loaded");
	}

}
