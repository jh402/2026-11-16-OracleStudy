[OracleStudy](../README.md)

# PL/SQL
데이터베이스 응용 프로그램을 작성하는데 사용하는 SQL전용 언어

## 변수
### %TYPE
실제 테이블의 컬럼 데이터형을 가져온다.
```sql
DECLARE
  변수명 테이블명.컬럼명%TYPE;
BEGIN
  --구현부
END;
/
```

### %ROWTYPE
테이블의 있는 모든 컬럼의 데이터형을 읽어온다.
```sql
DECLARE
  변수명 테이블명%ROWTYPE;
BEGIN
  --구현부
END;
/
```

### 사용자 정의(RECORD)
여러 개의 테이블이 연결되어 있을 때 사용
```sql
DECLARE
  TYPE 레코드명 IS RECORD(
    변수명 데이터타입;
    ...
  );
  --RECORD변수 선언
  레코드변수명 레코드명;
BEGIN
END;
/
```

### CURSOR
row를 여러 개 저장
```sql
DECLARE
  CURSOR 커서명 IS
    SELECT문
BEGIN
END;
/
```


## 제어문
### IF-ELSE
조건의 검사 결과에 따라 문장을 선택적으로 수행
```sql
IF 조건 THEN
  처리문장;
[ELSIF 조건 THEN
  처리문장;
...]
[ELSE
  처리문장;]
END IF;
```

### FOR
counter 값이 범위 내에 있을 경우 FOR문의 블록 실행

- counter가 1..9이면 1부터 9까지 반복
- REVERSE는 counter 값이 감소
- counter가 cursor일 경우 cursor 갯수 만큼 반복
```sql
FOR counter IN [REVERSE] counter LOOP
  처리문장;
END LOOP;
```

### WHILE
조건이 참일 경우 WHILE문의 블록 실행
```sql
WHILE 조건 LOOP
  처리문장;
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

프로시저 형식
```sql
CREATE OR REPLACE PROCEDURE 프로시저명(매개변수)
IS
  --선언부
BEGIN
  --구현부
END;
/
```


## 함수(Function)
계산하고 결과를 반환하는 프로그램
```sql
CREATE OR REPLACE FUNCTION 함수명(매개변수)
RETURN 데이터형
IS
  --선언부
BEGIN
  --구현부
  RETURN 리턴값;
END;
/
```

## 트리거(Trigger)
특정 이벤트 발생 시 자동 실행

- `BEFORE` : 이벤트가 실제로 진행되기 직전에 작동
- `AFTER` : 이벤트가 완료된 후에 작동

```sql
CREATE OR REPLACE TRIGGER 트리거명
BEFORE|AFTER INSERT|UPDATE|DELETE문 테이블명
EACH ROW
  --선언부
BEGIN
  --구현부
END;
/
```
## 비교
|구분|PROCEDURE|FUNCTION|TRIGGER|
|---|---|---|---|
|목적|업무 처리|계산, 반환|자동 실행|
|호출|직접 호출|직접 호출|자동 실행|
|반환값|선택|필수|없음|
|매개변수|가능|가능|없음|
