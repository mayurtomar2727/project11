package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.PatientModel;

public class PatientDao {
	
	private static String url = "jdbc:mysql://localhost:3306/HOSPITAL" ;
	private static String name = "root" ;
	private static String password = "root" ;
	
	private static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url,name,password);
	}
	
	
	//CASE 1 KA 1 ADD PATIENT DETAILS
	public void addPatient(PatientModel p) throws SQLException {
		
		Connection con = getConnection();
		
		String query = "insert into patients (name,age,gender,phone,address) values (?,?,?,?,?)";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		String name = p.getPatient_name();
		int age = p.getPatient_Age();
		String gender = p.getPatient_Gender();
		String phone = p.getPatient_Phone();
		String address = p.getPatient_Address();
		
		pr.setString(1, name);
		pr.setInt(2, age);
		pr.setString(3, gender);
		pr.setString(4, phone);
		pr.setString(5, address);
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("PATIENT DETAILS ADD SUCESFULLY");
		}
		else {
			System.out.println("NOT PATIENT DETAILS ADD ");
		}
	}
	
	//CASE 1 KA 2 SHOW PATIENT DETAILS
	public List<PatientModel> viewPatient() throws SQLException{
		
		List<PatientModel> l = new ArrayList<PatientModel> () ;
		
		Connection con = getConnection();
		
		String query = " select * from patients";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		ResultSet re = pr.executeQuery();
		
		while(re.next()) {
			
			int id = re.getInt(1);
			String name = re.getString(2);
			int age = re.getInt(3);
			String gender = re.getString(4);
			String phone = re.getString(5);
			String address = re.getString(6);
			
			l.add(new PatientModel (id,name,age,gender,phone,address));
		}
		return l ;
	}
	
	//CASE 1 KA 3 UPDATED PATIENT DETAILS
	public void updatePatient(PatientModel p) throws SQLException {
		
		Connection con = getConnection();
		
		String query = " update patients set name = ?, age = ? ,gender= ? , phone = ? , address= ?  where id = ? ";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		String name = p.getPatient_name();
		int age = p.getPatient_Age();
		String gender = p.getPatient_Gender();
		String phone = p.getPatient_Phone();
		String address = p.getPatient_Address();
		int id = p.getPatient_Id();
		
		pr.setString(1, name);
		pr.setInt(2, age);
		pr.setString(3, gender);
		pr.setString(4, phone);
		pr.setString(5, address);
		pr.setInt(6, id);
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("PATIENT DETAILS UPDATED SUCESFULLY");
		}
		else {
			System.out.println("NOT PATIENT DETAILS UPDATED ");
		} 
	}

	//CASE 1 KA 4 DELETE PATIENT DETAILS
	public void deletePatient(int id) throws SQLException {
		
		Connection con = getConnection();
		
		String query = "  delete from patients where id = ? ";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		pr.setInt(1, id);
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("PATIENT DETAILS DELETED SUCESFULLY");
		}
		else {
			System.out.println("NO PATIENT DELETED SUCESFULLY");
		} 	
	}

	//CASE 1 KA 5 ORDER BY AGE ASSCENDING ORDER
	public List<PatientModel> AsscendingOrderByAge() throws SQLException {
		
		List<PatientModel> l = new ArrayList<PatientModel> () ;
		
		Connection con = getConnection();
		
		String query = " select * from patients order by age asc ";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		ResultSet re = pr.executeQuery();
		
		while(re.next()) {
			
			int id = re.getInt(1);
			String name = re.getString(2);
			int age = re.getInt(3);
			String gender = re.getString(4);
			String phone = re.getString(5);
			String address = re.getString(6);
			
			l.add(new PatientModel (id,name,age,gender,phone,address));
		}
		return l ;	
	}

	
	
	
	
}
