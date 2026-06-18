package com.learnJDBC;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CodeOpt {

	public static void main(String[] args) {
		
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
	
		String URL = "jdbc:mysql://localhost:3306/JDBCMySQL";
		
		String Username = "root";
		String Password = "divyareddy";
		
		String query = "select * from STUDENTS";
		
		try {
       	 con = DriverManager.getConnection(URL,Username,Password);
       	 stmt = con.createStatement();
       	 rs = stmt.executeQuery(query);
		
		
while(rs.next()) {
			
			System.out.println("______________________");

			int ID = rs.getInt("ID");
			String NAME = rs.getString("name");
			String DEPT = rs.getString("DEPT");
			
			System.out.println("Student ID : "+ID);		
			System.out.println("Student NAME : "+NAME);
			System.out.println("Student DEPT : "+DEPT);
			
			System.out.println("______________________");
}
			rs.close();
			stmt.close();
			con.close();
		}
			
			catch(SQLException e)
	         {
	        	 System.out.println("In catch"+e.getMessage());
	         }
		finally {
			if(con != null) {
				try {
					rs.close();
					stmt.close();
					con.close();
					System.out.println("Terminated Successsfully");
				}
				catch(Exception e) {
					System.out.println("Oops ! some serious issue");

				}
		}
		
		}

	}

}


