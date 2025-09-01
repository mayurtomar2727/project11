package com.serviece;

import java.sql.SQLException;
import java.util.List;

import com.dao.DoctorDao;
import com.model.DoctorModel;
import com.model.PatientModel;

public class DoctorServiece {
	
	DoctorDao dDao = new DoctorDao () ;
	
	//CASE 1 ADD Doctor DETAILS
	public void addDoctor(DoctorModel d) throws SQLException {
		dDao.addDoctor(d);
	}
	
	//CASE 2 SHOW Doctor DETAILS
	public List<DoctorModel> viewDoctor() throws SQLException{
		return dDao. viewDoctor();
	}
	
	//CASE  3 UPDATE Doctor DETAILS
	public void updateDoctor(DoctorModel d) throws SQLException {
		dDao.updateDoctor(d);
	}
	
	//CASE 4 DELETE Doctor DETAILS
	public void deleteDoctor(int id) throws SQLException {
		dDao.deleteDoctor(id);
	}
	
	
	
}
