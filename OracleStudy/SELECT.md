[OracleStudy](../README.md)
# 데이터 조작어-검색
SQL의 SELECT문은 데이터를 검색하는 기본 문장

**실행 순서**<br>
FROM → WHERE → GROUP BY → HAVING → SELECT → ORDER BY

## SELECT 기본 문법
```
SELECT [ALL|DISTINCT] 속성이름
FROM 테이블이름
[WHERE 검색조건]
[GROUP BY 속성이름]
[HAVING 검색조건]
[ORDER BY 속성이름 [ASC|DESC]]
```


## WHERE절
조건에 맞는 검색을 할 때 사용

|술어|연산자|
|---|---|
|비교|=, <>, !=, ^=, <, <=, >, >=|
|범위|BETWEEN 숫자 AND 숫자|
|집합|IN, NOT IN|
|패턴|LIKE '와일드문자'|
|NULL|IS NULL, IS NOT NULL|
|복합조건|AND, OR, NOT|



## GROUP BY

## HAVING

## ORDER BY
