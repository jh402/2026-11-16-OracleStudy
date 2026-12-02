[OracleStudy](../README.md)

# SEQUENCE
- 자동으로 연속된 번호를 생성하는 역할
- 독립적으로 사용된다.
- 주로 기본키에 번호가 필요할 때 사용한다.
- 시퀀스명은 보통 'table명_컬럼명_seq' 와 같이 작성
- `user_sequences` 테이블을 통해 사용자가 만든 시퀀스를 확인 할 수 있다.

**단점**
- 입력 실패해도 다음 번호가 저장
- ROLLBACK이 안된다.
- `CACHE`를 이용하면 일부 번호를 건너 뛸 수 있다.
- 연속적인 번호를 보장하지 않는다.


## 문법
```sql
CREATE SEQUENCE 시퀀스명
[INCREMENT BY 증가값]
[START WITH 시작값]
[MAXVALUE 최댓값]
[MINVALUE 최솟값]
[CYCLE | NOCYCLE]
[CACHE 캐시크기 | NOCACHE];
```

## 옵션
- `START WITH`: 시작값
- `INCREMENT BY`: 증가값
- `MINVALUE`: 최소값
- `MAXVALUE`: 최댓값
- `CYCLE`: `MAXVALUE` 도달 후 `MINVALUE`로 돌아감
- `NOCYCLE`: `MAXVALUE` 도달 후 증가하면 오류
- `CACHE`: 시퀀스 번호를 메모리에 일부 저장
- `NOCACHE`: 미리 저장하지 않고 사용

## 사용
- `nextval`: 다음 번호를 생성
- `currval`: 현재 번호를 확인

```sql
SELECT 시퀀스명.nextval FROM 테이블명;
SELECT 시퀀스명.currval FROM 테이블명;
```

## 시퀀스 수정
아래 명령문을 통해 옵션을 변경할 수 있다.
```sql
ALTER SEQUENCE 시퀀스명 옵션;
```
