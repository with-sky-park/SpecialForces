package com.SpecialForces.client;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class KmaApiClient {
	private static final String URL =
		"https://apis.data.go.kr/1360000/VilageFcstInfoService_2.0/getUltraSrtFcst";

	private final String serviceKey;
	private final HttpClient http = HttpClient.newBuilder()
			.connectTimeout(Duration.ofSeconds(5)).build();
	private final ObjectMapper mapper = new ObjectMapper();

	public KmaApiClient() {
		try (InputStream in = getClass().getResourceAsStream("/api.properties")) {
			if (in == null) throw new IllegalStateException("api.properties 파일이 없습니다.");
			Properties p = new Properties();
			p.load(in);
			this.serviceKey = p.getProperty("kma.serviceKey");
		} catch (IOException e) {
			throw new IllegalStateException("api.properties를 읽을 수 없습니다.", e);
		}
	}

	/** 초단기예보에서 가장 가까운 시각의 값들을 {카테고리: 값}으로 반환 (예: T1H=-3, SKY=1, PTY=0) */
	public Map<String, String> fetchUltraShortForecast(String baseDate, String baseTime, int nx, int ny)
			throws IOException, InterruptedException {
		String query = "?serviceKey=" + URLEncoder.encode(serviceKey, StandardCharsets.UTF_8)
				+ "&pageNo=1&numOfRows=60&dataType=JSON"
				+ "&base_date=" + baseDate + "&base_time=" + baseTime
				+ "&nx=" + nx + "&ny=" + ny;

		HttpRequest req = HttpRequest.newBuilder(URI.create(URL + query))
				.timeout(Duration.ofSeconds(5)).GET().build();
		String body = http.send(req, HttpResponse.BodyHandlers.ofString()).body();
		System.out.println("[기상청 응답] " + body);
		
		JsonNode root = mapper.readTree(body);   // 키 오류 등으로 XML이 오면 여기서 예외
		String code = root.path("response").path("header").path("resultCode").asText();
		if (!"00".equals(code)) {
			throw new IOException("기상청 API 오류: " + root.path("response").path("header").path("resultMsg").asText());
		}

		// 예보 시각이 가장 빠른 것만 모으기
		String firstTime = null;
		Map<String, String> result = new HashMap<>();
		for (JsonNode item : root.path("response").path("body").path("items").path("item")) {
			String time = item.path("fcstDate").asText() + item.path("fcstTime").asText();
			if (firstTime == null || time.compareTo(firstTime) < 0) {
				firstTime = time;
				result.clear();
			}
			if (time.equals(firstTime)) {
				result.put(item.path("category").asText(), item.path("fcstValue").asText());
			}
		}
		if (firstTime != null) result.put("FCST_TIME", firstTime.substring(8));
		if (firstTime != null) result.put("FCST_DATE", firstTime.substring(0, 8));
		return result;
	}
}