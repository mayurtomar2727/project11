package com.controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.model.PatientModel;
import com.serviece.PatientServiece;
import com.controller.DoctorController;
import com.controller.AppointmentController;

public class PatientController {
	public static void main(String[] args) throws SQLException {
		
		Scanner sc = new Scanner (System.in);
		PatientServiece Pser = new PatientServiece ();
		
		while(true) {
			System.out.println("-----------------1=PATIENT---------------");
			System.out.println("------------------2=DOCTOR-----------------");
			System.out.println("------------------3=APPOINTMENT-------------");
			System.out.println("------------------4=EXIT----------------------");
			System.out.println("ENTER CASE 1,2,3");
			int choice1 = Integer.parseInt(sc.nextLine());
			
			switch(choice1) {
				case 1:
				
					boolean patientMenu = true;
					
					while(patientMenu) {
					System.out.println("1=ADD PATIENTS DETALIS ");
					System.out.println("2=ALL PATIENTS DETALIS");
					System.out.println("3=UPDATE PATIENTS DETALIS BY ID");
					System.out.println("4=DELETED PATIENTS DETALIS BY ID");
					System.out.println("5=ASSCENDING ORDER BR AGE");
					System.out.println("6=EXIST FROM PATIRNTS");
					
					System.out.println("ENTER CASE ");
					
					int choice2 = Integer.parseInt(sc.nextLine());
					
					switch(choice2) {
						case 1:
							
							System.out.println("ENTER PATIENTS NAME");
							String name = sc.nextLine();
							
							System.out.println("ENTER PATIENTS AGE");
							int age = Integer.parseInt(sc.nextLine());
							
							System.out.println("ENTER PATIENTS GENDER");
							String gender = sc.nextLine();
							
							System.out.println("ENTER PATIENTS PHONE");
							String phone = sc.nextLine();
							
							System.out.println("ENTER PATIENTS ADDRESS");
							String address = sc.nextLine();
							
							PatientModel p = new PatientModel (name,age,gender,phone,address);
							
							Pser.addPatient(p);
							
						break;
					
						case 2:
							List<PatientModel> l12 = Pser.viewPatient();
							
							for(PatientModel x12 : l12) {
								System.out.println(x12);
							}
						break ;
						
						case 3:
							
							System.out.println("ENTER  PATIENTS ID FOR UPDATE DETALIS");
							int id13 = Integer.parseInt(sc.nextLine());
							
							System.out.println("ENTER NEW PATIENTS NAME");
							String name13 = sc.nextLine();
							
							System.out.println("ENTER NEW PATIENTS AGE");
							int age13 = Integer.parseInt(sc.nextLine());
							
							System.out.println("ENTER NEW PATIENTS GENDER");
							String gender13 = sc.nextLine();
							
							System.out.println("ENTER NEW PATIENTS PHONE");
							String phone13 = sc.nextLine();
							
							System.out.println("ENTER NEW PATIENTS ADDRESS");
							String address13 = sc.nextLine();
							
							PatientModel p13 = new PatientModel (id13,name13,age13,gender13,phone13,address13);
							
							Pser.updatePatient(p13);
						
						break;
						
						case 4:
							
							System.out.println("ENETER PATIENT ID FOR DEKETD");
							int id14 = Integer.parseInt(sc.nextLine());
							
							Pser.deletePatient(id14);
							
						break;	
						
						case 5:
							List<PatientModel> l15 = Pser.AsscendingOrderByAge();
							
							for(PatientModel x15 : l15) {
								System.out.println(x15);
							}
						
						break;
						
						case 6:
							
							patientMenu = false;
							
						break;
					}//	while inside case 1 patient
				}//while inside case 1 patient
				break;
				
				case 2:
					DoctorController docController = new  DoctorController();
					docController.getConected();
				break;
				
				case 3:
					AppointmentController appController = new AppointmentController() ;
					appController.getConected1();
				break;	
				
				case 4:
					System.exit(0);
				break;	
			}//switch end
		}
		//while end
		
	}
}
