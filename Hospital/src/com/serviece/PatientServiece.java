package com.serviece;

import com.model.PatientModel;

import java.sql.SQLException;
import java.util.List;

import com.dao.PatientDao;

public class PatientServiece {
	
	PatientDao pDao = new PatientDao () ;
	
	//CASE 1 KA 1 ADD PATIENT DETAILS
	public void addPatient(PatientModel p) throws SQLException {
		pDao.addPatient(p);
	}
	
	//CASE 1 KA 2 SHOW PATIENT DETAILS
	public List<PatientModel> viewPatient() throws SQLException{
		return pDao.viewPatient();
	}
	
	//CASE 1 KA 3 UPDATE PATIENT DETAILS
	public void updatePatient(PatientModel p) throws SQLException {
		pDao.updatePatient(p);
	}
	
	//CASE 1 KA 4 DELETE PATIENT DETAILS
	public void deletePatient(int id) throws SQLException {
		pDao.deletePatient(id);
	}
	
	//CASE 1 KA 5 ORDER BY AGE ASSCENDING ORDER
	public List<PatientModel> AsscendingOrderByAge() throws SQLException {
		return pDao.AsscendingOrderByAge();
	}
	
	
	
}
