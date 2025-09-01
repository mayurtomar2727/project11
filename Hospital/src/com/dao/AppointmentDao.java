package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.AppointmentModel;

public class AppointmentDao {
	
	private static String url = "jdbc:mysql://localhost:3306/HOSPITAL" ;
	private static String name = "root" ;
	private static String password = "root" ;
	
	private static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url,name,password);
	}

	public void addAppointment(AppointmentModel a) throws SQLException {
		
		
		Connection con = getConnection();
		
		String query = "insert into  appointments (id,doctor_id,appointment_date) values (?,?,?)";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		int idPatient = a.getPatient_Id();
		int idDoctor = a.getDoctor_Id();
		String idAppointment = a.getAppointment_Date();
		
		pr.setInt(1, idPatient);
		pr.setInt(2, idDoctor);
		pr.setString(3, idAppointment);
		
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("APPOINTMENT DETAILS ADD SUCESFULLY");
		}
		else {
			System.out.println("NOT APPOINTMENT DETAILS ADD ");
		}
	}
	
	//case 2 VIEW APPOINTMENT
	public List<AppointmentModel> viewAppointment() throws SQLException {
		
			
			
			List<AppointmentModel> l = new ArrayList<AppointmentModel> () ;
			
			Connection con = getConnection();
			
			String query = " select * from appointments";
			
			PreparedStatement pr = con.prepareStatement(query);
			
			ResultSet re = pr.executeQuery();
			
			while(re.next()) {
				
				int idAppointment = re.getInt(1);
				int idPatient = re.getInt(2);
				int idDoctor = re.getInt(3);
				String dateAppointment = re.getString(4);
							
				l.add(new AppointmentModel (idAppointment,idPatient,idDoctor,dateAppointment));
			}
		return l;
		
	}

	//case 3 updateAppointment
	public void updateAppointment(AppointmentModel a) throws SQLException {
		
		Connection con = getConnection();
		
		String query = " update appointments set id = ?, Doctor_Id  = ?  , Appointment_Date= ? where Appointment_Id  = ? ";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		int idPatient = a.getPatient_Id();
		int idDoctor = a.getDoctor_Id();
		String dateAppointment= a.getAppointment_Date();
		int idAppointment = a.getAppointment_Id();
		
		
		pr.setInt(1, idPatient);
		pr.setInt(2, idDoctor);
		pr.setString(3, dateAppointment);
		pr.setInt(4, idAppointment);
		
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("APPOINTMENT DETAILS UPDATED SUCESFULLY");
		}
		else {
			System.out.println("NOT APPOINTMENT DETAILS UPDATED ");
		}	
	}

	//case 4 deleteAppointment
	public void deleteAppointment(int idAppointment) throws SQLException {
		
		
		Connection con = getConnection();
		
		String query = "delete from appointments where Appointment_Id = ? ";
		
		PreparedStatement pr = con.prepareStatement(query);
		
		
		pr.setInt(1, idAppointment);
		
		
		int rowAffected = pr.executeUpdate();
		
		if(rowAffected>0) {
			System.out.println("APPOINTMENT DETAILS DELETE SUCESFULLY");
		}
		else {
			System.out.println("NOT APPOINTMENT DETAILS DELETE ");
		}
	}
	
}
