//package com.learnJDBC;
package hospital;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {
	//database connection details
	private static final String url="jdbc:mysql://localhost:3306/hospital";
	private static final String username="root";
	private static final String password="akshaya97$13";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//load jdbc driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		}catch(ClassNotFoundException e) {
			e.printStackTrace();    //print error if driver not found
		}
		Scanner sc=new Scanner(System.in);
		try {
			//establish connection to the database
			Connection connection=DriverManager.getConnection(url,username,password);
			//create instances of patient and doctor management classes
			Patients patient=new Patients(connection,sc);
			Doctor doctor=new Doctor(connection,sc);
			
			//main menu loop
			while(true) {
				System.out.println("Hospital Management System");
				System.out.println("1.Add patient");
				System.out.println("2.View patient");
				System.out.println("3.View doctors");
				System.out.println("4.Book appointment");
				System.out.println("5.Exit");
				System.out.println("Please enter your choice");
				int choice =sc.nextInt();
			    switch(choice) {
			    case 1:
			    	patient.addPatients();
				    System.out.println();
				    break;
			    case 2:
				    patient.viewPatients();
				    System.out.println();
				    break;
			    case 3:
				    doctor.viewDoctors();
				    System.out.println();
				    break;
			    case 4:
				    bookAppointment(patient,doctor,connection,sc);
				    System.out.println();
				    break;
			    case 5:
				    System.out.println("THANK YOU! FOR USING HOSPITAL MANAGEMENT SYSTEM");
				    break;
			    default:
				    System.out.println("Please enter valid input");
				    break;	
			}
		}
		}catch(SQLException e) {
			e.printStackTrace();   //print sql errors if connection or query fails
		}

	}
	//method to book an appointment
	public static void bookAppointment(Patients patient,Doctor doctor,Connection connection,Scanner sc) {
		System.out.println("Please enter Patient ID:");
		int patientID=sc.nextInt();
		System.out.println("Please enter Doctor ID:");
		int doctorID=sc.nextInt();
		System.out.println("Please enter Appointment Date(YYYY-MM-DD): ");
		String appointmentDate=sc.next();
		
		//check if both patient and doctor exist
		if(patient.getPatientByID(patientID)&&doctor.getDoctorByID(doctorID)) {
			//check if doctor is available on that date
				if(checkDoctorAvailability(doctorID,appointmentDate,connection)) {
					String appointmentQuery="INSERT INTO appointments (patient_id,doctor_id,appointment_date) values(?,?,?)";
					try {
						PreparedStatement preparedStatement=connection.prepareStatement(appointmentQuery);
						preparedStatement.setInt(1, patientID);
						preparedStatement.setInt(2, doctorID);
						preparedStatement.setString(3, appointmentDate);
						//insert appointment into database
						int rowsAffected=preparedStatement.executeUpdate();
						if(rowsAffected>0) {
							System.out.println("Appointment booked");
						}
						else {
							System.out.println("Appointment could not be booked");
						}
					}catch(SQLException e ) {
						e.printStackTrace();
					}
				}
				else {
					System.out.println("Doctor not available on this date!");
				}
			} 
		else {
			System.out.println("Either doctor or patient doesn't exist!!1");
		}
	}
	
	//method to check if doctor is available on given date
	public static boolean checkDoctorAvailability(int doctorID,String appointmentDate,Connection connection) {
		String query="select count(*) from appointments where doctor_id=? and appointment_date=?";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1,doctorID);
			preparedStatement.setString(1,appointmentDate);
			ResultSet resultset=preparedStatement.executeQuery();
			if(resultset.next()) {
				int count=resultset.getInt(1);  //if no appointments found,doctor is available
				if(count==0) {
					return true;
				}
				else {
					return false;
				}
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;  //if exception or doctor not available
		
	}
	
}

