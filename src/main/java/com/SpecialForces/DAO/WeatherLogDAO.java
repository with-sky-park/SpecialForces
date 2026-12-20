package com.SpecialForces.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.SpecialForces.DTO.WeatherLogDTO;
import com.SpecialForces.DTO.WeatherStatsDTO;
import com.SpecialForces.util.DBUtil;

public class WeatherLogDAO {

	// 저장 (같은 날짜·시각이 이미 있으면 무시)
	public int insert(WeatherLogDTO dto) throws SQLException {
		String sql = "INSERT IGNORE INTO weather_log (logDate, forecastTime, temperature, weatherCondition, icon) "
				   + "VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setObject(1, dto.getLogDate());
			pstmt.setString(2, dto.getForecastTime());
			pstmt.setDouble(3, dto.getTemperature());
			pstmt.setString(4, dto.getWeatherCondition());
			pstmt.setString(5, dto.getIcon());
			return pstmt.executeUpdate();   // 1: 저장됨, 0: 이미 있어서 무시됨
		}
	}

	// 기간 검색 (최신순)
	public List<WeatherLogDTO> findByPeriod(LocalDate start, LocalDate end) throws SQLException {
		String sql = "SELECT logKey, logDate, forecastTime, temperature, weatherCondition, icon "
				   + "FROM weather_log WHERE logDate BETWEEN ? AND ? "
				   + "ORDER BY logDate DESC, forecastTime DESC";
		List<WeatherLogDTO> list = new ArrayList<>();

		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setObject(1, start);
			pstmt.setObject(2, end);
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					WeatherLogDTO dto = new WeatherLogDTO();
					dto.setLogKey(rs.getInt("logKey"));
					dto.setLogDate(rs.getObject("logDate", LocalDate.class));
					dto.setForecastTime(rs.getString("forecastTime"));
					dto.setTemperature(rs.getDouble("temperature"));
					dto.setWeatherCondition(rs.getString("weatherCondition"));
					dto.setIcon(rs.getString("icon"));
					list.add(dto);
				}
			}
		}
		return list;
	}

	// 기간 통계 (저장된 날씨가 없으면 null)
	public WeatherStatsDTO statsByPeriod(LocalDate start, LocalDate end) throws SQLException {
		String sql = "SELECT COUNT(*) AS cnt, MIN(temperature) AS minT, MAX(temperature) AS maxT, AVG(temperature) AS avgT "
				   + "FROM weather_log WHERE logDate BETWEEN ? AND ?";
		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setObject(1, start);
			pstmt.setObject(2, end);
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next() && rs.getInt("cnt") > 0) {
					return new WeatherStatsDTO(rs.getInt("cnt"), rs.getDouble("minT"),
											   rs.getDouble("maxT"), rs.getDouble("avgT"));
				}
			}
		}
		return null;
	}

	// 날씨 종류별 개수 (분류)
	public Map<String, Integer> countByCondition(LocalDate start, LocalDate end) throws SQLException {
		String sql = "SELECT weatherCondition, COUNT(*) AS cnt FROM weather_log "
				   + "WHERE logDate BETWEEN ? AND ? "
				   + "GROUP BY weatherCondition ORDER BY cnt DESC";
		Map<String, Integer> map = new LinkedHashMap<>();   // 많은 순서 유지

		try (Connection conn = DBUtil.getConnection();
			 PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setObject(1, start);
			pstmt.setObject(2, end);
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					map.put(rs.getString("weatherCondition"), rs.getInt("cnt"));
				}
			}
		}
		return map;
	}
}