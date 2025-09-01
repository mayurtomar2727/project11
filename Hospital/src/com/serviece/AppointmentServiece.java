package com.serviece;

import com.model.AppointmentModel;

import java.sql.SQLException;
import java.util.List;

import com.dao.AppointmentDao;

public class AppointmentServiece {
	
	AppointmentDao appDao = new AppointmentDao () ;
	
	
	//case 1 ADD APPOINTMENT
	public void addAppointment(AppointmentModel a) throws SQLException {
		appDao.addAppointment(a);
	}

	
	//case 2 VIEW APPOINTMENT
	public List<AppointmentModel> viewAppointment() throws SQLException {
		return appDao.viewAppointment();
	}

	//case 3 updateAppointment
	public void updateAppointment(AppointmentModel a) throws SQLException {
		appDao.updateAppointment(a);
		
	}

	//case 4 deleteAppointment
	public void deleteAppointment(int idAppointment) throws SQLException {
		appDao.deleteAppointment(idAppointment);
		
	}
	
}
