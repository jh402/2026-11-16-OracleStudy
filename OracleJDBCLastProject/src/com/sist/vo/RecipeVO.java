package com.sist.vo;

import lombok.Data;

/*
이름     널?       유형             
------ -------- -------------- 
NO     NOT NULL NUMBER         
TITLE  NOT NULL VARCHAR2(2000) 
POSTER NOT NULL VARCHAR2(300)  
CHEF   NOT NULL VARCHAR2(1000) 
LINK            VARCHAR2(200)  
HIT             NUMBER  
 */

@Data
public class RecipeVO {
	private int no, hit;
	private String title, poster, chef, link;
}
