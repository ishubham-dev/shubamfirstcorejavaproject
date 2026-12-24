package com.practice;

public class Variables {
	static String League_Name = "IPL";
	static int League_ID = 91;

	String Team_Name;
	int TeamID;

	public static void main(String[] args) {
		System.out.println("************INDIAN PREMEIRE LEAGUE************");

		Variables csk = new Variables();
		csk.Team_Name = "CHENNAI SUPER KINGS ";
		csk.TeamID = 1;

		System.out.println("League Name : " + League_Name);
		System.out.println("LeagueID : " + League_ID);
		System.out.println("Team Name : " + csk.Team_Name);
		System.out.println("Team ID : " + csk.TeamID);

		System.out.println("******************************************");

		Variables mi = new Variables();
		mi.Team_Name = "MUMBAI INDIANS";
		mi.TeamID = 2;

		System.out.println("League Name : " + League_Name);
		System.out.println("LeagueID  : " + League_ID);
		System.out.println("Team Name : " + mi.Team_Name);
		System.out.println("Team ID" + mi.TeamID);

		System.out.println("******************************************");

		Variables rcb = new Variables();
		rcb.Team_Name = "ROYAL CHALLENGERS BANGLOR";
		rcb.TeamID = 3;

		System.out.println("League Name : " + League_Name);
		System.out.println("LeagueID  : " + League_ID);
		System.out.println("Team Name : " + rcb.Team_Name);
		System.out.println("Team ID" + rcb.TeamID);

		System.out.println("******************************************");

		Variables srh = new Variables();
		srh.Team_Name = "SUNRISERS HYDERABAD";
		srh.TeamID = 4;

		System.out.println("League Name : " + League_Name);
		System.out.println("LeagueID  : " + League_ID);
		System.out.println("Team Name : " + srh.Team_Name);
		System.out.println("Team ID" + srh.TeamID);

		System.out.println("******************************************");

		Variables pbks = new Variables();
		pbks.League_Name = "Big Bash";
		pbks.League_ID = 2;
		pbks.Team_Name = "PUBJAB KINGS";
		pbks.TeamID = 5;

		System.out.println("League Name : " + League_Name);
		System.out.println("LeagueID  : " + League_ID);
		System.out.println("Team Name : " + pbks.Team_Name);
		System.out.println("Team ID" + pbks.TeamID);

		System.out.println("******************************************");

		Variables kkr = new Variables();
		kkr.Team_Name = "KOLKATA KNIGHT RIDERS";
		kkr.TeamID = 6;

		System.out.println("League Name : " + League_Name);
		System.out.println("LeagueID  : " + League_ID);
		System.out.println("Team Name : " + kkr.Team_Name);
		System.out.println("Team ID" + kkr.TeamID);

		System.out.println("******************************************");
		String new_league = "THE 100's";
		int LeagueID = 3;

		Variables h = new Variables();
		h.Team_Name = "SUNRISERS BASTON";
		h.TeamID = 7;

		System.out.println("League Name : " + new_league);
		System.out.println("LeagueID  : " + LeagueID);
		System.out.println("Team Name : " + h.Team_Name);
		System.out.println("Team ID : " + h.TeamID);

		System.out.println("******************************************");

		int x = 10 + 12;
		System.out.println("SUM OF X : " + x);

	}

}
