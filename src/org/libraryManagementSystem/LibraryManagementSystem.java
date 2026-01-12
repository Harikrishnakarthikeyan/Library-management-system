package org.libraryManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class LibraryManagementSystem {
	private static final String url="jdbc:mysql://localhost:3306/LibraryDB";
	private static final String username="root";
	private static final String password="root";

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection(url,username,password);
			Members members=new Members(conn,scanner);
			while(true) {
				System.out.println("Library Management System");
				System.out.println("1.Add the Library members");
				System.out.println("2.view the Library Members");
				System.out.println("3.Exit");
				int choice=scanner.nextInt();
				switch(choice) {
				case 1:
					members.addMembers();
					break;
				case 2:
					members.viewMembers();
				break;
				case 3:
					return;
				default:
					continue;
					
					
				
				}
			}
			
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}
