package HMS;

import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {
	// These are the database connection details
	private static final String url = "jdbc:mysql://localhost:3306/hospital";
	private static final String username = "root";
	private static final String password = "divyareddy";

	public static void main(String[] args) {
		try {
			// Registering JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();  // show error if driver not found
		}

		Scanner scanner = new Scanner(System.in);

		try {
			// Connecting to the database
			Connection connection = DriverManager.getConnection(url, username, password);

			// Creating patient and doctor objects
			Patient patient = new Patient(connection, scanner);
			Doctor doctor = new Doctor(connection);

			// Main loop to show menu again and again
			while (true) {
				System.out.println("Hospital Management System");
				System.out.println("1.Add Patient");
				System.out.println("2.View Patient");
				System.out.println("3.View Doctor");
				System.out.println("4.Book Appointment");
				System.out.println("5.Exit");
				System.out.println("Please Enter Your Choice");

				int choice = scanner.nextInt();  // reading user input

				switch (choice) {
					case 1:
						// Add patient
						patient.addPatient();
						System.out.println();
						break;

					case 2:
						// View all patients
						patient.viewPatients();
						System.out.println();
						break;

					case 3:
						// View all doctors
						doctor.viewDoctors();
						System.out.println();
						break;

					case 4:
						// Book appointment
						bookAppointment(patient, doctor, connection, scanner);
						System.out.println();
						break;

					case 5:
						// Exit the program
						System.out.println("THANK YOU FOR USING HOSPITAL MANAGEMENT SYSTEM");
						return;

					default:
						System.out.println("Please Enter Valid Input");
						break;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();  // show connection errors
		}
	}

	// Method to book appointment between patient and doctor
	public static void bookAppointment(Patient patient, Doctor doctor, Connection connection, Scanner scanner) {
		System.out.println("Please Enter Patient ID");
		int patientID = scanner.nextInt();

		System.out.println("Please Enter Doctor ID");
		int doctorID = scanner.nextInt();

		System.out.println("Please Enter Appointment Date(YYYY_MM_DD");
		String appointmentDate = scanner.next();

		// Check if both patient and doctor exist
		if (patient.getPatientByID(patientID) && doctor.getDoctorsByID(doctorID)) {

			// Check if doctor is available on that date
			if (checkDoctorAvailability(doctorID, appointmentDate, connection)) {

				// SQL to insert appointment record
				String appointmentQuery = "INSERT INTO appointments (patients_id, doctor_id, appointment_date) VALUES (?, ?, ?)";

				try {
					PreparedStatement preparedStatement = connection.prepareStatement(appointmentQuery);
					preparedStatement.setInt(1, patientID);
					preparedStatement.setInt(2, doctorID);
					preparedStatement.setString(3, appointmentDate);

					int rowsAffected = preparedStatement.executeUpdate();

					if (rowsAffected > 0) {
						System.out.println("Appointment Booked");
					} else {
						System.out.println("Appointment could not be booked");
					}
				} catch (SQLException e) {
					e.printStackTrace();
				}
			} else {
				System.out.println("Doctor not available on this date !!!");
			}
		} else {
			System.out.println("Either doctor or patient doesn't exist!!");
		}
	}

	// Method to check if doctor already has an appointment on the given date
	public static boolean checkDoctorAvailability(int doctorID, String appointmentDate, Connection connection) {
		String query = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND appointment_date = ?";

		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, doctorID);
			preparedStatement.setString(2, appointmentDate);

			ResultSet resultset = preparedStatement.executeQuery();

			if (resultset.next()) {
				int count = resultset.getInt(1);  // how many appointments already

				if (count == 0) {
					return true;  // doctor is free
				} else {
					return false;  // doctor already booked
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}

		



						
					


       

			
	


