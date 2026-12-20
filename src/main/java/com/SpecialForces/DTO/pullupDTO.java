package com.SpecialForces.DTO;

import java.time.LocalDate;

public class pullupDTO {
	private int pullupKey;
	private LocalDate pullupDate;
	private int reps;
	private int sets;
	private boolean practice;
	public pullupDTO() {}
	public pullupDTO(int pullupKey, LocalDate pullupDate, int reps, int sets, boolean practice) {
		super();
		this.pullupKey = pullupKey;
		this.pullupDate = pullupDate;
		this.reps = reps;
		this.sets = sets;
		this.practice = practice;
	}
	public int getPullupKey() {
		return pullupKey;
	}
	public void setPullupKey(int pullupKey) {
		this.pullupKey = pullupKey;
	}
	public LocalDate getPullupDate() {
		return pullupDate;
	}
	public void setPullupDate(LocalDate pullupDate) {
		this.pullupDate = pullupDate;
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
