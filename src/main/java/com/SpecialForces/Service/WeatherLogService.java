package com.SpecialForces.Service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;

import com.SpecialForces.DAO.WeatherLogDAO;
import com.SpecialForces.DTO.WeatherDTO;
import com.SpecialForces.DTO.WeatherLogDTO;
import com.SpecialForces.DTO.WeatherStatsDTO;

public class WeatherLogService {
	private final WeatherLogDAO weatherLogDAO = new WeatherLogDAO();

	// API로 받은 날씨를 DB에 저장 (실패해도 메인 화면은 계속 보이도록 예외를 밖으로 던지지 않음)
	public void save(WeatherDTO weather) {
		if (weather == null) return;
		try {
			WeatherLogDTO log = new WeatherLogDTO();
			log.setLogDate(weather.getForecastDate() != null
					? weather.getForecastDate()
					: LocalDate.now(ZoneId.of("Asia/Seoul")));
			log.setForecastTime(weather.getForecastTime());
			log.setTemperature(weather.getTemperature());
			log.setWeatherCondition(weather.getCondition());
			log.setIcon(weather.getIcon());
			weatherLogDAO.insert(log);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// ===== 기간 검색 =====

	public List<WeatherLogDTO> getLogs(LocalDate start, LocalDate end) throws SQLException {
		return weatherLogDAO.findByPeriod(start, end);
	}

	public WeatherStatsDTO getStats(LocalDate start, LocalDate end) throws SQLException {
		return weatherLogDAO.statsByPeriod(start, end);
	}

	public Map<String, Integer> getConditionCounts(LocalDate start, LocalDate end) throws SQLException {
		return weatherLogDAO.countByCondition(start, end);
	}
}