package com.SpecialForces.Service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.SpecialForces.DAO.PullupDAO;
import com.SpecialForces.DAO.PushupDAO;
import com.SpecialForces.DAO.Running240mDAO;
import com.SpecialForces.DAO.Running3kmDAO;
import com.SpecialForces.DAO.SitupDAO;
import com.SpecialForces.DTO.ScoreDTO;
import com.SpecialForces.DTO.ScoreSummaryDTO;

// 화면에 보여줄 점수 정리 (점수 계산은 ScoreService를 그대로 사용)
public class ScoreBoardService {

	// 메인 화면에 보여줄 순서
	private static final String[] EXERCISES = { "pushup", "situp", "pullup", "running240m", "running3km" };

	// ScoreService의 "[6.5점]" 같은 메시지에서 숫자만 꺼내기
	private static final Pattern SCORE_PATTERN = Pattern.compile("\\[([0-9.]+)점");

	// ===== 메인 화면: 다섯 종목 점수 모음 =====
	public static ScoreSummaryDTO getSummary(String gender) throws SQLException {
		List<ScoreDTO> list = new ArrayList<>();
		for (String exercise : EXERCISES) {
			list.add(getScore(exercise, gender));
		}
		return new ScoreSummaryDTO(list);
	}

	// ===== 종목 페이지: 한 종목 점수 =====
	public static ScoreDTO getScore(String exercise, String gender) throws SQLException {
		switch (exercise) {
			case "pushup": {
				int reps = new PushupDAO().realReps();
				return countResult(exercise, "팔굽혀펴기", reps, reps == 0 ? null : ScoreService.pushupScore(gender));
			}
			case "situp": {
				int reps = new SitupDAO().realReps();
				return countResult(exercise, "윗몸일으키기", reps, reps == 0 ? null : ScoreService.situpScore(gender));
			}
			case "pullup": {
				if (!"man".equals(gender)) {   // 여군은 턱걸이 대신 오래 매달리기
					return new ScoreDTO(exercise, "턱걸이", 0, "", ScoreDTO.NA);
				}
				int reps = new PullupDAO().realReps();
				return countResult(exercise, "턱걸이", reps, reps == 0 ? null : ScoreService.pullupScore());
			}
			case "running240m": {
				int seconds = new Running240mDAO().realSeconds();
				return timeResult(exercise, "240m 왕복달리기", seconds, seconds == 0 ? null : ScoreService.running240mScore(gender));
			}
			case "running3km": {
				int seconds = new Running3kmDAO().realSeconds();
				return timeResult(exercise, "3km 달리기", seconds, seconds == 0 ? null : ScoreService.running3kmScore(gender));
			}
			default:
				throw new IllegalArgumentException("없는 종목입니다: " + exercise);
		}
	}

	// ===== 결과 만들기 (기록이 0이거나 점수를 못 읽으면 "기록 없음") =====

	private static ScoreDTO countResult(String exercise, String name, int reps, String message) {
		Double point = parseScore(message);
		if (reps == 0 || point == null) return new ScoreDTO(exercise, name, 0, "", ScoreDTO.NONE);
		return new ScoreDTO(exercise, name, point, reps + "회", ScoreDTO.OK);
	}

	private static ScoreDTO timeResult(String exercise, String name, int seconds, String message) {
		Double point = parseScore(message);
		if (seconds == 0 || point == null) return new ScoreDTO(exercise, name, 0, "", ScoreDTO.NONE);
		String basis = String.format("%d:%02d", seconds / 60, seconds % 60);
		return new ScoreDTO(exercise, name, point, basis, ScoreDTO.OK);
	}

	private static Double parseScore(String message) {
		if (message == null) return null;
		Matcher m = SCORE_PATTERN.matcher(message);
		return m.find() ? Double.valueOf(m.group(1)) : null;
	}
}