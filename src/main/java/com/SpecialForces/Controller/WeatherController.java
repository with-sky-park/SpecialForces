package com.SpecialForces.Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;

import com.SpecialForces.Service.WeatherLogService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 저장된 날씨 기록: 기간 검색 + 통계 + 날씨 종류별 분류
@WebServlet("/weather")
public class WeatherController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final WeatherLogService weatherLogService = new WeatherLogService();

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LocalDate today = LocalDate.now(ZoneId.of("Asia/Seoul"));
		LocalDate end = parseDate(request.getParameter("end"), today);
		LocalDate start = parseDate(request.getParameter("start"), end.minusDays(6));   // 기본: 최근 7일

		if (start.isAfter(end)) {   // 시작일이 종료일보다 늦으면 서로 바꿈
			LocalDate temp = start;
			start = end;
			end = temp;
		}
		request.setAttribute("start", start);
		request.setAttribute("end", end);
		request.setAttribute("today", today);

		try {
			request.setAttribute("logs", weatherLogService.getLogs(start, end));
			request.setAttribute("stats", weatherLogService.getStats(start, end));
			request.setAttribute("conditionCounts", weatherLogService.getConditionCounts(start, end));
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("listError", "날씨 기록을 불러오지 못했습니다.");
		}
		request.getRequestDispatcher("/WEB-INF/view/weather.jsp").forward(request, response);
	}

	// 날짜 형식이 아니거나 비어 있으면 기본값 사용
	private LocalDate parseDate(String value, LocalDate defaultValue) {
		if (value == null || value.isBlank()) return defaultValue;
		try {
			return LocalDate.parse(value);
		} catch (DateTimeParseException e) {
			return defaultValue;
		}
	}
}