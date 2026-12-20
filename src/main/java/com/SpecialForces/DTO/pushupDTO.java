package com.SpecialForces.DTO;

import java.time.LocalDate;

public class pushupDTO {
	private int pushupKey;
	private LocalDate pushupDate;
	private int reps;
	private int sets;
	private boolean practice;
	public pushupDTO() {}
	public pushupDTO(int key, LocalDate date, int reps, int sets, boolean practice) {
		super();
		this.pushupKey = key;
		this.pushupDate = date;
		this.reps = reps;
		this.sets = sets;
		this.practice = practice;
	}
	public int getPushupKey() {
		return pushupKey;
	}
	public void setPushupKey(int key) {
		this.pushupKey = key;
	}
	public LocalDate getPushupDate() {
		return pushupDate;
	}
	public void setPushupDate(LocalDate date) {
		this.pushupDate = date;
	}
	public int getReps() {
		return reps;
	}
	public void setReps(int reps) {
		this.reps = reps;
	}
	public int getSets() {
		return sets;
	}
	public void setSets(int sets) {
		this.sets = sets;
	}
	public boolean isPractice() {
		return practice;
	}
	public void setPractice(boolean practice) {
		this.practice = practice;
	}
	
}
