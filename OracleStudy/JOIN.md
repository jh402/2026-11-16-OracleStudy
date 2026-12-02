[OracleStudy](../README.md)

# JOIN
두 개 이상의 테이블을 공통된 컬럼으로 연결하여 데이터를 조회하는 방법

- 관련한 데이터를 한 번에 조회
- 중복 데이터 방지
- 테이블 간 관계 활용

**권장**<br>
문법은 오라클 전용 문법보다 ANSI 문법을 권장한다.

## 종류
- INNER JOIN: 두 테이블의 공통 데이터만 가져온다.
- LEFT OUTER JOIN: 두 테이블의 공통 데이터와 왼쪽 테이블의 모든 데이터를 가져온다.
- RIGHT OUTER JOIN: 두 테이블의 공통 데이터와 오른쪽 테이블의 모든 데이터를 가져온다.
- FULL OUTER JOIN: 양쪽 테이블의 모든 데이터를 가져온다.

## INNER JOIN
### EQUI JOIN(동일한 값 연결)
같은 값으로 테이블을 연결한다.

ANSI 문법
```sql
SELECT * FROM 테이블1 INNER JOIN 테이블2
ON 테이블1.컬럼명=테이블2.컬럼명;
```

오라클 전용 문법
```sql
SELECT * FROM 테이블1, 테이블2
WHERE 테이블1.컬럼명=테이블2.컬럼명;
```

### NON-EQUI JOIN(범위 조건)
범위를 이용하여 테이블을 연결한다.

ANSI 문법
```sql
SELECT * FROM 테이블1 INNER JOIN 테이블2
ON 테이블1.컬럼명 BETWEEN 테이블2.컬럼명1 AND 테이블2.컬럼명2;
```

오라클 전용 문법
```sql
SELECT * FROM 테이블1, 테이블2
WHERE 테이블1.컬럼명 BETWEEN 테이블2.컬럼명1 AND 테이블2.컬럼명2;
```
## LEFT OUTER JOIN
왼쪽 테이블의 모든 데이터를 가져온다.

ANSI 문법
```sql
SELECT * FROM 테이블1 LEFT OUTER JOIN 테이블2
ON 테이블1.컬럼명=테이블2.컬럼명;
```

오라클 전용 문법
```sql
SELECT * FROM 테이블1, 테이블2
ON 테이블1.컬럼명=테이블2.컬럼명(+);
```
**주의**: 오른쪽 컬럼에 `(+)`를 붙이기

## RIGHT OUTER JOIN
오른쪽 테이블의 모든 데이터를 가져온다.

ANSI 문법
```sql
SELECT * FROM 테이블1 RIGHT OUTER JOIN 테이블2
ON 테이블1.컬럼명=테이블2.컬럼명;
```

오라클 전용 문법
```sql
SELECT * FROM 테이블1, 테이블2
ON 테이블1.컬럼명(+)=테이블2.컬럼명;
```
**주의**: 왼쪽 컬럼에 `(+)`를 붙이기
## FULL OUTER JOIN
양쪽 테이블의 모든 데이터를 가져온다.

ANSI 조인
```sql
SELECT * FROM 테이블1 FULL OUTER JOIN 테이블2
ON 테이블1.컬럼명=테이블2.컬럼명;
```

FULL OUTER JOIN에는 오라클 조인연산자인 `(+)`를 양쪽 동시에 사용할 수 없다.
