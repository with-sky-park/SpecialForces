package com.SpecialForces.DTO;

import java.time.LocalDate;

public class situpDTO {
	private int situpKey;
	private LocalDate situpDate;
	private int reps;
	private int sets;
	private boolean practice;
	public situpDTO() {}
	public situpDTO(int situpKey, LocalDate situpDate, int reps, int sets, boolean practice) {
		super();
		this.situpKey = situpKey;
		this.situpDate = situpDate;
		this.reps = reps;
		this.sets = sets;
		this.practice = practice;
	}
	public int getSitupKey() {
		return situpKey;
	}
	public void setSitupKey(int situpKey) {
		this.situpKey = situpKey;
	}
	public LocalDate getSitupDate() {
		return situpDate;
	}
	public void setSitupDate(LocalDate situpDate) {
		this.situpDate = situpDate;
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
