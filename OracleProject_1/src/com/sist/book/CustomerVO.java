package com.sist.book;

import lombok.Data;

/*
이름      널?       유형           
------- -------- ------------ 
CUSTID  NOT NULL NUMBER(3)    
NAME             VARCHAR2(40) 
ADDRESS          VARCHAR2(50) 
PHONE            VARCHAR2(20)
 */

@Data
public class CustomerVO {
	private int custid;
	private String name;
	private String address;
	private String phone;
}
