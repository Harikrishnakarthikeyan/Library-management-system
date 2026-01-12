package org.libraryManagementSystem;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Connection;


public class Members {
	Connection conn;
	Scanner scan;
//add the library members
	public Members(Connection conn,Scanner scan) {
		this.conn=conn;
		this.scan=scan;
		
	}
	public void addMembers() {
		System.out.println("Enter Your Name");
		scan.nextLine();
		String name=scan.nextLine();
		System.out.println("Enter Your Email");
		String email=scan.nextLine();
		System.out.println("Enter Your JoinDate (YYYY-MM-DD)");
		String joinDate=scan.nextLine();
		
		
		try {
			String query="insert into Members (name,email,joinDate) values (?,?,?)";
			PreparedStatement prepared= conn.prepareStatement(query);
			prepared.setString(1,name);
			prepared.setString(2,email);
			prepared.setString(3,joinDate);
			int affect=prepared.executeUpdate();
			if(affect>0) {
				System.out.println("Inserted successfully");
			}
			else {
				System.out.println("Fail to Insert");
			}
		}catch(SQLException e) {
			e.printStackTrace();
			
		}
	}
	public void viewMembers() {
		String query="select * from Members ";
		try {
			PreparedStatement prepared= conn.prepareCall(query);
			ResultSet rs=prepared.executeQuery();
			System.out.println("+----------+--------------+---------------------+------------+");
			System.out.println("| MemberID | Name         | Email               | JoinDate   |");
			System.out.println("+----------+--------------+---------------------+------------+");
			while(rs.next()) {
				int memberID=rs.getInt("MemberID");
				String name=rs.getString("name");
				String email=rs.getString("email");
				String joinDate=rs.getString("joinDate");
				System.out.printf("| %-8s | %-12s | %-19s | %-9s |\n",memberID,name,email,joinDate);
				System.out.println("+----------+--------------+---------------------+------------+");
			}
			
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
