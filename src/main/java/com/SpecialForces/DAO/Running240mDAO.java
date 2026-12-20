package com.SpecialForces.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

import com.SpecialForces.DTO.running240mDTO;
import com.SpecialForces.util.DBUtil;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Running240mDAO {

	public void insert(running240mDTO dto) throws SQLException {
		String sql = "INSERT INTO running240m (running240mDate, seconds, practice) "
				   + "VALUES (COALESCE(?, CURRENT_DATE), ?, ?)";

		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {

			if (dto.getRunning240mDate() == null) pstmt.setNull(1, Types.DATE);
			else pstmt.setObject(1, dto.getRunning240mDate());
			pstmt.setInt(2, dto.getSeconds());
			pstmt.setBoolean(3, dto.isPractice());

			pstmt.executeUpdate();
		}
	}
	
	public int realSeconds() throws SQLException {
		int allSeconds = 0;
		int keyNum = 0;
		String sql = "SELECT seconds FROM running240m WHERE practice = 0";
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
			sql = "SELECT seconds FROM running240m";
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
			public List<running240mDTO> findAll(String filter) throws SQLException {
				String where = "";
				if ("test".equals(filter)) where = "WHERE practice = 0 ";
				else if ("practice".equals(filter)) where = "WHERE practice = 1 ";

				String sql = "SELECT running240mKey, running240mDate, seconds, practice FROM running240m "
						   + where
						   + "ORDER BY running240mDate DESC, running240mKey DESC";
				List<running240mDTO> list = new ArrayList<>();

				try (Connection conn = DBUtil.getConnection();
					 PreparedStatement pstmt = conn.prepareStatement(sql);
					 ResultSet rs = pstmt.executeQuery()) {

					while (rs.next()) {
						running240mDTO dto = new running240mDTO();
						dto.setRunning240mKey(rs.getInt("running240mKey"));
						dto.setRunning240mDate(rs.getObject("running240mDate", LocalDate.class));
						dto.setSeconds(rs.getInt("seconds"));
						dto.setPractice(rs.getBoolean("practice"));
						list.add(dto);
					}
				}
				return list;
			}

	public int delete(int key) throws SQLException {
		String sql = "DELETE FROM running240m WHERE running240mKey = ?";
		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, key);
			return pstmt.executeUpdate();
		}
	}
}