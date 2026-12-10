[OracleStudy](../README.md)

# DDL
데이터를 저장할 테이블의 구조를 만드는 명령어

## CREATE
데이터베이스 객체를 만들 때 사용하는 명령어

```sql
CREATE TABLE 테이블명(
  컬럼명 데이터타입
    [NULL|NOT NULL|UNIQUE|DEFAULT 기본값|CHECK 기본조건]
    [PRIMARY KEY(컬럼명[, 컬럼명, ...])]
    [FOREIGN KEY 컬럼명 REFERENCES 테이블이름(컬럼명)]
    [ON DELETE [CASCADE|SET NULL]]
);
```

### 이름 만들 때 규칙
- 테이블명, 컬럼명 식별자는 문자로 시작(알파벳, 한글)
- 알파벳은 대소문자 구분x
- 한글은 운영체제에서 한글 읽는 방법이 다르다(깨질 수 있음)
- 테이블명이나 컬럼명은 30byte까지 작성 가능
- 의미를 알 수 있게 부여하기
- 같은 데이터베이스나 테이블 안에서는 이름 중복x
- 키워드는 사용x
- 숫자는 사용 가능(단 앞에 사용x)
- 특수기호는 (_, $)만 사용 가능

### 제약조건
- NOT NULL:반드시 입력값이 필요한 경우
- UNIQUE:주로 후보키로 사용, NULL값을 허용, 중복 없는 값
- PRIMARY KEY:기본키, 반드시 입력값, 중복 없는 값, 테이블당 하나를 권장
- FOREIGN KEY: 다른 테이블 참조, 참조하는 테이블의 컬럼 값이 있어야 한다.
- CHECK: 지정된 데이터만 입력
- DEFAULT: 초기값 입력

**주의**<br>
- 컬럼 한 개에 여러 개의 제약조건이 가능
- 한 개 테이블 안에서는 PRIMARY KEY는 한 개만 사용 가능
- DEFAULT는 제약조건X

### CONSTRAINT
CONSTRAINT를 사용하여 제약조건 이름을 지정

제약 조건 이름은 보통 '테이블명_컬럼명_제약조건약자' 로 작성

이름이 user_constraints 테이블에 저장되기 때문에 값이 중복되지 않게 하기 위함이다.

**제약조건 약자**
- nn : NOT NULL
- pk : PRIMARY KEY
- fk : FOREIGN KEY
- ck : CHECK
- uk : UNIQUE

```sql
CREATE TABLE 테이블명(
  컬럼명 데이터타입 CONSTRAINT 테이블명_컬럼명_제약조건약자 제약조건
);
```

PRIMARY KEY나 FOREIGN KEY는 보통 아래와 같이 작성한다.
```sql
CREATE TABLE 테이블명(
  컬럼명1 데이터타입,
  컬럼명2 데이터타입,
  CONSTRAINT 테이블명_컬럼명1_pk PRIMARY KEY(컬럼명1), 
  CONSTRAINT 테이블명_컬럼명2_fk FOREIGN KEY(컬럼명2) REFERENCES 참조테이블명(컬럼명)
);
```

## ALTER
데이터베이스 객체의 구조를 변경할 때 사용하는 명령어

컬럼을 추가, 데이터 타입 변경, 제거
```sql
ALTER TABLE 테이블명 ADD 컬럼명 데이터타입;--컬럼 추가
ALTER TABLE 테이블명 MODIFY 컬럼명 데이터타입;--데이터타입 변경
ALTER TABLE 테이블명 DROP COLUMN 컬럼명;--컬럼 제거
```

기본키로 변경할 때는 ADD를 사용
```sql
ALTER TABLE 테이블명 ADD CONSTRAINT 제약조건이름 PRIMARY KEY(컬럼명);
```

## DROP
데이터베이스 객체 자체를 삭제하는 명령어

```sql
DROP TABLE 테이블명;
```

**주의**

DROP문은 테이블 구조와 데이터를 모두 삭제하므로 주의해야 한다.
