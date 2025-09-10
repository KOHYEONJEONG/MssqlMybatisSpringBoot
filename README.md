# mssql-mybatis-boot

Spring Boot 3.x + Java 17 + MyBatis + MSSQL 샘플 프로젝트.

## 사용법

1) `application.yml` 에 DB 접속 정보 수정
   - https://hyeonddobbi.tistory.com/502
```
url: jdbc:sqlserver://127.0.0.1:1433;databaseName=TechOT;encrypt=true;trustServerCertificate=true;sendStringParametersAsUnicode=true
username: sa
password: '1234'
```

2) MSSQL 테이블 생성
```sql
CREATE TABLE dbo.UserSessionLog (
  no INT IDENTITY(1,1) PRIMARY KEY,
  accountId VARCHAR(100) NOT NULL,
  sessionId VARCHAR(200) NOT NULL,
  lastLoginDate DATETIME2(0) NOT NULL
);

2-1) 인덱스 생성
CREATE INDEX UserSessionLog_acc_last ON dbo.UserSessionLog(accountId, lastLoginDate DESC);
```

3) 실행
```
./gradlew bootRun   # wrapper가 없으면 gradle 설치 후 gradle bootRun
```

4) 테스트
```
GET http://localhost:8080/api/sessions?accountId=kohj00
GET  http://localhost:8080/api/sessions/second
```

## 참고
- MyBatis 매퍼: `src/main/resources/mapper/UserSessionLogMapper.xml`
- Mapper 인터페이스: `com.example.demo.mapper.UserSessionLogMapper`
- 더티리드가 싫다면 XML의 `WITH (NOLOCK)` 제거 권장.(고객사가 nolock 추가해달라는 요청이 왔었다.)
  - 더티 리드(Dirty Read): 트랜잭션에서 아직 커밋되지 않은 데이터를 읽는 현상. 다른 트랜잭션이 롤백되면 잘못된 데이터를 읽은 것이 되어 데이터 일관성이 깨질 수 있음. 
  - WITH (NOLOCK) 힌트: SQL Server(MSSQL)에서 사용하는 테이블 힌트로, 데이터를 읽을 때 공유 락을 걸지 않고 바로 읽도록 함. 따라서 읽기 성능은 올라가지만 더티 리드, 팬텀 리드 같은 현상이 발생할 수 있음. 
  - 문장의 의미: "만약 더티 리드를 원하지 않는다면, XML(혹은 SQL 쿼리)에서 WITH (NOLOCK) 옵션을 제거하는 것이 좋다." → 즉, 안정성을 위해 WITH (NOLOCK)을 쓰지 말라는 조언.