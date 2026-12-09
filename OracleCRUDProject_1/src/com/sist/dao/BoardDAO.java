package com.sist.dao;

import java.util.*;
import java.sql.*;

public class BoardDAO {
	private Connection conn;
	private PreparedStatement ps;
	private final String URL="jdbc:oracle:thin:@localhost:1521:XE";
	//싱글톤
	private static BoardDAO dao;
	
	//드라이버 등록
	public BoardDAO() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	//싱글톤-접속자 한 명당 1개-메모리절약
	public static BoardDAO getInstance() {
		if(dao==null)
			dao=new BoardDAO();
		return dao;
	}
	
	//연결
	public void getConnection() {
		try {
			conn=DriverManager.getConnection(URL, "hr", "happy");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	//닫기
	public void disConnection() {
		try {
			if(ps!=null)ps.close();
			if(conn!=null)conn.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	//기능
	//목록 출력-페이지나누기->OFFSET사용
	public List<BoardVO> boardList(int page){
		List<BoardVO> list=new ArrayList<BoardVO>();
		try {
			getConnection();
			//ORDER BY로 가장 최신것 올려두기
			String sql="SELECT no, subject, name, regdate, hit "
					+ "FROM board "
					+ "ORDER BY no DESC "
					+ "OFFSET ? ROWS FETCH NEXT 10 ROWS ONLY";
			//OFFSET은 0번부터
			//MySQL : LIMIT ?, 10
			ps=conn.prepareStatement(sql);
			int start=(page*10)-10;
			ps.setInt(1, start);
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				BoardVO vo=new BoardVO();
				vo.setNo(rs.getInt(1));
				vo.setSubject(rs.getString(2));
				vo.setName(rs.getString(3));
				vo.setRegdate(rs.getDate(4));
				vo.setHit(rs.getInt(5));
				
				list.add(vo);
			}
			rs.close();
			ps.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
		return list;
	}
	public int boardTotalPage() {
		int total=0;
		try {
			getConnection();
			String sql="SELECT CEIL(COUNT(*)/10) FROM board";
			ps=conn.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			//1개이므로
			rs.next();
			total=rs.getInt(1);
			
			rs.close();
			ps.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
		return total;
	}
	
	//추가
	public int boardInsert(BoardVO vo) {
		int result=0;
		try {
			getConnection();
			String sql="INSERT INTO board(no, name, subject, content, pwd) "
					+ "VALUES((SELECT NVL(MAX(no)+1, 1) FROM board), ?, ?, ?, ?)";
			ps=conn.prepareStatement(sql);
			ps.setString(1, vo.getName());
			ps.setString(2, vo.getSubject());
			ps.setString(3, vo.getContent());
			ps.setString(4, vo.getPwd());
			
			conn.setAutoCommit(false);//오토커밋 해제
			
			result=ps.executeUpdate();//오토커밋
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
		return result;
	}
	
	//상세보기
	public BoardVO boardDetailData(int no) {
		BoardVO vo=new BoardVO();
		try {
			getConnection();
			//조회수 증가
			String sql="UPDATE board SET hit=hit+1 WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, no);
			ps.executeUpdate();
			//상세보기
			sql="SELECT no, name, subject, content, regdate, hit FROM board WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, no);
			ResultSet rs=ps.executeQuery();
			rs.next();
			
			vo.setNo(rs.getInt(1));
			vo.setName(rs.getString(2));
			vo.setSubject(rs.getString(3));
			vo.setContent(rs.getString(4));
			vo.setRegdate(rs.getDate(5));
			vo.setHit(rs.getInt(6));
			
			rs.close();ps.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
		
		return vo;
	}
	
	
	//수정
	public BoardVO boardUpdateData(int no) {
		BoardVO vo=new BoardVO();
		try {
			getConnection();
			//상세보기
			String sql="SELECT no, name, subject, content FROM board WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, no);
			ResultSet rs=ps.executeQuery();
			rs.next();
			
			vo.setNo(rs.getInt(1));
			vo.setName(rs.getString(2));
			vo.setSubject(rs.getString(3));
			vo.setContent(rs.getString(4));
			
			rs.close();ps.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
		return vo;
	}
	
	public boolean boardUpdate(BoardVO vo) {
		boolean bCheck=false;
		
		try {
			getConnection();
			String sql="SELECT pwd FROM board WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, vo.getNo());
			ResultSet rs=ps.executeQuery();
			
			rs.next();
			String db_pwd=rs.getString(1);
			
			if(db_pwd.equals(vo.getPwd())){
				sql="UPDATE board SET name=?, subject=?, content=? WHERE no=?";
				ps=conn.prepareStatement(sql);
				ps.setString(1, vo.getName());
				ps.setString(2, vo.getSubject());
				ps.setString(3, vo.getContent());
				ps.setInt(4, vo.getNo());
				
				ps.executeUpdate();
				
				bCheck=true;
			}
			
			rs.close();
			ps.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
		return bCheck;
	}
	
	//삭제
	public boolean boardDelete(int no, String pwd) {
		boolean bCheck=false;
		try {
			getConnection();
			String sql="SELECT pwd FROM board WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, no);
			ResultSet rs=ps.executeQuery();
			rs.next();
			
			
			String db_pwd=rs.getString(1);
			if(db_pwd.equals(pwd)) {
				sql="DELETE FROM board WHERE no=?";
				ps=conn.prepareStatement(sql);
				ps.setInt(1, no);
				ps.executeUpdate();
				bCheck=true;
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			disConnection();
		}
		
		return bCheck;
	}
}
