[OracleStudy](../README.md)

# PL/SQL
데이터베이스 응용 프로그램을 작성하는데 사용하는 SQL전용 언어

## 제어문
### BEGIN-END
PL/SQL문을 블록화
```sql
BEGIN
  --SQL문
END
```

### IF-ELSE
조건의 검사 결과에 따라 문장을 선택적으로 수행
```sql
IF 조건 THEN
  --SQL문
[ELSIF 조건 THEN
  --SQL문
...]
[ELSE
  --SQL문]
END IF;
```

### FOR
counter 값이 범위 내에 있을 경우 FOR문의 블록 실행

- counter가 1..9이면 1부터 9까지 반복
- REVERSE는 counter 값이 감소
- counter가 cursor일 경우 cursor 갯수 만큼 반복
```sql
FOR counter IN [REVERSE] counter LOOP
  --SQL문
END LOOP
```

### WHILE
조건이 참일 경우 WHILE문의 블록 실행
```sql
WHILE 조건 LOOP
  SQL문
END LOOP;
```

do~while
```sql
LOOP
  처리문장;
  EXIT WHEN 조건;
END LOOP;
```


## 프로시저(procedure)
여러 SQL을 묶어 처리하는 프로그램

```sql
CREATE OR REPLACE PROCEDURE 프로시저명(매개변수)
IS
  --선언부
BEGIN
  --구현부
  --
END;
/
```


## 함수(Function)
계산하고 결과를 반환하는 프로그램

## 트리거(Trigger)
특정 이벤트 발생 시 자동 실행

## 비교
|구분|PROCEDURE|FUNCTION|TRIGGER|
|---|---|---|---|
|목적|업무 처리|계산, 반환|자동 실행|
|호출|직접 호출|직접 호출|자동 실행|
|반환값|선택|필수|없음|
|매개변수|가능|가능|없음|
