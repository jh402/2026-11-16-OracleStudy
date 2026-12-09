package com.sist.emp;

import lombok.*;

/*
이름     널?       유형           
------ -------- ------------ 
DEPTNO NOT NULL NUMBER(2)    
DNAME  NOT NULL VARCHAR2(20) 
LOC             VARCHAR2(20) 
 */

@Data
public class DeptVO {
	private int deptno;//부서번호
	private String dname;//부서명
	private String loc;//근무지
}
