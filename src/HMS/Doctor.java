package HMS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor {
	
	private Connection connection;

	// Constructor to assign the connection
	public Doctor(Connection connection) {
		this.connection = connection;
	}

	// This method displays all doctors from the database
	public void viewDoctors() {
		String query = "select * from Doctors";  // SQL query to get all doctor records

		try {
			// Preparing the SQL query
			PreparedStatement preparedStatement = connection.prepareStatement(query);

			// Storing the result of the query
			ResultSet resultset = preparedStatement.executeQuery();

			// Printing table header
			System.out.println("Doctors: ");
			System.out.println("+------------+-------------+---------------+");
			System.out.println("| Doctors ID | Name        | Specilization |");
			System.out.println("+------------+-------------+---------------+");

			// Looping through each doctor record
			while (resultset.next()) {
				int id = resultset.getInt("id");  // getting doctor id
				String name = resultset.getString("name");  // getting doctor name
				String specilization = resultset.getString("Specilization");  // getting specialization

				// Printing one row of doctor info
				System.out.printf("|%-12s|%-13s|%-15s|\n", id, name, specilization);
				System.out.println("+-------------+-------------+--------------+");
			}
		} catch (SQLException e) {
			e.printStackTrace();  // If there's an error, show it
		}
	}

	// This method checks if a doctor exists with the given ID
	public boolean getDoctorsByID(int id) {
		String query = "select * from Doctors where ID = ?";  // SQL to find doctor by ID

		try {
			// Preparing the statement with parameter
			PreparedStatement preparedstatement = connection.prepareStatement(query);
			preparedstatement.setInt(1, id);  // setting doctor ID in query

			// Running the query and storing result
			ResultSet resultset = preparedstatement.executeQuery();

			// If at least one record found, return true
			if (resultset.next()) {
				return true;
			} else {
				return false;  // If not found, return false
			}
		} catch (SQLException e) {
			e.printStackTrace();  // show any errors
		}
		return false;  // if exception occurs, return false
	}
}

	


