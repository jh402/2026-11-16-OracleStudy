package com.sist.music;

import lombok.Data;

/*
이름         널? 유형             
---------- -- -------------- 
MNO           NUMBER         
CNO           NUMBER         
TITLE         VARCHAR2(2500) 
SINGER        VARCHAR2(2000) 
ALBUM         VARCHAR2(2000) 
POSTER        VARCHAR2(300)  
STATE         VARCHAR2(10)   
IDCREMMENT    NUMBER         
KEY           VARCHAR2(50) 
 */
@Data
public class MusicVO {
	private int mno;
	private int cno;
	private String title;
	private String singer;
	private String album;
	private String poster;
	private String state;
	private int idcrement;
	private String key;
}
