package com.SpecialForces.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import com.SpecialForces.DTO.WeatherDTO;
import com.SpecialForces.client.KmaApiClient;

public class WeatherService {
	private final KmaApiClient kmaApiClient = new KmaApiClient();

	/** 현재 날씨. 실패하면 null을 돌려줘서 메인 화면은 그대로 뜨게 함 */
	public WeatherDTO getCurrentWeather(int nx, int ny) {
		try {
			LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Seoul"));
			LocalDateTime base = (now.getMinute() < 45) ? now.minusHours(1) : now;
			String baseDate = base.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
			String baseTime = base.format(DateTimeFormatter.ofPattern("HH")) + "30";

			Map<String, String> v = kmaApiClient.fetchUltraShortForecast(baseDate, baseTime, nx, ny);
			if (!v.containsKey("T1H")) return null;

			WeatherDTO dto = new WeatherDTO();
			dto.setTemperature(Double.parseDouble(v.get("T1H")));

			String pty = v.getOrDefault("PTY", "0");
			if (!"0".equals(pty)) {             // 비나 눈이 오면 강수형태 우선
				dto.setCondition(ptyText(pty));
				dto.setIcon(ptyIcon(pty));
			} else {
				String sky = v.getOrDefault("SKY", "1");
				dto.setCondition(skyText(sky));
				dto.setIcon(skyIcon(sky));
			}

			String t = v.getOrDefault("FCST_TIME", "");
			dto.setForecastTime(t.length() == 4 ? t.substring(0, 2) + ":" + t.substring(2) : t);
			
			String d = v.get("FCST_DATE");
			dto.setForecastDate(d != null
					? LocalDate.parse(d, DateTimeFormatter.BASIC_ISO_DATE)
					: LocalDate.now(ZoneId.of("Asia/Seoul")));
			
			System.out.println("[파싱 결과] 날짜=" + dto.getForecastDate()
	        + ", 시각=" + dto.getForecastTime()
	        + ", 기온=" + dto.getTemperature()
	        + ", 날씨=" + dto.getCondition());
			
			return dto; 
		} catch (Exception e) {
			e.printStackTrace();   // 콘솔에서 원인 확인용
			return null;
		}
	}

	private String skyText(String code) {
		switch (code) {
			case "1": return "맑음";
			case "3": return "구름많음";
			case "4": return "흐림";
			default:  return "알 수 없음";
		}
	}

	private String skyIcon(String code) {
		switch (code) {
			case "1": return "☀️";
			case "3": return "⛅";
			case "4": return "☁️";
			default:  return "🌡️";
		}
	}

	private String ptyText(String code) {
		switch (code) {
			case "1": return "비";
			case "2": return "비/눈";
			case "3": return "눈";
			case "5": return "빗방울";
			case "6": return "빗방울눈날림";
			case "7": return "눈날림";
			default:  return "강수";
		}
	}

	private String ptyIcon(String code) {
		switch (code) {
			case "3": case "7": return "❄️";
			case "2": case "6": return "🌨️";
			default:            return "🌧️";
		}
	}
}