package com.sist.emp;

import java.util.*;
import lombok.Data;

/*
 이름       널?       유형           
-------- -------- ------------ 
EMPNO    NOT NULL NUMBER(4)    
ENAME    NOT NULL VARCHAR2(20) 
JOB               VARCHAR2(20) 
HIREDATE          DATE         
COMM              NUMBER(10,2) 
SAL               NUMBER(10,2) 
DEPTNO            NUMBER(2) 
 */

@Data
public class EmpVO {
	private int empno;
	private String ename;
	private String job;
	private Date hiredate;
	private int comm;
	private int sal;
	private int deptno;
}
