[OracleStudy](../README.md)

# SYNONYM(동의어)
- 객체의 별명이다.
- 테이블 명이 긴 경우 사용한다.

## SYNONYM 생성
- PRIVATE SYNONYM: 개인 동의어로 생성한 사용자만 알 수 있다.
- PUBLIC SYNONYM: 공통 동의어로 모든 사용자가 사용 가능하다.
```sql
CREATE [PUBLIC] SYNONYM 동의어명 FOR 사용자.테이블명;
```

## 생성된 SYNONYM 확인
개인 동의어는 user_synonyms 테이블을 통해 확인할 수 있다.
```sql
SELECT * FROM user_synonyms;
```
모든 동의어는 all_synonyms 테이블을 통해 확인할 수 있다.
```sql
SELECT * FROM all_synonyms;
```
