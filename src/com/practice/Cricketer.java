package com.practice;

public class Cricketer {
	/// creating static variables
	static String countryname;
	static int countryid;

	/// creating instance variable
	String cricketername;
	int jerseynumber;

	public static void main(String[] args) {

		System.out.println("INDIAN CRICKET TEAM DETAILS");

		/// Initializing static variable
		String countryname = "INDIA ";
		int countryid = 91;

		/// accessing static variables

		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);

		System.out.println("**********OBJ-1***************");

		Cricketer msd = new Cricketer();
		msd.cricketername = "MS DHONI ";
		msd.jerseynumber = 7;

		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Crickter Name : " + msd.cricketername);
		System.out.println("Jersey NUmber : " + msd.jerseynumber);

		System.out.println("*********OBJ-2***********");

		Cricketer virat = new Cricketer();
		virat.cricketername = "Virat Kohli";
		virat.jerseynumber = 18;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + virat.cricketername);
		System.out.println("JerseryNumber : " + virat.jerseynumber);

		System.out.println("*********OBJ-3***********");

		Cricketer rohit = new Cricketer();
		rohit.cricketername = "Rohit Sharma";
		rohit.jerseynumber = 45;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + rohit.cricketername);
		System.out.println("JerseryNumber : " + rohit.jerseynumber);

		System.out.println("*********OBJ-4***********");

		Cricketer kl = new Cricketer();
		kl.cricketername = "K LOKESH RAHUL";
		kl.jerseynumber = 1;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + kl.cricketername);
		System.out.println("JerseryNumber : " + kl.jerseynumber);

		System.out.println("*********OBJ-5***********");

		Cricketer jaddu = new Cricketer();
		jaddu.cricketername = "Ravindra jadeja";
		jaddu.jerseynumber = 8;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + jaddu.cricketername);
		System.out.println("JerseryNumber : " + jaddu.jerseynumber);

		System.out.println("*********OBJ-5***********");

		Cricketer surya = new Cricketer();
		surya.cricketername = "SuryaKumar Yadav";
		surya.jerseynumber = 33;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + surya.cricketername);
		System.out.println("JerseryNumber : " + surya.jerseynumber);

		System.out.println("*********OBJ-6***********");

		Cricketer iyer = new Cricketer();
		iyer.cricketername = "Shreyas Iyer";
		iyer.jerseynumber = 28;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + iyer.cricketername);
		System.out.println("JerseryNumber : " + iyer.jerseynumber);

		System.out.println("*********OBJ-7***********");

		Cricketer raina = new Cricketer();
		raina.cricketername = "Suresh Raina";
		raina.jerseynumber = 3;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + raina.cricketername);
		System.out.println("JerseryNumber : " + raina.jerseynumber);

		System.out.println("*********OBJ-8***********");

		Cricketer abhi = new Cricketer();
		abhi.cricketername = "Abhishek Sharma";
		abhi.jerseynumber = 4;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + abhi.cricketername);
		System.out.println("JerseryNumber : " + abhi.jerseynumber);

		System.out.println("*********OBJ-9***********");

		Cricketer sanju = new Cricketer();
		sanju.cricketername = "Sanju Samson";
		sanju.jerseynumber = 9;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + sanju.cricketername);
		System.out.println("JerseryNumber : " + sanju.jerseynumber);

		System.out.println("*********OBJ-10***********");

		Cricketer sachin = new Cricketer();
		sachin.cricketername = "Sachin Ramesh Tendulkar";
		sachin.jerseynumber = 10;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + sachin.cricketername);
		System.out.println("JerseryNumber : " + sachin.jerseynumber);

		System.out.println("*********OBJ-11***********");

		Cricketer rishab = new Cricketer();
		rishab.cricketername = "Rishab Pant";
		rishab.jerseynumber = 17;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + rishab.cricketername);
		System.out.println("JerseryNumber : " + rishab.jerseynumber);

		System.out.println("*********OBJ-12***********");

		Cricketer axar = new Cricketer();
		axar.cricketername = "Axar Patel";
		axar.jerseynumber = 20;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + axar.cricketername);
		System.out.println("JerseryNumber : " + axar.jerseynumber);

		System.out.println("*********OBJ-13***********");

		Cricketer harshit = new Cricketer();
		harshit.cricketername = "Harshit Rana";
		harshit.jerseynumber = 22;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + axar.cricketername);
		System.out.println("JerseryNumber : " + axar.jerseynumber);

		System.out.println("*********OBJ-14***********");

		Cricketer dube = new Cricketer();
		dube.cricketername = "Shivam Dube";
		dube.jerseynumber = 25;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + dube.cricketername);
		System.out.println("JerseryNumber : " + dube.jerseynumber);

		System.out.println("*********OBJ-15***********");

		Cricketer rutu = new Cricketer();
		rutu.cricketername = "Ruturaj Gaikwad";
		rutu.jerseynumber = 31;
		System.out.println("Country name : " + countryname);
		System.out.println("Cricketer countryid : " + countryid);
		System.out.println("Cricktername  :" + rutu.cricketername);
		System.out.println("JerseryNumber : " + rutu.jerseynumber);

		System.out.println("*********OBJ-AUS***********");
		Cricketer aussie = new Cricketer();
		aussie.cricketername = "Alex Carry";
		aussie.jerseynumber = 4;

		String countryname1 = "australia";
		int countryid1 = 61;

		System.out.println("Country name : " + countryname1);
		System.out.println("Cricketer countryid : " + countryid1);
		System.out.println("Cricketer name : " + aussie.cricketername);
		System.out.println("Jersey number" + aussie.jerseynumber);

	}

}
