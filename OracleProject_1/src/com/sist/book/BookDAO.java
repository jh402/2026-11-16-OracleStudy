package com.sist.book;

import java.sql.*;
import java.util.*;

/*
 * 자바 -SQL-> 오라클
 * 자바 -HTML-> 브라우저
 * 자바 -JSON-> 자바스크립트
 * 
 * GIT -우분투 명령어(CI/CD)->AWS(우분투)
*/
/*
 * 1. 오라클 연동
 * - 드라이버 등록-한 번만 수행->생성자
 * - 오라클 연결-URL/UserName/Password
 * - SQL 문장 전송-SQL문장을 작성이 가능
 * - 실행 결과값 받기-레코드 단위-한줄씩
 * 
 * 2. 브라우저/JavaScript/자바 자체 처리
 * 
 * 
 * Connection - 오라클 연결
 * PreparedStatement - sql문장을 보내고 실행 결과 받기
 *   prepareStatement() - sql문장으로 오라클 전송
 *   executeQuery() - 실행 후에 결과값 읽기
 * ResultSet - 오라클에 가지고 온 데이터 저장
 *   next() - 처음부터 밑으로 내려가며 데이터 읽기
 *   previous() - 밑에서부터 위로 올라가며 데이터 읽기
 *   데이터 읽을 때
 *   getInt()/getDouble()/getString()/getDate()/...
 * rs.close()
 * ps.close()
 * conn.close()
 */


//테이블당 한 개 생성 - 필요시에 재사용
public class BookDAO {
	//연결 객체
	private Connection conn;
	//SQL 송신/수신
	private PreparedStatement ps;
	//URL
	private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
	//드라이버 등록
	public BookDAO() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	//연결
	public void getConnection() {
		try {
			conn=DriverManager.getConnection(URL, "hr", "happy");
		}catch(Exception ex) {}
	}
	//닫기
	public void disConnection() {
		try {
			//연결이 되있다면 종료
			if(ps!=null) ps.close();
			if(conn!=null) conn.close();
		}catch(Exception ex) {}
	}
	
	//기능
	public void bookAllData() {
		try {
			//연결
			getConnection();
			
			//오라클로 보낼 sql문장 작성
			//;은 자동으로 작성, 붙이면 에러
			String sql="SELECT * FROM book WHERE publisher='굿스포츠'";
			ps=conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);//오라클로 데이터를 보내는 메소드
			
			//결과값 받기
			//ResultSet - 결과값을 저장하는 메모리 공간
			ResultSet rs=ps.executeQuery();
			rs.last();
			
			//데이터 거꾸로 가져오기
			do{
				System.out.println(
						rs.getInt("bookid")+" "
						+rs.getString("bookname")+" "
						+rs.getString("publisher")+" "
						+rs.getInt("price")
						);
			}while(rs.previous());
			rs.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		//에러가 나든 안나든 무조건 수행
		finally {
			disConnection();
		}
	}
	
	public void find() {
		Scanner scan=new Scanner(System.in);
		System.out.print("책 제목:");
		String name=scan.next();
		try {
			getConnection();
			//java에서 oracle sql문 작성 시 '%?%'는 아래와 같이 작성
			String sql="SELECT bookname, publisher FROM book WHERE bookname LIKE '%'||?||'%'";
			ps=conn.prepareStatement(sql);
			//sql문에 ?에 값 채우기
			ps.setString(1, name);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getString("bookname")+" "+rs.getString("publisher"));
			}
			rs.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		finally {
			disConnection();
		}
	}
	public static void main(String[] args) {
		BookDAO dao=new BookDAO();
		//dao.bookAllData();
		dao.find();
	}
}
