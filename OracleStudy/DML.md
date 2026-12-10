[OracleStudy](../README.md)

# DML
## INSERT문
테이블에 새로운 튜플을 삽입하는 명령어

- 새로운 튜플을 삽입할 때 데이터 입력 순서는 속성의 순서와 일치
- 데이터를 모두 입력한다면 속성명 생략 가능
```sql
INSERT INTO 테이블명[(속성리스트)] VALUES(값리스트);
```
## UPDATE문
특정 속성값을 수정하는 명령어

```sql
UPDATE 테이블명
SET 속성명1=값1[, 속성명2=값2, ...]
[WHERE 검색조건];
```
## DELETE문
테이블에 있는 튜플을 삭제하는 명령어

- 검색 조건이 없다면 모든 튜플을 삭제
```sql
DELETE FROM 테이블명 [WHERE 검색조건];
```
