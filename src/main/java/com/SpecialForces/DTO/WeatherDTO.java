package com.SpecialForces.DTO;

import java.time.LocalDate;

public class WeatherDTO {
	private double temperature;   // 기온
	private String condition;     // 맑음, 흐림, 비 ...
	private String icon;          // 날씨 이모지
	private String forecastTime;  // 예보 시각 (예: 14:00)
	private LocalDate forecastDate;
	
	public WeatherDTO() {}

	public double getTemperature() { return temperature; }
	public void setTemperature(double temperature) { this.temperature = temperature; }
	public String getCondition() { return condition; }
	public void setCondition(String condition) { this.condition = condition; }
	public String getIcon() { return icon; }
	public void setIcon(String icon) { this.icon = icon; }
	public String getForecastTime() { return forecastTime; }
	public void setForecastTime(String forecastTime) { this.forecastTime = forecastTime; }
	public LocalDate getForecastDate() { return forecastDate; }
	public void setForecastDate(LocalDate forecastDate) { this.forecastDate = forecastDate; }
}