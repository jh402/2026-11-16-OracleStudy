[OracleStudy](../README.md)

# SEQUENCE
- 자동으로 연속된 번호를 생성하는 역할
- 독립적으로 사용된다.
- 주로 기본키에 번호가 필요할 때 사용한다.
- 시퀀스명은 보통 'table명_컬럼명_seq' 와 같이 작성

## 생성
**옵션**



```sql
CREATE SEQUENCE emp_no_seq
START WITH 1
INCREMENT BY 1
MINVALUE 1
MAXVALUE 10
CYCLE
CACHE 5;
```
