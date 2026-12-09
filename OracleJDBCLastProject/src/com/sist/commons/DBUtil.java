package com.sist.commons;

import java.sql.*;

public class DBUtil {
	private Connection conn;
	private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
	//드라이버 등록
	public DBUtil(){
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	//연결
	public Connection getConnection() {
		try {
			conn=DriverManager.getConnection(URL, "hr", "happy");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return conn;
	}
	
	public void disConnection(Connection conn, PreparedStatement ps) {
		try {
			if(ps!=null) ps.close();
			if(conn!=null) conn.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
}
