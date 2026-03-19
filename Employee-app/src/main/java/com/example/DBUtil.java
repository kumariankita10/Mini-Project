package com.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	public static final String url = "jdbc:postgresql://localhost:5432/employee_db";
	public static final String uname = "postgres";
	public static final String pwd = "123";

	public static Connection getConnection() throws Exception {
		Class.forName("org.postgresql.Driver");
		return DriverManager.getConnection(url, uname, pwd);
	}

}
