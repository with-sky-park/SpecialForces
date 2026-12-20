package com.SpecialForces.DTO;

import java.util.List;

// 메인 화면용: 다섯 종목 점수 모음
public class ScoreSummaryDTO {
	private List<ScoreDTO> scores;
	private double total;        // 기록이 있는 종목 점수 합계
	private int recordedCount;   // 기록이 있는 종목 수
	private int targetCount;     // 평가 대상 종목 수 (해당 없음 제외)
	private int failCount;       // 등외 종목 수

	public ScoreSummaryDTO(List<ScoreDTO> scores) {
		this.scores = scores;
		for (ScoreDTO s : scores) {
			if (s.isNotApplicable()) continue;
			targetCount++;
			if (s.isRecorded()) {
				recordedCount++;
				total += s.getScore();
				if (s.isFail()) failCount++;
			}
		}
	}

	public boolean isFailed() { return failCount >= 3; }                 // 3종목 이상 등외 → 불합격
	public boolean isComplete() { return recordedCount == targetCount; } // 모든 종목 기록 있음
	public int getMaxTotal() { return targetCount * 8; }

	public List<ScoreDTO> getScores() { return scores; }
	public double getTotal() { return total; }
	public int getRecordedCount() { return recordedCount; }
	public int getTargetCount() { return targetCount; }
	public int getFailCount() { return failCount; }
}