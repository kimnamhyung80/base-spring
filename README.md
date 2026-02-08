# 🚀 Spring Base Framework

> **우주최강** 엔터프라이즈급 Spring Boot REST API 프레임워크  
> 비즈니스 로직에만 집중할 수 있도록 모든 인프라가 준비되어 있습니다.

---

## 📋 개요

Java 17+, Spring Boot 3.2 기반의 **프로덕션 레디** REST API 프레임워크입니다.

- ✅ **JWT + OAuth2** 인증 완비
- ✅ **JPA + MyBatis** 이중 지원
- ✅ **PostgreSQL** 기본 (Oracle, MySQL 샘플 포함)
- ✅ **Redis** 캐싱
- ✅ **Swagger** API 문서 자동화

---

## 📁 프로젝트 구조

```
src/main/java/com/framework/springbase/
│
├── SpringbaseApplication.java
│
├── domain/                          # 도메인 (비즈니스)
│   │
│   ├── user/                        # 사용자 도메인
│   │   ├── controller/              # AuthController, UserController
│   │   ├── dto/request/             # SignUpRequest, LoginRequest...
│   │   ├── dto/response/            # TokenResponse, UserResponse
│   │   ├── entity/                  # User, RefreshToken, Role, UserStatus
│   │   ├── repository/              # UserRepository, RefreshTokenRepository
│   │   └── service/                 # AuthService, UserService
│   │
│   ├── sample/                      # 샘플 도메인 (JPA + MyBatis 예제)
│   │   ├── controller/              # SampleController
│   │   ├── dto/                     # SampleCreateDto, SampleResponseDto
│   │   ├── entity/                  # Sample
│   │   ├── mapper/                  # SampleMapper (MyBatis)
│   │   ├── repository/              # SampleRepository (JPA)
│   │   └── service/                 # SampleService
│   │
│   └── common/                      # 공통 코드 관리
│       ├── controller/              # CommonCodeController
│       ├── dto/                     # CommonCodeResponse
│       ├── entity/                  # CommonCodeGroup, CommonCode
│       ├── repository/
│       └── service/
│
├── global/                          # 전역 공통
│   │
│   ├── common/
│   │   ├── dto/                     # ApiResponse, PageResponse, BaseDto
│   │   ├── entity/                  # BaseEntity, BaseEntityWithSoftDelete
│   │   ├── enums/                   # BaseEnum, UseYn, DelYn, Status
│   │   └── service/                 # RedisService
│   │
│   ├── config/                      # 설정
│   │   ├── SecurityConfig.java      # Spring Security (JWT + OAuth2)
│   │   ├── RedisConfig.java
│   │   ├── JpaConfig.java
│   │   ├── MyBatisConfig.java
│   │   ├── CorsConfig.java
│   │   ├── AuditConfig.java
│   │   └── SwaggerConfig.java
│   │
│   ├── error/                       # 예외 처리
│   │   ├── ErrorCode.java           # 에러 코드 정의
│   │   ├── GlobalExceptionHandler.java
│   │   └── exception/               # BusinessException 등
│   │
│   ├── security/
│   │   ├── jwt/                     # JWT 관련 클래스
│   │   └── oauth2/                  # OAuth2 관련 클래스
│   │
│   └── util/                        # 유틸리티
│       ├── DateUtils.java
│       ├── StringUtil.java
│       ├── JsonUtils.java
│       └── RequestUtils.java
│
└── resources/
    ├── application.yml              # 공통 설정 (PostgreSQL 기본)
    ├── application-local.yml        # 로컬 환경
    ├── application-prod.yml         # 운영 환경
    ├── logback-spring.xml           # 로깅 설정
    └── mapper/                      # MyBatis XML
        └── sample/SampleMapper.xml
```

---

## 🛠️ 기술 스택

| 구분 | 기술 |
|------|------|
| Language | Java 17+ |
| Framework | Spring Boot 3.2.2 |
| Build | Gradle |
| Security | Spring Security, JWT, OAuth2 |
| Database | **PostgreSQL** (Oracle, MySQL 주석 샘플) |
| ORM | Spring Data JPA |
| SQL Mapper | MyBatis 3.0.3 |
| Cache | Redis |
| API Docs | Swagger (springdoc-openapi) |

---

## ⚙️ 데이터베이스 설정

### PostgreSQL (기본)
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/springbase
    username: postgres
    password: postgres
    driver-class-name: org.postgresql.Driver
  jpa:
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
```

### Oracle (주석 해제 후 사용)
```yaml
# spring:
#   datasource:
#     url: jdbc:oracle:thin:@localhost:1521:xe
#     username: system
#     password: oracle
#     driver-class-name: oracle.jdbc.OracleDriver
#   jpa:
#     properties:
#       hibernate:
#         dialect: org.hibernate.dialect.OracleDialect
```

### MySQL (주석 해제 후 사용)
```yaml
# spring:
#   datasource:
#     url: jdbc:mysql://localhost:3306/springbase
#     username: root
#     password: mysql
#     driver-class-name: com.mysql.cj.jdbc.Driver
#   jpa:
#     properties:
#       hibernate:
#         dialect: org.hibernate.dialect.MySQLDialect
```

---

## 🚀 실행 방법

```bash
# 빌드
./gradlew build

# 실행 (로컬)
./gradlew bootRun

# JAR 실행
java -jar build/libs/springbase-1.0.0.jar
```

---

## 📚 API 문서

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI Docs**: http://localhost:8080/v3/api-docs

---

## 🔑 API 예시

### 회원가입
```http
POST /api/v1/auth/signup
{
  "email": "user@example.com",
  "username": "testuser",
  "password": "Password123!",
  "passwordConfirm": "Password123!",
  "name": "홍길동"
}
```

### 로그인
```http
POST /api/v1/auth/login
{
  "emailOrUsername": "user@example.com",
  "password": "Password123!"
}
```

### 인증 필요 API
```http
GET /api/v1/users/me
Authorization: Bearer {accessToken}
```

---

## 📂 샘플 API (JPA + MyBatis 혼용)

| Method | Endpoint | 설명 | 방식 |
|--------|----------|------|------|
| GET | `/api/v1/samples` | 목록 (JPA) | JPA |
| GET | `/api/v1/samples/{id}` | 상세 (JPA) | JPA |
| POST | `/api/v1/samples` | 생성 | JPA |
| PATCH | `/api/v1/samples/{id}` | 수정 | JPA |
| DELETE | `/api/v1/samples/{id}` | 삭제 | JPA |
| GET | `/api/v1/samples/mybatis` | 목록 (MyBatis) | MyBatis |
| GET | `/api/v1/samples/statistics/status` | 통계 | MyBatis |
| GET | `/api/v1/samples/top` | TOP N | MyBatis |

---

## 🏗️ 신규 도메인 추가 가이드

### 1. Entity 생성
```java
@Entity
@Table(name = "your_table")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class YourEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // 필드...
}
```

### 2. DTO 생성
```java
// 요청 DTO
@Getter
@NoArgsConstructor
public class YourCreateDto {
    @NotBlank
    private String name;
}

// 응답 DTO
@Getter
@Builder
public class YourResponseDto {
    private Long id;
    private String name;
    
    public static YourResponseDto from(YourEntity entity) {
        return YourResponseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }
}
```

### 3. Repository / Mapper
```java
// JPA
@Repository
public interface YourRepository extends JpaRepository<YourEntity, Long> {
}

// MyBatis (복잡한 쿼리용)
@Mapper
public interface YourMapper {
    List<YourResponseDto> findAll(@Param("search") SearchDto search);
}
```

### 4. Service
```java
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class YourService {
    private final YourRepository repository;
    
    public YourResponseDto getById(Long id) {
        return repository.findById(id)
                .map(YourResponseDto::from)
                .orElseThrow(() -> new EntityNotFoundException(YourEntity.class, id));
    }
}
```

### 5. Controller
```java
@RestController
@RequestMapping("/api/v1/yours")
@RequiredArgsConstructor
public class YourController {
    private final YourService service;
    
    @GetMapping("/{id}")
    public ApiResponse<YourResponseDto> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }
}
```

---

## 💡 N+1 문제 해결

BaseEntity 상속은 N+1 문제와 **무관**합니다.  
N+1은 연관관계 LAZY 로딩 시 발생합니다.

### 해결 방법
1. **@BatchSize**: `application.yml`에 `default_batch_fetch_size: 100` 설정 (완료됨)
2. **@EntityGraph**: 조회 시 FETCH JOIN
3. **DTO 직접 조회**: 복잡한 조회는 MyBatis 사용

---

## 📝 공통 Enum 사용

```java
// BaseEnum 구현
public enum YourEnum implements BaseEnum {
    ACTIVE("ACTIVE", "활성"),
    INACTIVE("INACTIVE", "비활성");
    
    private final String code;
    private final String description;
}

// 유틸리티 사용
YourEnum status = EnumUtils.fromCode(YourEnum.class, "ACTIVE");
```

---

## 📄 라이선스

MIT License
