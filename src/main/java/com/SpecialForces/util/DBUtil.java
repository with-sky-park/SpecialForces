package com.SpecialForces.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	private static final String URL =
		"jdbc:mysql://localhost:3306/specialforces?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";
	private static final String USER = "root";          // 본인 계정
	private static final String PASSWORD = "4321";    // 본인 비밀번호

	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("MySQL 드라이버를 찾을 수 없습니다.", e);
		}
	}

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}