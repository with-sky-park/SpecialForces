package com.SpecialForces.Service;

import java.sql.SQLException;

import com.SpecialForces.DAO.Running3kmDAO;

public class PaceSetterService {
	private double temperature;	// 현재 기온
	private String message;
	public PaceSetterService() {}
	public PaceSetterService(double temperature, String message) {
		super();
		this.temperature = temperature;
		this.message = message;
	}
	public double getTemperature() {
		return temperature;
	}
	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	public PaceSetterService getPaceSetter(double temperature) throws SQLException {
		this.temperature = temperature;
		
		Running3kmDAO pace = new Running3kmDAO();
		int myPace = pace.averPace();
		
		if (myPace == 0) {
			setMessage("[페이스 기록 없음] 처음이지만 열심히 뛰어봅시다");
			return this;
		}
		
		if (temperature <= -16.0) {
			setMessage("금일 러닝 비추천");
			return this;
		} else if (temperature <= -11.0) {
			myPace = myPace + (myPace*12)/100;
		} else if (temperature <= -6.0) {
			myPace = myPace + (myPace*8)/100;
		} else if (temperature <= -1.0) {
			myPace = myPace + (myPace*5)/100;
		} else if (temperature <= 15.0) {
			//기존 페이스대로
		} else if (temperature <= 20.0) {
			myPace = myPace + (myPace*2)/100;
		} else if (temperature <= 25.0) {
			myPace = myPace + (myPace*5)/100;
		} else if (temperature <= 30.0) {
			myPace = myPace + (myPace*8)/100;
		} else if (temperature <= 35.0) {
			myPace = myPace + (myPace*12)/100;
		} else {
			setMessage("아주 천천히 완주");
			return this;
		}
		setMessage(myPace/60 +":"+String.format("%02d",myPace%60));
		return this;
	}
}
