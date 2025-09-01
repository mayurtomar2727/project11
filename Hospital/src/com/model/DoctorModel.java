package com.model;

public class DoctorModel {
	private int Doctor_Id;
	private String Doctor_Name;
	private String Doctor_Spe;
	private String Doctor_Phone;
	private String Doctor_Email;
	
	//CONSTROCTOR ALL FILED
	public DoctorModel(int doctor_Id, String doctor_Name, String doctor_Spe, String doctor_Phone, String doctor_Email) {
		super();
		Doctor_Id = doctor_Id;
		Doctor_Name = doctor_Name;
		Doctor_Spe = doctor_Spe;
		Doctor_Phone = doctor_Phone;
		Doctor_Email = doctor_Email;
	}

	public DoctorModel( String doctor_Name, String doctor_Spe, String doctor_Phone, String doctor_Email) {
		Doctor_Name = doctor_Name;
		Doctor_Spe = doctor_Spe;
		Doctor_Phone = doctor_Phone;
		Doctor_Email = doctor_Email;
	}

	public int getDoctor_Id() {
		return Doctor_Id;
	}

	public void setDoctor_Id(int doctor_Id) {
		Doctor_Id = doctor_Id;
	}

	public String getDoctor_Name() {
		return Doctor_Name;
	}

	public void setDoctor_Name(String doctor_Name) {
		Doctor_Name = doctor_Name;
	}

	public String getDoctor_Spe() {
		return Doctor_Spe;
	}

	public void setDoctor_Spe(String doctor_Spe) {
		Doctor_Spe = doctor_Spe;
	}

	public String getDoctor_Phone() {
		return Doctor_Phone;
	}

	public void setDoctor_Phone(String doctor_Phone) {
		Doctor_Phone = doctor_Phone;
	}

	public String getDoctor_Email() {
		return Doctor_Email;
	}

	public void setDoctor_Email(String doctor_Email) {
		Doctor_Email = doctor_Email;
	}

	@Override
	public String toString() {
		return "DoctorModel [Doctor_Id=" + Doctor_Id + ", Doctor_Name=" + Doctor_Name + ", Doctor_Spe=" + Doctor_Spe
				+ ", Doctor_Phone=" + Doctor_Phone + ", Doctor_Email=" + Doctor_Email + "]";
	}
	
	//TO STRING METHOS
	
}
