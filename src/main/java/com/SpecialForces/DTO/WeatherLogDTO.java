package com.SpecialForces.DTO;

import java.time.LocalDate;

// weather_log 테이블 한 줄
public class WeatherLogDTO {
	private int logKey;
	private LocalDate logDate;        // 예보 날짜
	private String forecastTime;      // 예보 시각 (예: "14:00")
	private double temperature;       // 기온
	private String weatherCondition;  // 맑음, 흐림, 비 ...
	private String icon;              // 날씨 이모지

	public WeatherLogDTO() {}

	public int getLogKey() { return logKey; }
	public void setLogKey(int logKey) { this.logKey = logKey; }
	public LocalDate getLogDate() { return logDate; }
	public void setLogDate(LocalDate logDate) { this.logDate = logDate; }
	public String getForecastTime() { return forecastTime; }
	public void setForecastTime(String forecastTime) { this.forecastTime = forecastTime; }
	public double getTemperature() { return temperature; }
	public void setTemperature(double temperature) { this.temperature = temperature; }
	public String getWeatherCondition() { return weatherCondition; }
	public void setWeatherCondition(String weatherCondition) { this.weatherCondition = weatherCondition; }
	public String getIcon() { return icon; }
	public void setIcon(String icon) { this.icon = icon; }
}