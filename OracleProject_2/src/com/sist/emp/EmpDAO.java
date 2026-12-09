package com.sist.emp;

import java.util.*;

import javax.management.QueryEval;

import java.sql.*;


public class EmpDAO {
	//연결 객체
	private Connection conn;
	//송수신 객체
	private PreparedStatement ps;
	//Singlton - 한 개의 메모리 사용
	private static EmpDAO dao;
	//URL
	private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
	
	
	public EmpDAO(){
		try {
			//드라이버 설정
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public void getConnection() {
		try {
			conn=DriverManager.getConnection(URL, "hr", "happy");//연결
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public void disConnection() {
		try {
			if(ps!=null)ps.close();
			if(conn!=null)ps.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	//싱글톤
	public static EmpDAO newInstance() {
		if(dao==null)
			dao=new EmpDAO();
		return dao;
	}
	
	//로그인
	public String isLogin(int empno, String ename) {
		String result="";
		try {
			getConnection();
			//SQL Injection 방지
			String sql="SELECT COUNT(*) FROM emp WHERE empno=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, empno);//첫 번째 ?에 값 채우기
			ResultSet rs=ps.executeQuery();//결과값 받기
			rs.next();
			int count=rs.getInt(1);
			rs.close();
			
			//사번이 없는 경우
			if(count==0) {
				result="NOSABUN";
			}
			//사번이 있는 경우
			else {
				sql="SELECT ename from emp WHERE empno=?";
				ps=conn.prepareStatement(sql);
				ps.setInt(1, empno);
				rs=ps.executeQuery();
				rs.next();
				String db_name=rs.getString(1);
				rs.close();
				//로그인
				if(db_name.equals(ename)) {
					result="OK";
				}
				//없는 이름
				else {
					result="NONAME";
				}
			}
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		finally {
			disConnection();
		}
		return result;
	}
	
	//목록
	public List<EmpVO> empAllData(){
		List<EmpVO> list=new ArrayList<EmpVO>();
		try {
			getConnection();
			String sql="SELECT empno, ename, job, hiredate, deptno FROM emp ORDER BY hiredate";
			ps=conn.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				EmpVO vo=new EmpVO();
				vo.setEmpno(rs.getInt(1));
				vo.setEname(rs.getString(2));
				vo.setJob(rs.getString(3));
				vo.setHiredate(rs.getDate(4));
				vo.setDeptno(rs.getInt(5));
				list.add(vo);
			}
			rs.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
		
		
		return list;
	}
	//상세보기
	
	public static void main(String[] args) {
		
	}
}
