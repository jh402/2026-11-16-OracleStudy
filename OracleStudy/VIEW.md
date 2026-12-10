[OracleStudy](../README.md)

# VIEW
SELECT문을 저장한 가상 테이블

user_views 테이블을 통해 사용자가 작성한 VIEW를 확인할 수 있다.

## 종류
- 단순뷰 : 한 개의 테이블을 참조하여 만들어진 뷰
- 복합뷰 : 두 개 이상의 테이블을 참조하여 만들어진 뷰
- INLINE뷰 : 임시테이블을 만들어서 처리(일회성)

|구분|단순뷰|복합뷰|인라인뷰|
|---|---|---|---|
|기반|테이블 1개 참조|테이블 2개 이상 참조|서브쿼리|
|재사용|O|O|일회성|
|JOIN|x|O|O|
|GROUP BY|X|O|O|
|함수|제한적|O|O|
|용도|특정 컬럼 조회|여러 테이블 통합|한 번만 사용|

## 옵션
- `CREATE OR REPLACE VIEW` : 없으면 VIEW 생성, 있으면 덮어쓰기
- `WITH CHECK OPTION` : 해당 VIEW에 DML 사용 가능
- `WITH READ ONLY` : 해당 VIEW에 DML 사용 불가, 읽기 전용

VIEW 문법
```sql
CREATE [OR REPLACE VIEW] view_name AS SELECT문 [WITH CHECK OPTION|WITH READ ONLY];
```
