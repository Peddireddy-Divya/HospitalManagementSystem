package HMS;

import java.sql.*;
import java.util.Scanner;

public class Patient {
	private Connection connection;
	private Scanner scanner;

	// Constructor to set up the connection and scanner
	public Patient(Connection connection, Scanner scanner) {
		this.connection = connection;
		this.scanner = scanner;
	}

	// This method adds a new patient into the database
	public void addPatient() {
		System.out.println("Enter Patient's Name");
		String name = scanner.next();  // taking name input

		System.out.println("Enter Patient's Age");
		int age = scanner.nextInt();  // taking age input

		System.out.println("Enter Patient's Gender");
		String gender = scanner.next();  // taking gender input

		try {
			// SQL query to insert patient details
			String Query = "Insert into patients(name, age, gender) values (?, ?, ?)";
			PreparedStatement preparedStatement = connection.prepareStatement(Query);

			// Setting values in the query
			preparedStatement.setString(1, name);
			preparedStatement.setInt(2, age);
			preparedStatement.setString(3, gender);

			// Executing the insert query
			int affectedRows = preparedStatement.executeUpdate();

			// Checking if patient was added successfully
			if (affectedRows > 0) {
				System.out.println("Patient Added Successfully");
			} else {
				System.out.println("Failed to add Patient!!");
			}
		} catch (SQLException e) {
			e.printStackTrace();  // show error if any
		}
	}

	// This method displays all patient details
	public void viewPatients() {
		String query = "select * from patients";  // SQL query to get all patients

		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			ResultSet resultset = preparedStatement.executeQuery();  // storing data

			// Printing table header
			System.out.println("Patients: ");
			System.out.println("+-------------+-------------+------+---------+");
			System.out.println("| Patient ID  | Name        | Age  | Gender  |");
			System.out.println("+-------------+-------------+------+---------+");

			// Looping through patient records
			while (resultset.next()) {
				int id = resultset.getInt("id");  // getting ID
				String name = resultset.getString("name");  // getting name
				int age = resultset.getInt("age");  // getting age
				String gender = resultset.getString("gender");  // getting gender

				// Printing one row of patient info
				System.out.printf("|%-13s|%-13s|%-6s|%-9s|\n", id, name, age, gender);
				System.out.println("+-------------+-------------+------+---------+");
			}
		} catch (SQLException e) {
			e.printStackTrace();  // show error
		}
	}

	// This method checks if a patient exists with given ID
	public boolean getPatientByID(int id) {
		String query = "select * from patients where ID = ?";  // SQL to find patient by ID

		try {
			PreparedStatement preparedstatement = connection.prepareStatement(query);
			preparedstatement.setInt(1, id);  // set ID

			ResultSet resultset = preparedstatement.executeQuery();

			// Return true if found
			if (resultset.next()) {
				return true;
			} else {
				return false;  // if not found
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;  // default return
	}
}

		
			
	
			
				
			


			
				
	


		
	
	


	

