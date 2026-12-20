package com.SpecialForces.DTO;

// 종목 하나의 배점 결과
public class ScoreDTO {
	public static final String OK = "OK";          // 점수 있음
	public static final String NONE = "NONE";      // 기록 없음
	public static final String NA = "NA";          // 해당 없음 (예: 여군 턱걸이)

	private String exercise;   // pushup, situp ...
	private String name;       // 팔굽혀펴기 ...
	private double score;      // 3.5 ~ 8.0
	private String basis;      // 점수 기준이 된 기록 (예: "65회", "13:05")
	private String status;

	public ScoreDTO() {}

	public ScoreDTO(String exercise, String name, double score, String basis, String status) {
		this.exercise = exercise;
		this.name = name;
		this.score = score;
		this.basis = basis;
		this.status = status;
	}

	public boolean isRecorded() { return OK.equals(status); }
	public boolean isNotApplicable() { return NA.equals(status); }
	public boolean isFail() { return isRecorded() && score <= 3.5; }   // 등외
	public boolean isBest() { return isRecorded() && score >= 8.0; }   // 만점

	public String getExercise() { return exercise; }
	public void setExercise(String exercise) { this.exercise = exercise; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public double getScore() { return score; }
	public void setScore(double score) { this.score = score; }
	public String getBasis() { return basis; }
	public void setBasis(String basis) { this.basis = basis; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
}