package com.sist.jdbc;

import java.util.*;
import lombok.Data;

/*
 * NUMBER - int / double / ...
 * VARCHAR2 - String
 * DATE - java.util.Date
 * 
 * 약속
 * 키워드는 대문자
 * 두 단어 이상은 _언더바
 * 
 EMPNO     NOT NULL NUMBER(4)
 ENAME     NOT NULL VARCHAR2(20) -한글은 20/3=약 6자리, 영어는 20자
 JOB       VARCHAR2(20)
 HIREDATE  DATE
 COMM      NUMBER(10, 2)  - 10자리중 2자리는 실수로 사용할 수도 있다
 SAL       NUMBER(10, 2)
 DEPTNO    NUMBER(2)
 
 한글 이름중 가장 긴 이름은 17자
 따라서 이름은 VARCHAR22(52)로 많이 사용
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
