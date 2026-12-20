

import java.time.LocalDate;

public class running3kmDTO {
	private int running3kmKey;
	private LocalDate running3kmDate;
	private int seconds;
	public running3kmDTO(int running3kmKey, LocalDate running3kmDate, int seconds) {
		super();
		this.running3kmKey = running3kmKey;
		this.running3kmDate = running3kmDate;
		this.seconds = seconds;
	}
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
