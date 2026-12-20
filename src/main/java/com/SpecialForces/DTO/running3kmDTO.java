package com.SpecialForces.DTO;

import java.time.LocalDate;

public class running3kmDTO {
	private int running3kmKey;
	private LocalDate running3kmDate;
	private int seconds;
	private boolean practice;

	public running3kmDTO() {}
	public running3kmDTO(int running3kmKey, LocalDate running3kmDate, int seconds) {
		super();
		this.running3kmKey = running3kmKey;
		this.running3kmDate = running3kmDate;
		this.seconds = seconds;
	}
	public boolean isPractice() { return practice; }
	public void setPractice(boolean practice) { this.practice = practice; }
	public int getRunning3kmKey() {
		return running3kmKey;
	}
	public void setRunning3kmKey(int running3kmKey) {
		this.running3kmKey = running3kmKey;
	}
	public LocalDate getRunning3kmDate() {
		return running3kmDate;
	}
	public void setRunning3kmDate(LocalDate running3kmDate) {
		this.running3kmDate = running3kmDate;
	}
	public int getSeconds() {
		return seconds;
	}
	public void setSeconds(int seconds) {
		this.seconds = seconds;
	}
}
