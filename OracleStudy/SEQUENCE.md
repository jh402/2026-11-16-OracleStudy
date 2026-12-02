[OracleStudy](../README.md)

# SEQUENCE
- 자동으로 연속된 번호를 생성하는 역할
- 독립적으로 사용된다.
- 주로 기본키에 번호가 필요할 때 사용한다.
- 시퀀스명은 보통 'table명_컬럼명_seq' 와 같이 작성

## 생성
**옵션**
- `START WITH`: 시작값
- `INCREMENT BY`: 증가값
- `MINVALUE`: 최소값
- `MAXVALUE`: 최댓값
- `CYCLE`: `MAXVALUE` 도달 후 `MINVALUE`로 돌아감
- `NOCYCLE`: `MAXVALUE` 도달 후 증가하면 오류
- `CACHE`: 시퀀스 번호를 메모리에 일부 저장
- `NOCACHE`: 미리 저장하지 않고 사용


```sql
CREATE SEQUENCE 시퀀스명
[INCREMENT BY 증가값]
[START WITH 시작값]
[MAXVALUE 최댓값 | NOMAXVALUE]
[MINVALUE 최솟값 | NOMINVALUE]
[CYCLE | NOCYCLE]
[CACHE 캐시크기 | NOCACHE]
```
