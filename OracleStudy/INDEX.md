[OracleStudy](../README.md)

# INDEX
데이터베이스에서 원하는 데이터를 빠르게 찾기 위해 사용되는 검색용 자료 구조

## 사용 목적
- WHERE 조건 검색 성능 향상
- JOIN 작업성능 향상
- ORDER BY 정렬 작업의 비용 감소
- UNIQUE 제약조건을 통한 중복 데이터 방지

## INDEX 종류
- B-Tree : 가장 일반적인 인덱스로 일반적인 검색에 사용
- UNIQUE : 중복 방지
- composite : 여러 컬럼을 동시에 조합하여 인덱스 생성하고, 여러 조건일 때 사용
- Function-Based : 함수가 적용된 컬럼에 사용
- Reverse Key : 인덱스키를 역순으로 저장

## 장점
- 검색속도 빠름
- JOIN 성능 향상
- 정렬 수 비용 절감
- UNIQUE 데이터 관리

## 단점
- INDEX는 추가로 저장공간이 필요
- INSERT/UPDATE/DELETE가 많은 곳에서 성능 저하
- 값이 거의 같은 컬럼이나 데이터가 적은 곳에서 성능 저하
- 조건 없이 전체 조회할 경우 인덱스 적용X

## INDEX 생성

```sql
CREATE [REVERSE] [UNIQUE] INDEX 인덱스명
ON 테이블명(컬럼명 [ASC|DESC] [, 컬럼명 [ASC|DESC][, ...]]);
```
