//package com.learnJDBC;
package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patients {
	
	private Connection connection;  //JDBC CONNECTION
	private Scanner scanner;  //SCANNER FOR TAKING USER INPUT
	
	//constructor to initialize connection and scanner
	public Patients(Connection connection,Scanner scanner) {
		
		this.connection = connection;
		this.scanner = scanner;
	}
	


//method to add a new patient record to database
    public void addPatients()
    {
    	System.out.println("Enter Patient's Nmae");
    	String name = scanner.next();
    	System.out.println("Enter Patient's Age");
    	int age = scanner.nextInt();
    	System.out.println("Enter Patient's Gender");
    	String gender = scanner.next();
    	
   
        //SQL query to insert patient details
        try {  
        	String Query="Insert into patients(name,age,gender) values(?,?,?)";
     	    PreparedStatement preparedStatement = connection.prepareStatement(Query);  //setting parameter values
	        preparedStatement.setString(1,name);
	        preparedStatement.setInt(2,age);
	        preparedStatement.setString(3,gender);
	        
	        //executing the update
	        int affectedRows= preparedStatement.executeUpdate();
	        if(affectedRows>0) {        //checking if insertion was successful
	        	System.out.println("Patient Added Successfully");
	        }
	        else {
	        	System.out.println("Failed to add Patient!!");
	        }
	        }catch(SQLException e)
        {
	        	e.printStackTrace();   //print sql exception details
}
}
      //method to display all patient records from the database  
      public void viewPatients()
      {
    	  String query="select * from patients";   //sql query to fetch all patient details
    	  
    	  try {
    		  
    		  PreparedStatement preparedStatement = connection.prepareStatement(query);  
    		  ResultSet resultset = preparedStatement.executeQuery();          //execute query
    		  
    		    //displaying header
    		  	System.out.println("Patients");
    		  	System.out.println("+-------------+---------------------+------+----------+");
    		  	System.out.println("|Patient ID   |Name                 |Age   |Gender    |");
    		  	System.out.println("+-------------+---------------------+------+----------+");
    		  	
    		  	//loop through the result set and print each patients details
    		  	while(resultset.next())
    		  	{
    		  		int id = resultset.getInt("id");
    		  		String name = resultset.getString("name");
    		  		int age=resultset.getInt("age");
    		  		String gender=resultset.getString("gender");
    		  		
    		  		//print formatted row
    		  		System.out.printf("|%-13s|%-21s|%-6s|%-10s|\n",id,name,age,gender);
    		  		System.out .println("+-------------+---------------------+------+----------+");
    		  		
    		  	}
    	  }catch(SQLException e) {
    		  e.printStackTrace();     //print sql exception details
    	  }
      }
      //method to check if a patient exists by their id
      public boolean getPatientByID(int id)
      {
    	  String query = "select * from patients where ID = ?";   //sql query to fetch patient by id
    	  
      try{
    	  
    	  PreparedStatement preparedstatement = connection.prepareStatement(query);
    	  preparedstatement.setInt(1, id);    //set the id parameter 
    	  ResultSet resultSet = preparedstatement.executeQuery();    //execute the query
    	  
    	  //return true if a record is found,else false
    	  if(resultSet.next()) {
    		  return true;
    	  }
    	  else {
    		  return false;
    	  }
      }catch(SQLException e) {
    	  e.printStackTrace();   //print sql exception details
    	  }
      return false;
}
}
        
        

