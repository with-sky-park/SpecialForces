package com.SpecialForces.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

import com.SpecialForces.DTO.running3kmDTO;
import com.SpecialForces.util.DBUtil;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
public class Running3kmDAO {

	public void insert(running3kmDTO dto) throws SQLException {
		String sql = "INSERT INTO running3km (running3kmDate, seconds, practice) "
				   + "VALUES (COALESCE(?, CURRENT_DATE), ?, ?)";

		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			if (dto.getRunning3kmDate() == null) pstmt.setNull(1, Types.DATE);
			else pstmt.setObject(1, dto.getRunning3kmDate());
			pstmt.setInt(2, dto.getSeconds());
			pstmt.setBoolean(3, dto.isPractice());

			pstmt.executeUpdate();
		}
	}
	
	public int averPace() throws SQLException {
		int averagePace = 0;
		int allSeconds = 0;
		int keyNum = 0;
		String sql = "SELECT seconds FROM running3km";
		try (Connection conn = DBUtil.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					keyNum++;
					allSeconds += rs.getInt("seconds");
				}
			}
		}
		
		if (keyNum != 0) {
			averagePace = allSeconds / (keyNum*3);
		} else {
			averagePace = 0;
		}
		return averagePace;
	}
	
	public int realSeconds() throws SQLException {
		int allSeconds = 0;
		int keyNum = 0;
		String sql = "SELECT seconds FROM running3km WHERE practice = 0";
		try (Connection conn = DBUtil.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					keyNum++;
					allSeconds += rs.getInt("seconds");
				}
			}
		}
		
		if (keyNum == 0) {
			allSeconds = 0;
			sql = "SELECT seconds FROM running3km";
			try (Connection conn = DBUtil.getConnection();
					PreparedStatement stmt = conn.prepareStatement(sql)) {
					try (ResultSet rs = stmt.executeQuery()) {
						while (rs.next()) {
							keyNum++;
							allSeconds += rs.getInt("seconds");
						}
					}
				}
		}
		
		if (keyNum == 0) {
			return 0;
		}
		return allSeconds / keyNum;
	}
	
	// 기록 조회 (filter: all / test / practice)
		public List<running3kmDTO> findAll(String filter) throws SQLException {
			String where = "";
			if ("test".equals(filter)) where = "WHERE practice = 0 ";
			else if ("practice".equals(filter)) where = "WHERE practice = 1 ";

			String sql = "SELECT running3kmKey, running3kmDate, seconds, practice FROM running3km "
					   + where
					   + "ORDER BY running3kmDate DESC, running3kmKey DESC";
			List<running3kmDTO> list = new ArrayList<>();

			try (Connection conn = DBUtil.getConnection();
				 PreparedStatement pstmt = conn.prepareStatement(sql);
				 ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {
					running3kmDTO dto = new running3kmDTO();
					dto.setRunning3kmKey(rs.getInt("running3kmKey"));
					dto.setRunning3kmDate(rs.getObject("running3kmDate", LocalDate.class));
					dto.setSeconds(rs.getInt("seconds"));
					dto.setPractice(rs.getBoolean("practice"));
					list.add(dto);
				}
			}
			return list;
		}

	public int delete(int key) throws SQLException {
		String sql = "DELETE FROM running3km WHERE running3kmKey = ?";
		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, key);
			return pstmt.executeUpdate();
		}
	}
}