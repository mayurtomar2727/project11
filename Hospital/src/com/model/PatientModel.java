package com.model;

public class PatientModel {
	
	private int  patient_Id ;
	private String  patient_name ; 
	private int  patient_Age ;
	private String  patient_Gender ;
	private String  patient_Phone ;
	private String  patient_Address ;
	
	
	
	//CONSTRUCTORE ALL FILED
	public PatientModel(int patient_Id, String patient_name, int patient_Age, String patient_Gender, String patient_Phone,
			String patient_Address) {
		super();
		this.patient_Id = patient_Id;
		this.patient_name = patient_name;
		this.patient_Age = patient_Age;
		this.patient_Gender = patient_Gender;
		this.patient_Phone = patient_Phone;
		this.patient_Address = patient_Address;
	}
	
	//WITHOUT ID FILED
	public PatientModel ( String patient_name, int patient_Age, String patient_Gender, String patient_Phone,String patient_Address){
		this.patient_name = patient_name;
		this.patient_Age = patient_Age;
		this.patient_Gender = patient_Gender;
		this.patient_Phone = patient_Phone;
		this.patient_Address = patient_Address;
	}

	public int getPatient_Id() {
		return patient_Id;
	}

	public void setPatient_Id(int patient_Id) {
		this.patient_Id = patient_Id;
	}

	public String getPatient_name() {
		return patient_name;
	}

	public void setPatient_name(String patient_name) {
		this.patient_name = patient_name;
	}

	public int getPatient_Age() {
		return patient_Age;
	}

	public void setPatient_Age(int patient_Age) {
		this.patient_Age = patient_Age;
	}

	public String getPatient_Gender() {
		return patient_Gender;
	}

	public void setPatient_Gender(String patient_Gender) {
		this.patient_Gender = patient_Gender;
	}

	public String getPatient_Phone() {
		return patient_Phone;
	}

	public void setPatient_Phone(String patient_Phone) {
		this.patient_Phone = patient_Phone;
	}

	public String getPatient_Address() {
		return patient_Address;
	}

	public void setPatient_Address(String patient_Address) {
		this.patient_Address = patient_Address;
	}

	
	//TO STRING METHOD
	@Override
	public String toString() {
		return "PatientModel [patient_Id=" + patient_Id + ", patient_name=" + patient_name + ", patient_Age="
				+ patient_Age + ", patient_Gender=" + patient_Gender + ", patient_Phone=" + patient_Phone
				+ ", patient_Address=" + patient_Address + "]";
	}
	
}
