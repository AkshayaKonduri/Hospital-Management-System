//package com.learnJDBC;
package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor {
	private Connection connection;  //jdbc connection object
	private Scanner scanner;
	
	//constructor to initialize the connection
	public Doctor(Connection connection,Scanner scanner) {
		
		this.connection = connection;
		this.scanner = scanner;
}
	//method to view all doctors from the doctors table
	public void viewDoctors()
    {
  	  String query="select * from Doctors";   //sql query to fetch all doctors
  	  
  	  try {
  		  
  		  PreparedStatement preparedStatement = connection.prepareStatement(query);  //prepare sql statement 
  		  ResultSet resultset = preparedStatement.executeQuery();    //execute query and get results
  		  //display header
  		  	System.out.println("Doctors");
  		  	System.out.println("+------------------+-------------------+---------------------------------+");
  		  	System.out.println("|Doctor ID         |Name               | Specialization                  |");
  		  	System.out.println("+------------------+-------------------+---------------------------------+");
  		  	
  		  	//loop through result set and print each doctors details
  		  	while(resultset.next())
  		  	{
  		  		int id = resultset.getInt("id");   //get doctor id
  		  		String name = resultset.getString("name");   
  		  		String Specialization=resultset.getString("Specialization");
  		  		
  		  		//print formatted row
  		  		System.out.printf("|%-13s|%-21s|%-31s|\n",id,name,Specialization);
  		  		System.out .println("+------------------+-------------------+---------------------------------+");
  		  		
  		  	}
  	  }catch(SQLException e) {
  		  e.printStackTrace();   //handle sql exceptions
  	  }
    }
	//method to check if a doctor exists based on id
	public boolean getDoctorByID(int id)
    {
  	  String query = "select * from doctors where ID = ?";   //sql query to fetch doctor by id
  	  
    try{
  	  
  	  PreparedStatement preparedstatement = connection.prepareStatement(query);    //prepare statement
  	  preparedstatement.setInt(1, id);   //set doctor id in query 
  	  ResultSet resultSet = preparedstatement.executeQuery();   //execute query
  	  //return true if doctor with given id exists,else false
  	  if(resultSet.next()) {
  		  return true;
  	  }
  	  else {
  		  return false;
  	  }
    }catch(SQLException e) {e.printStackTrace();}
    return false;
    }
}
