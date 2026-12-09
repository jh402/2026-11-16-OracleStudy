package com.sist.book;

import lombok.Data;

/*
오라클 데이터형
CHAR/VARCHAR2/CLOB -> String
NUMBER -> int/double
DATE -> java.util.Date
TIMESTAMP -> LocalDateTime
BLOB -> InputStream
BFILE -> InputStream


 이름        널?       유형           
--------- -------- ------------ 
BOOKID    NOT NULL NUMBER(3)    
BOOKNAME           VARCHAR2(40) 
PUBLISHER          VARCHAR2(40) 
PRICE              NUMBER(8)   
 */

@Data
public class BookVO {
	private int bookid;
	private String bookName;
	private String publisher;
	private int price;
}
