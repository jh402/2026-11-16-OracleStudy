[OracleStudy](../README.md)
# 데이터 조작어-검색
SQL의 SELECT문은 데이터를 검색하는 기본 문장

**실행 순서**<br>
```
FROM → WHERE → GROUP BY → HAVING → SELECT → ORDER BY
```
## SELECT 기본 문법
```sql
SELECT [ALL|DISTINCT] 속성이름
FROM 테이블이름
[WHERE 검색조건]
[GROUP BY 속성이름]
[HAVING 검색조건]
[ORDER BY 속성이름 [ASC|DESC]]
```
**DISTINCT**<br>
DISTINCT 키워드 사용하면 중복을 제거할 수 있다.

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

<>, !=, ^= 세 연산자 모두 같은 의미지만 <>사용을 권장

LIKE와 같이 사용하는 와일드 문자
|와일드문자|의미|
|---|---|
|+|문자열을 연결|
|%|0개 이상의 문자열과 일치|
|\[문자\]|한 개의 문자와 일치|
|\[문자1-문자2\]|문자1~문자2로 시작하는 문자열|
|\[^문자\]|한 개의 문자와 불일치|
|\[^문자1-문자2\]|문자1~문자2로 시작하지 않는 문자열|
|_|특정 위치의 한 개의 문자와 일치|

**rownum**<br>
오라클 내부적으로 생성되는 가상 컬럼으로 SQL 조회 결과의 순번을 나타낸다.
```sql
--고객 목록에서 고객번호, 이름, 전화번호를 앞의 두 명만 보이기
SELECT rownum AS "순번", custid, name, phone
FROM Customer
WHERE rownum<=2;
```

## GROUP BY
[집계함수](내장함수.md) : 집계하기 위해서 GROUP BY문을 사용하고 구체적인 집계 내용은 집계함수 사용


## HAVING

## ORDER BY
