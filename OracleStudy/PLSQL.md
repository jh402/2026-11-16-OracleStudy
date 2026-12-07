[OracleStudy](../README.md)

# PL/SQL
데이터베이스 응용 프로그램을 작성하는데 사용하는 SQL전용 언어

기본 문법
```sql
DECLARE
  --선언부(변수 선언)
  v_name VARCHAR2(30);
BEGIN
  --구현부
EXCEPTION
  --예외처리
  WHEN OTHERS THEN --예외 발생 조건
    DBMS_OUTPUT.PUT_LINE('오류 발생');--출력
END;
/
```


## 프로시저(procedure)
여러 SQL을 묶어 처리하는 프로그램

```sql
CREATE OR REPLACE PROCEDURE 프로시저명(매개변수)
IS
  --선언부
BEGIN
  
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
