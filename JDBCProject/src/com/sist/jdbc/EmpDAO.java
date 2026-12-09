package com.sist.jdbc;

import java.util.*;
import java.sql.*;

/*
 *  VO : 데이터베이스 테이블 매칭 - 데이터형
 *  DAO: 데이터베이스 연결
 *  Manager: 외부 라이브러리 - Jsoup OPEN API
 *  Service: 윈도우/브라우저 전송
 */

public class EmpDAO {
	private Connection conn;//오라클 연결 - Socket
	private PreparedStatement ps; //BufferedReader/OutputStream
	private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
	
	//드라이버 설정
	public EmpDAO() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	//오라클 연결
	public void getConnection() {
		try {
			conn=DriverManager.getConnection(URL, "hr", "happy");
			
		}catch(Exception ex) {}
	}
	//오라클 닫기
	public void disConnection() {
		try{
			if(ps!=null)
				ps.close();//in.close(), out.close()
			if(conn!=null)
				conn.close();//socket.close()
		}catch(Exception ex) {}
	}
	//SQL 전송
	public List<EmpVO> empListData(){
		List<EmpVO> list=new ArrayList<EmpVO>();
		try {
			getConnection();
			String sql="SELECT empno, ename, job, sal FROM emp";
			ps=conn.prepareStatement(sql);//데이터 전송
			
			//값 저장
			ResultSet rs=ps.executeQuery();//sql 명령문 실행
			//결과값 받기
			//rs.next() 맨 윗줄부터
			//rs.previous() 맨 아랫줄 부터
			while(rs.next()) {
				EmpVO vo=new EmpVO();
				vo.setEmpno(rs.getInt(1));
				vo.setEname(rs.getString(2));
				vo.setJob(rs.getString(3));
				vo.setSal(rs.getInt(4));
				
				list.add(vo);
			}
			rs.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		finally {
			disConnection();
		}
		return list;
	}
}
