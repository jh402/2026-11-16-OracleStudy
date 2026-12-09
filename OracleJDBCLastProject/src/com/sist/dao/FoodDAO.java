package com.sist.dao;

import java.util.*;
import java.sql.*;
import com.sist.vo.*;
import com.sist.commons.*;

public class FoodDAO {
	private Connection conn;
	private PreparedStatement ps;
	private DBUtil db=new DBUtil();
	private final int ROWSIZE=12;
	
	private static FoodDAO dao;
	
	public static FoodDAO getInstance() {
		if(dao==null) dao=new FoodDAO();
		return dao;
	}
	
	//목록
	public List<FoodVO> foodListData(int page){
		List<FoodVO> list=new ArrayList<FoodVO>();
		try {
			conn=db.getConnection();
			String sql="SELECT no, name, type, poster "
					+ "FROM food "
					+ "ORDER BY no ASC "
					+ "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";//OFFSET은 0번부터 시작
			ps=conn.prepareStatement(sql);
			
			int start=(page*ROWSIZE)-ROWSIZE;
			ps.setInt(1, start);
			ps.setInt(2, ROWSIZE);
			
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				FoodVO vo=new FoodVO();
				vo.setNo(rs.getInt(1));
				vo.setName(rs.getString(2));
				vo.setType(rs.getString(3));
				vo.setPoster(rs.getString(4));
				
				list.add(vo);
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			db.disConnection(conn, ps);
		}
		return list;
	}
	//총페이지
	public int foodTotalPage() {
		int total=0;
		try {
			conn=db.getConnection();
			String sql="SELECT CEIL(COUNT(*)/"+ROWSIZE+") FROM food";
			ps=conn.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			
			rs.next();
			total=rs.getInt(1);
			
			rs.close();
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			db.disConnection(conn, ps);
		}
		return total;
	}
	//인기순위 top 10-rownum 이용
	public List<FoodVO> foodTop10(){
		List<FoodVO> list=new ArrayList<FoodVO>();
		try {
			conn=db.getConnection();
			String sql="SELECT no, poster, name, hit "
					+ "FROM (SELECT no, poster, name, hit FROM food ORDER BY hit DESC)"
					+ "WHERE rownum<=10";
			ps=conn.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				FoodVO vo=new FoodVO();
				vo.setNo(rs.getInt(1));
				vo.setPoster(rs.getString(2));
				vo.setName(rs.getString(3));
				vo.setHit(rs.getInt(4));
				
				list.add(vo);
			}
			rs.close();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			db.disConnection(conn, ps);
		}
		return list;
	}
	
	//상세보기
	public FoodVO foodDetailData(int no) {
		FoodVO vo=new FoodVO();
		try {
			conn=db.getConnection();
			//조회수 증가
			String sql="UPDATE food SET "
					+ "hit=hit+1 "
					+ "WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, no);
			ps.executeUpdate();
			
			sql="SELECT no, name, poster, type, phone, address, score, theme, time, price, content, parking "
					+ "FROM food "
					+ "WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, no);
			ResultSet rs=ps.executeQuery();
			
			rs.next();
			//실제 출력 데이터
			vo.setNo(rs.getInt(1));
			vo.setName(rs.getString(2));
			vo.setPoster(rs.getString(3));
			vo.setType(rs.getString(4));
			vo.setPhone(rs.getString(5));
			vo.setAddress(rs.getString(6));
			vo.setScore(rs.getDouble(7));
			vo.setTheme(rs.getString(8));
			vo.setTime(rs.getString(9));
			vo.setPrice(rs.getString(10));
			vo.setContent(rs.getString(11));
			vo.setParking(rs.getString(12));
			
			rs.close();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			db.disConnection(conn, ps);
		}
		return vo;
	}
	//검색
	public List<FoodVO> foodFindData(int page, String category, String fd){
		List<FoodVO> list=new ArrayList<FoodVO>();
		try {
			conn=db.getConnection();
			//set
			String sql="SELECT no, poster, name, address, type, score "
					+ "FROM food "
					+ "WHERE "+category+" LIKE '%'||?||'%' "
					+ "OFFSET ? ROWS FETCH NEXT 20 ROWS ONLY";
			ps=conn.prepareStatement(sql);
			ps.setString(1, fd);
			ps.setInt(2, (page-1)*20);
			
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				FoodVO vo=new FoodVO();
				vo.setNo(rs.getInt(1));
				vo.setPoster(rs.getString(2));
				vo.setName(rs.getString(3));
				vo.setAddress(rs.getString(4));
				vo.setType(rs.getString(5));
				vo.setScore(rs.getDouble(6));
				
				list.add(vo);
			}
			rs.close();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			db.disConnection(conn, ps);
		}
		
		return list;
	}
	//총 페이지
	public int foodFindTotalPage(String category, String fd) {
		int total=0;
		try {
			conn=db.getConnection();
			String sql="SELECT CEIL(COUNT(*)/20) "
					+ "FROM food "
					+ "WHERE "+category+" LIKE '%'||?||'%'";
			ps=conn.prepareStatement(sql);
			ps.setString(1, fd);
			ResultSet rs=ps.executeQuery();
			rs.next();
			
			total=rs.getInt(1);
			
			rs.close();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			db.disConnection(conn, ps);
		}
		return total;
	}
	
	//예약
}
