package com.learnJDBC;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCInsertRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		String URL = "jdbc:mysql://localhost:3306/JDBCMySQL";
        String Username = "root";
        String Password = "divyareddy";
        try {
        	Class.forName("com.mysql.jdbc.driver");
        } catch(ClassNotFoundException e)
        {
        	 System.out.println("In catch"+e.getMessage());
        }
        try {
			con = DriverManager.getConnection(URL,Username,Password);
	       	stmt = con.createStatement();
	        stmt.execute("insert into Students values(3,'Sangeetha','IT')");
	        stmt.execute("insert into Students values(4,'Saina Nehwal','ECE')");
	        stmt.execute("insert into Students values(5,'Sania Mirza','EEE')");
	        stmt.execute("insert into Students values(6,'Sindhu','MECH')");
	        stmt.execute("insert into Students values(7,'Mary Kom','Chemical')");
	        stmt.execute("insert into Students values(8,'K Malleswari','Biotechnology')");
	        
			System.out.println("Successfully inserted");
			//rs.close();
			stmt.close();
			con.close();
		}
		catch(SQLException e) {
			System.out.println("In catch"+e.getMessage());
		}
        finally {
			if(con != null) {
				try {
					//rs.close();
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