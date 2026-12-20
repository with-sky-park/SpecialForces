package com.SpecialForces.Controller;

import java.io.IOException;
import java.sql.SQLException;

import com.SpecialForces.DTO.WeatherDTO;
import com.SpecialForces.Service.WeatherService;
import com.SpecialForces.util.UserConfig;
import com.SpecialForces.Service.PaceSetterService;
import com.SpecialForces.Service.ScoreBoardService;
import com.SpecialForces.Service.WeatherLogService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/main")
public class MainController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	// 날씨를 조회할 위치 (기상청 격자 좌표, 서울 중구)
	private static final int NX = 60;
	private static final int NY = 127;
	
	private final WeatherService weatherService = new WeatherService();
	private final WeatherLogService weatherLogService = new WeatherLogService();

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		WeatherDTO weather = weatherService.getCurrentWeather(NX,NY);
		weatherLogService.save(weather);
		
		PaceSetterService myPace = new PaceSetterService();
		request.setAttribute("weather", weather);
		if (weather != null) {	
			try {
				request.setAttribute("pace", myPace.getPaceSetter(weather.getTemperature()));
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		try {
			request.setAttribute("summary", ScoreBoardService.getSummary(UserConfig.GENDER));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		request.getRequestDispatcher("/WEB-INF/view/main.jsp").forward(request, response);
	}
}