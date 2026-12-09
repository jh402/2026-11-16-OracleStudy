package com.sist.music;

import java.util.*;
import java.sql.*;

public class MusicDAO {
	private Connection conn;
	private PreparedStatement ps;
	private final String URL="jdbc:oracle:thin:@localhost:1521/XE";
	private static MusicDAO dao;
	
	public MusicDAO(){
		try {
			//mysql은 com.mysql.cj.Driver
			//드라이버는 ojdbc11.jar파일에 들어 있다.
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public static MusicDAO getInstance() {
		if(dao==null)
			dao=new MusicDAO();
		return dao;
	}
	
	public void getConnection() {
		try {
			conn=DriverManager.getConnection(URL, "hr", "happy");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public void disConnection() {
		try {
			if(ps!=null) ps.close();
			if(conn!=null) conn.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public void genieInsert(MusicVO vo) {
		try {
			getConnection();
			String sql="INSERT INTO genie_music VALUES("
					+ "(SELECT NVL(MAX(mno)+1, 1) FROM genie_music), "
					+ "?, ?, ?, ?, ?, ?, ?, '')";
			ps=conn.prepareStatement(sql);
			
			ps.setInt(1, vo.getCno());
			ps.setString(2, vo.getTitle());
			ps.setString(3, vo.getSinger());
			ps.setString(4, vo.getAlbum());
			ps.setString(5, vo.getPoster());
			ps.setString(6, vo.getState());
			ps.setInt(7, vo.getIdcrement());
			
			ps.executeUpdate();//데이터 갱신
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
	}
}
