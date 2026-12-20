package com.SpecialForces.DTO;

import java.time.LocalDate;

public class running240mDTO {
	private int running240mKey;
	private LocalDate running240mDate;
	private int seconds;
	private boolean practice;

	public running240mDTO() {}
	public running240mDTO(int running240mKey, LocalDate running240mDate, int seconds) {
		super();
		this.running240mKey = running240mKey;
		this.running240mDate = running240mDate;
		this.seconds = seconds;
	}
	public boolean isPractice() { return practice; }
	public void setPractice(boolean practice) { this.practice = practice; }
	public int getRunning240mKey() {
		return running240mKey;
	}
	public void setRunning240mKey(int running240mKey) {
		this.running240mKey = running240mKey;
	}
	public LocalDate getRunning240mDate() {
		return running240mDate;
	}
	public void setRunning240mDate(LocalDate running240mDate) {
		this.running240mDate = running240mDate;
	}
	public int getSeconds() {
		return seconds;
	}
	public void setSeconds(int seconds) {
		this.seconds = seconds;
	}
	
}
