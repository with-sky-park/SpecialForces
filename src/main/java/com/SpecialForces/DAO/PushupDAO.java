package com.SpecialForces.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.SpecialForces.DTO.pushupDTO;
import com.SpecialForces.util.DBUtil;

public class PushupDAO {

	public void insert(pushupDTO dto) throws SQLException {
		// 날짜가 비어 있으면 오늘 날짜로 저장
		String sql = "INSERT INTO pushup (pushupDate, reps, sets, practice) "
				   + "VALUES (COALESCE(?, CURRENT_DATE), ?, ?, ?)";

		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			if (dto.getPushupDate() == null) pstmt.setNull(1, Types.DATE);
			else pstmt.setObject(1, dto.getPushupDate());
			pstmt.setInt(2, dto.getReps());
			pstmt.setInt(3, dto.getSets());
			pstmt.setBoolean(4, dto.isPractice());

			pstmt.executeUpdate();
		}
	}
	
	public int realReps() throws SQLException {
		int maxReps = 0;
		int temp = 0;
		int keyNum = 0;
		String sql = "SELECT reps FROM pushup WHERE practice = 0";
		try (Connection conn = DBUtil.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					keyNum++;
					temp = rs.getInt("reps");
					if (maxReps < temp) {
						maxReps = temp;
					}
				}
			}
		}
		
		if (keyNum == 0) {
			maxReps = 0;
			sql = "SELECT reps FROM pushup";
			try (Connection conn = DBUtil.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
				try (ResultSet rs = stmt.executeQuery()) {
					while (rs.next()) {
						keyNum++;
						temp = rs.getInt("reps");
						if (maxReps < temp) {
							maxReps = temp;
						}
					}
				}
			}
		}
		if (keyNum == 0) {
			return 0;
		}
		return maxReps;
	}
	
	// 전체 기록 조회 (최신순)
	// 기록 조회 (filter: all / test / practice)
	public List<pushupDTO> findAll(String filter) throws SQLException {
		String where = "";
		if ("test".equals(filter)) where = "WHERE practice = 0 ";
		else if ("practice".equals(filter)) where = "WHERE practice = 1 ";

		String sql = "SELECT pushupKey, pushupDate, reps, sets, practice FROM pushup "
				   + where
				   + "ORDER BY pushupDate DESC, pushupKey DESC";
		List<pushupDTO> list = new ArrayList<>();

		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql);
			 ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {
				pushupDTO dto = new pushupDTO();
				dto.setPushupKey(rs.getInt("pushupKey"));
				dto.setPushupDate(rs.getObject("pushupDate", LocalDate.class));
				dto.setReps(rs.getInt("reps"));
				dto.setSets(rs.getInt("sets"));
				dto.setPractice(rs.getBoolean("practice"));
				list.add(dto);
			}
		}
		return list;
	}

	// 키로 삭제 (지워진 행 수를 돌려줌)
	public int delete(int key) throws SQLException {
		String sql = "DELETE FROM pushup WHERE pushupKey = ?";
		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, key);
			return pstmt.executeUpdate();
		}
	}
}