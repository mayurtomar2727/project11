package com.model;

public class AppointmentModel {
	
	private int Appointment_Id;
	private int Patient_Id;
	private int Doctor_Id;
	private String Appointment_Date;
	
	
	//CONSTRUCTORE ALL FILED
	public AppointmentModel(int appointment_Id, int patient_Id, int doctor_Id, String appointment_Date) {
		super();
		Appointment_Id = appointment_Id;
		Patient_Id = patient_Id;
		Doctor_Id = doctor_Id;
		Appointment_Date = appointment_Date;
		
	}

	public AppointmentModel( int patient_Id, int doctor_Id, String appointment_Date) {
		Patient_Id = patient_Id;
		Doctor_Id = doctor_Id;
		Appointment_Date = appointment_Date;
	}

	public int getAppointment_Id() {
		return Appointment_Id;
	}

	public void setAppointment_Id(int appointment_Id) {
		Appointment_Id = appointment_Id;
	}

	public int getPatient_Id() {
		return Patient_Id;
	}

	public void setPatient_Id(int patient_Id) {
		Patient_Id = patient_Id;
	}

	public int getDoctor_Id() {
		return Doctor_Id;
	}

	public void setDoctor_Id(int doctor_Id) {
		Doctor_Id = doctor_Id;
	}

	public String getAppointment_Date() {
		return Appointment_Date;
	}

	public void setAppointment_Date(String appointment_Date) {
		Appointment_Date = appointment_Date;
	}

	@Override
	public String toString() {
		return "AppointmentModel [Appointment_Id=" + Appointment_Id + ", Patient_Id=" + Patient_Id + ", Doctor_Id="
				+ Doctor_Id + ", Appointment_Date=" + Appointment_Date + "]";
	}
}
