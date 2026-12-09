package com.sist.dao;

import java.util.*;
import java.sql.*;
import com.sist.vo.*;
import com.sist.commons.*;

public class RecipeDAO {
	private Connection conn;
	private PreparedStatement ps;
	private DBUtil db=new DBUtil();
	private final int ROWSIZE=12;
	
	private static RecipeDAO dao;
	
	public static RecipeDAO getInstance() {
		if(dao==null) dao=new RecipeDAO();
		return dao;
	}
	
	//목록
	public List<RecipeVO> recipeListData(int page){
		List<RecipeVO> list=new ArrayList<RecipeVO>();
		try {
			conn=db.getConnection();
			String sql="SELECT no, title, poster, chef "
					+ "FROM recipe "
					+ "ORDER BY no ASC "
					+ "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";//OFFSET은 0번부터 시작
			ps=conn.prepareStatement(sql);
			
			int start=(page*ROWSIZE)-ROWSIZE;
			ps.setInt(1, start);
			ps.setInt(2, ROWSIZE);
			
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				RecipeVO vo=new RecipeVO();
				vo.setNo(rs.getInt(1));
				vo.setTitle(rs.getString(2));
				vo.setPoster(rs.getString(3));
				vo.setChef(rs.getString(4));
				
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
	public int recipeTotalPage() {
		int total=0;
		try {
			conn=db.getConnection();
			String sql="SELECT CEIL(COUNT(*)/"+ROWSIZE+") FROM recipe";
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
	public List<RecipeVO> recipeTop10(){
		List<RecipeVO> list=new ArrayList<RecipeVO>();
		try {
			conn=db.getConnection();
			String sql="SELECT no, poster, title, hit "
					+ "FROM (SELECT no, poster, title, hit FROM recipe ORDER BY hit DESC)"
					+ "WHERE rownum<=10";
			ps=conn.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				RecipeVO vo=new RecipeVO();
				vo.setNo(rs.getInt(1));
				vo.setPoster(rs.getString(2));
				vo.setTitle(rs.getString(3));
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
	public RecipeVO recipeDetailData(int no) {
		RecipeVO vo=new RecipeVO();
		try {
			conn=db.getConnection();
			//조회수 증가
			String sql="UPDATE recipe SET "
					+ "hit=hit+1 "
					+ "WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, no);
			ps.executeUpdate();
			
			sql="SELECT no, title, poster, chef, link "
					+ "FROM recipe "
					+ "WHERE no=?";
			ps=conn.prepareStatement(sql);
			ps.setInt(1, no);
			ResultSet rs=ps.executeQuery();
			
			rs.next();
			//실제 출력 데이터
			vo.setNo(rs.getInt(1));
			vo.setTitle(rs.getString(2));
			vo.setPoster(rs.getString(3));
			vo.setChef(rs.getString(4));
			vo.setLink(rs.getString(5));
			
			rs.close();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			db.disConnection(conn, ps);
		}
		return vo;
	}
	//예약
}
