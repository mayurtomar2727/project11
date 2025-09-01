package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.DoctorModel;
import com.model.PatientModel;

public class DoctorDao {

	private static String url = "jdbc:mysql://localhost:3306/HOSPITAL" ;
	private static String name = "root" ;
	private static String password = "root" ;
	
	private static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url,name,password);
	}

	//CASE 1 ADD Doctor DETAILS
	public void addDoctor(DoctorModel d) throws SQLException {

		Connection con = getConnection();
		
		String query = "insert into doctors (name,spec,phone,email) values (?,?,?,?)";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		String name = d.getDoctor_Name();
		String spec = d.getDoctor_Spe();
		String phone = d.getDoctor_Phone();
		String email = d.getDoctor_Email();
		
		
		pr.setString(1, name);
		pr.setString(2, spec);
		pr.setString(3, phone);
		pr.setString(4, email);
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("DOCTOR DETAILS ADD SUCESFULLY");
		}
		else {
			System.out.println("NOT DOCTOR DETAILS ADD ");
		}	
	}

	//CASE  2 SHOW  Doctor DETAILS
	public List<DoctorModel> viewDoctor() throws SQLException {
		
		List<DoctorModel> l = new ArrayList<DoctorModel> () ;
		
		Connection con = getConnection();
		
		String query = " select * from doctors";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		ResultSet re = pr.executeQuery();
		
		while(re.next()) {
			
			int id = re.getInt(1);
			String name = re.getString(2);
			String spec = re.getString(3);
			String phone = re.getString(4);
			String email = re.getString(5);
			
			l.add(new DoctorModel (id,name,spec,phone,email));
		}
		return l ;
		
	}
	
	//CASE  3 UPDATE Doctor DETAILS
	public void updateDoctor(DoctorModel d) throws SQLException {
		
		Connection con = getConnection();
		
		String query = " update doctors set name = ?, spec = ? , phone = ? , email= ?  where doctor_id = ? ";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		String name = d.getDoctor_Name();
		String spec = d.getDoctor_Spe();
		String phone = d.getDoctor_Phone();
		String email = d.getDoctor_Email();
		int id = d.getDoctor_Id();
		
		pr.setString(1, name);
		pr.setString(2, spec);
		pr.setString(3, phone);
		pr.setString(4, email);
		pr.setInt(5, id);
		
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("Doctor DETAILS UPDATED SUCESFULLY");
		}
		else {
			System.out.println("NOT Doctor DETAILS UPDATED ");
		}
	}

	//CASE 4 DELETE Doctor DETAILS
	public void deleteDoctor(int id) throws SQLException {
		
		Connection con = getConnection();
		
		String query = "  delete from doctors where doctor_id = ? ";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		pr.setInt(1, id);
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("Doctor DETAILS DELETED SUCESFULLY");
		}
		else {
			System.out.println("NO Doctor DELETED SUCESFULLY");
		}
		
	}
	
	
}
