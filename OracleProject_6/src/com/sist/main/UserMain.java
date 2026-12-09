package com.sist.main;

import java.util.*;
import com.sist.dao.*;
import com.sist.vo.*;

public class UserMain {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("검색 카테고리 선택(1. 제목, 2. chef):");
		int cate=scan.nextInt();
		System.out.println("검색어:");
		String fd=scan.next();
		
		RecipeDAO dao=new RecipeDAO();
		List<RecipeVO> list=dao.recipeFindData(cate==1?"title":"chef", fd);
		
		for(RecipeVO vo:list) {
			System.out.println(vo.getNo()+" "+
					vo.getTitle()+" "+
					vo.getChef()
			);
			
		}
	}
}
