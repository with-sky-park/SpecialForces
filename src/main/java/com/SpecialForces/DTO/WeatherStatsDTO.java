package com.SpecialForces.DTO;

// 기간별 기온 통계
public class WeatherStatsDTO {
	private int count;       // 저장된 날씨 개수
	private double min;      // 최저 기온
	private double max;      // 최고 기온
	private double average;  // 평균 기온

	public WeatherStatsDTO(int count, double min, double max, double average) {
		this.count = count;
		this.min = min;
		this.max = max;
		this.average = average;
	}

	public int getCount() { return count; }
	public double getMin() { return min; }
	public double getMax() { return max; }
	public double getAverage() { return average; }
}