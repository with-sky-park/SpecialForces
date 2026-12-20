package com.SpecialForces.Service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

import com.SpecialForces.DTO.*;
import com.SpecialForces.DAO.*;

public class RecordService {
	private final PushupDAO pushupDAO = new PushupDAO();
	private final PullupDAO pullupDAO = new PullupDAO();
	private final SitupDAO situpDAO = new SitupDAO();
	private final Running240mDAO running240mDAO = new Running240mDAO();
	private final Running3kmDAO running3kmDAO = new Running3kmDAO();

	// ===== 횟수 종목 =====

	public void savePushup(LocalDate date, int reps, int sets, boolean practice) throws SQLException {
		checkCount(reps, sets);
		pushupDTO dto = new pushupDTO();
		dto.setPushupDate(date);
		dto.setReps(reps);
		dto.setSets(practice ? sets : 1);   // 측정 기록은 1세트
		dto.setPractice(practice);
		pushupDAO.insert(dto);
	}

	public void savePullup(LocalDate date, int reps, int sets, boolean practice) throws SQLException {
		checkCount(reps, sets);
		pullupDTO dto = new pullupDTO();
		dto.setPullupDate(date);
		dto.setReps(reps);
		dto.setSets(practice ? sets : 1);
		dto.setPractice(practice);
		pullupDAO.insert(dto);
	}

	public void saveSitup(LocalDate date, int reps, int sets, boolean practice) throws SQLException {
		checkCount(reps, sets);
		situpDTO dto = new situpDTO();
		dto.setSitupDate(date);
		dto.setReps(reps);
		dto.setSets(practice ? sets : 1);
		dto.setPractice(practice);
		situpDAO.insert(dto);
	}

	// ===== 시간 종목 (분, 초 → 초) =====

	public void saveRunning240m(LocalDate date, int minutes, int seconds, boolean practice) throws SQLException {
		running240mDTO dto = new running240mDTO();
		dto.setRunning240mDate(date);
		dto.setSeconds(toSeconds(minutes, seconds));
		dto.setPractice(practice);
		running240mDAO.insert(dto);
	}

	public void saveRunning3km(LocalDate date, int minutes, int seconds, boolean practice) throws SQLException {
		running3kmDTO dto = new running3kmDTO();
		dto.setRunning3kmDate(date);
		dto.setSeconds(toSeconds(minutes, seconds));
		dto.setPractice(practice);
		running3kmDAO.insert(dto);
	}

	// ===== 공통 검사 =====

	private void checkCount(int reps, int sets) {
		if (reps < 1) throw new IllegalArgumentException("횟수는 1 이상이어야 합니다.");
		if (sets < 1) throw new IllegalArgumentException("세트는 1 이상이어야 합니다.");
	}

	private int toSeconds(int minutes, int seconds) {
		if (minutes < 0 || seconds < 0 || seconds > 59) {
			throw new IllegalArgumentException("시간을 올바르게 입력하세요. (초는 0~59)");
		}
		int total = minutes * 60 + seconds;
		if (total == 0) throw new IllegalArgumentException("기록 시간이 0초일 수는 없습니다.");
		return total;
	}
	
	// ===== 조회 =====
	public List<pushupDTO> getPushupList(String filter) throws SQLException { return pushupDAO.findAll(filter); }
	public List<pullupDTO> getPullupList(String filter) throws SQLException { return pullupDAO.findAll(filter); }
	public List<situpDTO> getSitupList(String filter) throws SQLException { return situpDAO.findAll(filter); }
	public List<running240mDTO> getRunning240mList(String filter) throws SQLException { return running240mDAO.findAll(filter); }
	public List<running3kmDTO> getRunning3kmList(String filter) throws SQLException { return running3kmDAO.findAll(filter); }

	// ===== 삭제 =====
	public void deletePushup(int key) throws SQLException { checkDeleted(pushupDAO.delete(key)); }
	public void deletePullup(int key) throws SQLException { checkDeleted(pullupDAO.delete(key)); }
	public void deleteSitup(int key) throws SQLException { checkDeleted(situpDAO.delete(key)); }
	public void deleteRunning240m(int key) throws SQLException { checkDeleted(running240mDAO.delete(key)); }
	public void deleteRunning3km(int key) throws SQLException { checkDeleted(running3kmDAO.delete(key)); }

	// 지워진 행이 없으면 (이미 삭제됐거나 없는 키)
	private void checkDeleted(int count) {
		if (count == 0) throw new IllegalArgumentException("이미 삭제되었거나 없는 기록입니다.");
	}
}