package com.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.serviece.AppointmentServiece;
import com.model.AppointmentModel;


public class AppointmentController {

	public void getConected1() throws SQLException {
		
		Scanner sc = new Scanner (System.in);
		AppointmentServiece appSer = new AppointmentServiece () ;
		
		boolean DoctorMenu = true;
		
		while(DoctorMenu) {
			System.out.println("1=ADD APPOINTMENT");
	        System.out.println("2=VIEW ALL APPOINTMENTS");
	        System.out.println("3=UPDATE APPOINTMENT");
	        System.out.println("4=DELETE APPOINTMENT");
	        System.out.println("5=EXIT FROM APPOINTMENTS");
	        
	        int choice =Integer.parseInt(sc.nextLine());
	        
	        switch(choice) {
	        	case 1:
	        		System.out.println("ENTER PATIENT ID");
	        		int idPatient = Integer.parseInt(sc.nextLine());
	        		
	        		System.out.println("ENTER DOCTOR ID");
	        		int idDoctor = Integer.parseInt(sc.nextLine());
	        		
	        		System.out.println("ENTER APPOINTMENT DATE ID");
	        		String appointment_date = sc.nextLine();
	        		
	        		AppointmentModel a = new AppointmentModel(idPatient,idDoctor,appointment_date);
	        		
	        		appSer.addAppointment(a);
	        	break;
	        	
	        	case 2:
	        		List<AppointmentModel> l2 = appSer.viewAppointment();
	        		
	        		for(AppointmentModel x2 : l2) {
	        			System.out.println(x2);
	        		}
	        	break;
	        	
	        	case 3:
	        		System.out.println("UPDATE APPOINTMENT DETAILS THROUGH APPOINTMENT ID ");
	        		int idAppointment3 = Integer.parseInt(sc.nextLine());
	        		
	        		System.out.println("ENTER NEW PATIENT ID");
	        		int idPatient3 = Integer.parseInt(sc.nextLine());
	        		
	        		System.out.println("ENTER  NEW DOCTOR ID");
	        		int idDoctor3 = Integer.parseInt(sc.nextLine());
	        		
	        		System.out.println("ENTER  NEW  APPOINTMENT DATE ID");
	        		String appointment_date3 = sc.nextLine();
	        		
	        		AppointmentModel a3 = new AppointmentModel(idAppointment3,idPatient3,idDoctor3,appointment_date3);
	        	
	        		appSer.updateAppointment(a3);
	        	break;	
	        	
	        	case 4:
	        		
	        		System.out.println("DELETE APPOINTMENT THROUGH APPOINTMENT ID");
	        		int idAppointment  = Integer.parseInt(sc.nextLine());
	        		
	        		appSer.deleteAppointment(idAppointment);
	        	break;	
	        	
	        	case 5:
	        		DoctorMenu = false;
	        	break;	
	        
	        }//switch end  
		}//while end
		
	}

}
