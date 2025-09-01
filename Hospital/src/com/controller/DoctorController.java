package com.controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.model.DoctorModel;
import com.model.PatientModel;
import com.serviece.DoctorServiece;
public class DoctorController {
	
	public void getConected() throws SQLException {
		
		Scanner sc = new Scanner (System.in);
		DoctorServiece dSer= new DoctorServiece();
		
		boolean DoctorMenu = true;
		
		while(DoctorMenu) {
			System.out.println("1=ADD DOCTOR DETALIS ");
			System.out.println("2=ALL DOCTOR DETALIS");
			System.out.println("3=UPDATE DOCTOR DETALIS BY ID");
			System.out.println("4=DELETED DOCTOR DETALIS BY ID");
			System.out.println("5=EXIT");
			
			int choice1 = Integer.parseInt(sc.nextLine());
			
			switch(choice1) {
				case 1:
					
					System.out.println("ENTER DOCTOR NAME");
					String name = sc.nextLine();
					
					System.out.println("ENTER PATIENTS SPEC");
					String spec = sc.nextLine();
					
					System.out.println("ENTER DOCTOR PHONE");
					String phone = sc.nextLine();
					
					System.out.println("ENTER DOCTOR EMAIL");
					String email = sc.nextLine();
					
					DoctorModel d = new DoctorModel (name,spec,phone,email);
					
					dSer.addDoctor(d);
				break;
				
				case 2:
					List<DoctorModel> l2 = dSer.viewDoctor();
					
					for(DoctorModel x2 : l2) {
						System.out.println(x2);
					}
				break;	
				case 3:
					
					System.out.println("ENTER DOCTOR ID FOR DOCTOR DETALIS UPDATE");
					int id3 = Integer.parseInt(sc.nextLine());
					
					System.out.println("ENTER DOCTOR NAME");
					String name3 = sc.nextLine();
					
					System.out.println("ENTER PATIENTS SPEC");
					String spec3 = sc.nextLine();
					
					System.out.println("ENTER DOCTOR PHONE");
					String phone3 = sc.nextLine();
					
					System.out.println("ENTER DOCTOR EMAIL");
					String email3 = sc.nextLine();
					
					DoctorModel d3 = new DoctorModel (id3,name3,spec3,phone3,email3);
					
					dSer.updateDoctor(d3);
				break;	
				
				case 4:
					
					System.out.println("ENETER DOCTOR ID FOR DEKETD");
					int id4 = Integer.parseInt(sc.nextLine());
					
					dSer.deleteDoctor(id4);
				break;	
				
				case 5:
					DoctorMenu = false;
				break;
			}//switch end
		}//while end
	}
}
