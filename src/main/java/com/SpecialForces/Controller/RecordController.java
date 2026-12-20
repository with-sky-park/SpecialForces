package com.SpecialForces.Controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.time.LocalDate;

import com.SpecialForces.Service.RecordService;
import com.SpecialForces.Service.ScoreBoardService;
import com.SpecialForces.util.UserConfig;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RecordController/*")
public class RecordController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final RecordService recordService = new RecordService();

	// GET: 입력 폼 + 기록 목록
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String connectPath = request.getPathInfo();
		String filter = normalizeFilter(request.getParameter("filter"));
		request.setAttribute("filter", filter);
		try {
			switch (connectPath) {
				case "/pushup":      request.setAttribute("records", recordService.getPushupList(filter)); break;
				case "/pullup":      request.setAttribute("records", recordService.getPullupList(filter)); break;
				case "/situp":       request.setAttribute("records", recordService.getSitupList(filter)); break;
				case "/running240m": request.setAttribute("records", recordService.getRunning240mList(filter)); break;
				case "/running3km":  request.setAttribute("records", recordService.getRunning3kmList(filter)); break;
				default:
					response.sendError(HttpServletResponse.SC_NOT_FOUND);
					return;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("listError", "기록을 불러오지 못했습니다.");
		}
		try {
			request.setAttribute("score",
					ScoreBoardService.getScore(connectPath.substring(1), UserConfig.GENDER));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		request.getRequestDispatcher("/WEB-INF/view" + connectPath + ".jsp").forward(request, response);
	}

	// POST: action=save(저장) / action=delete(삭제)
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String connectPath = request.getPathInfo();
		String backUrl = request.getContextPath() + "/RecordController" + connectPath;
		String action = request.getParameter("action");

		try {
			if ("delete".equals(action)) {
				delete(connectPath, toInt(request, "key"));
				String filter = normalizeFilter(request.getParameter("filter"));
				response.sendRedirect(backUrl + "?result=deleted&filter=" + filter);
			} else {
				save(connectPath, request);
				response.sendRedirect(backUrl + "?result=success");
			}
		} catch (IllegalArgumentException e) {
			response.sendRedirect(backUrl + "?error=" + URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8));
		} catch (SQLException e) {
			e.printStackTrace();
			response.sendRedirect(backUrl + "?error=" + URLEncoder.encode("DB 처리 중 오류가 발생했습니다.", StandardCharsets.UTF_8));
		}
	}

	// ===== 저장 =====
	private void save(String path, HttpServletRequest request) throws SQLException {
		LocalDate date = parseDate(request.getParameter("date"));
		switch (path) {
			case "/pushup":      recordService.savePushup(date, toInt(request, "reps"), toInt(request, "sets"), isPractice(request)); break;
			case "/pullup":      recordService.savePullup(date, toInt(request, "reps"), toInt(request, "sets"), isPractice(request)); break;
			case "/situp":       recordService.saveSitup(date, toInt(request, "reps"), toInt(request, "sets"), isPractice(request)); break;
			case "/running240m": recordService.saveRunning240m(date, toInt(request, "minutes"), toInt(request, "seconds"), isPractice(request)); break;
			case "/running3km":  recordService.saveRunning3km(date, toInt(request, "minutes"), toInt(request, "seconds"), isPractice(request)); break;
			default: throw new IllegalArgumentException("없는 종목입니다.");
		}
	}

	// ===== 삭제 =====
	private void delete(String path, int key) throws SQLException {
		switch (path) {
			case "/pushup":      recordService.deletePushup(key); break;
			case "/pullup":      recordService.deletePullup(key); break;
			case "/situp":       recordService.deleteSitup(key); break;
			case "/running240m": recordService.deleteRunning240m(key); break;
			case "/running3km":  recordService.deleteRunning3km(key); break;
			default: throw new IllegalArgumentException("없는 종목입니다.");
		}
	}

	// ===== 폼 값 변환 =====
	private int toInt(HttpServletRequest request, String name) {
		String value = request.getParameter(name);
		if (value == null || value.isBlank()) {
			if (name.equals("sets")) return 1;
			throw new IllegalArgumentException("값을 입력하세요: " + name);
		}
		try {
			return Integer.parseInt(value.trim());
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("숫자만 입력하세요: " + name);
		}
	}

	private boolean isPractice(HttpServletRequest request) {
		return request.getParameter("practice") != null;
	}

	private LocalDate parseDate(String value) {
		return (value == null || value.isBlank()) ? null : LocalDate.parse(value);
	}
	
	private String normalizeFilter(String filter) {
		if ("test".equals(filter) || "practice".equals(filter)) return filter;
		return "all";
	}
}