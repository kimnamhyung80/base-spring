# 🚀 Spring Base Framework

> **우주최강 엔터프라이즈급 Spring Boot 기반 프레임워크**  
> Spring Batch, MSA 확장을 위한 기반 아키텍처

---

## 📋 목차

1. [개요](#개요)
2. [기술 스택](#기술-스택)
3. [프로젝트 구조](#프로젝트-구조)
4. [설정 파일 구조](#설정-파일-구조)
5. [핵심 컴포넌트](#핵심-컴포넌트)
6. [보안 아키텍처](#보안-아키텍처)
7. [API 응답 표준](#api-응답-표준)
8. [데이터베이스 설정](#데이터베이스-설정)
9. [Kubernetes 배포](#kubernetes-배포)
10. [확장 가이드](#확장-가이드)

---

## 개요

### 프레임워크 특징

| 특징 | 설명 |
|------|------|
| **JWT + OAuth2** | 이중 인증 체계 (조건부 OAuth2) |
| **JPA + MyBatis** | 듀얼 영속성 계층 |
| **통합 설정** | 단일 application.yml + 환경변수 오버라이드 |
| **K8s Ready** | ConfigMap/Secret 기반 환경 분리 |
| **보안 강화** | OWASP 보안 라이브러리 통합 |

### 버전 정보

```
Java: 17+
Spring Boot: 3.2.2
Gradle: 8.5+
```

---

## 기술 스택

### Core Dependencies

```gradle
// Spring Boot Starters
implementation 'org.springframework.boot:spring-boot-starter-web'
implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
implementation 'org.springframework.boot:spring-boot-starter-security'
implementation 'org.springframework.boot:spring-boot-starter-validation'
implementation 'org.springframework.boot:spring-boot-starter-aop'
implementation 'org.springframework.boot:spring-boot-starter-data-redis'

// OAuth2
implementation 'org.springframework.boot:spring-boot-starter-oauth2-client'
implementation 'org.springframework.boot:spring-boot-starter-oauth2-resource-server'

// MyBatis
implementation 'org.mybatis.spring.boot:mybatis-spring-boot-starter:3.0.3'

// JWT (jjwt 0.12.3)
implementation 'io.jsonwebtoken:jjwt-api:0.12.3'
runtimeOnly 'io.jsonwebtoken:jjwt-impl:0.12.3'
runtimeOnly 'io.jsonwebtoken:jjwt-jackson:0.12.3'

// Database Drivers
runtimeOnly 'org.postgresql:postgresql'
runtimeOnly 'com.h2database:h2'

// Swagger
implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.3.0'

// Lombok + MapStruct
compileOnly 'org.projectlombok:lombok'
annotationProcessor 'org.projectlombok:lombok'
implementation 'org.mapstruct:mapstruct:1.5.5.Final'
annotationProcessor 'org.mapstruct:mapstruct-processor:1.5.5.Final'

// Security Libraries (OWASP)
implementation 'com.googlecode.owasp-java-html-sanitizer:owasp-java-html-sanitizer:20240325.1'
implementation 'org.owasp.encoder:encoder:1.2.3'
implementation 'org.passay:passay:1.6.4'

// Jasypt (설정 암호화)
implementation 'com.github.ulisesbocchio:jasypt-spring-boot-starter:3.0.5'
```

---

## 프로젝트 구조

```
src/main/java/com/framework/springbase/
├── SpringbaseApplication.java          # 메인 애플리케이션
│
├── domain/                             # 도메인 계층 (비즈니스 로직)
│   ├── code/                           # 공통코드 도메인
│   │   ├── controller/
│   │   │   └── CommonCodeController.java
│   │   ├── dto/
│   │   │   ├── CommonCodeDTO.java
│   │   │   └── CommonCodeGroupDTO.java
│   │   ├── entity/
│   │   │   ├── CommonCode.java
│   │   │   └── CommonCodeGroup.java
│   │   ├── repository/
│   │   │   ├── CommonCodeRepository.java
│   │   │   └── CommonCodeGroupRepository.java
│   │   └── service/
│   │       └── CommonCodeService.java
│   │
│   ├── sample/                         # 샘플 도메인 (CRUD 예제)
│   │   ├── controller/
│   │   │   └── SampleController.java
│   │   ├── dto/
│   │   │   └── SampleDTO.java
│   │   ├── entity/
│   │   │   └── Sample.java
│   │   ├── mapper/                     # MyBatis Mapper Interface
│   │   │   └── SampleMapper.java
│   │   ├── repository/                 # JPA Repository
│   │   │   └── SampleRepository.java
│   │   └── service/
│   │       └── SampleService.java
│   │
│   └── user/                           # 사용자 도메인
│       ├── controller/
│       │   ├── AuthController.java     # 로그인/회원가입
│       │   └── UserController.java     # 사용자 관리
│       ├── dto/
│       │   ├── AuthDTO.java
│       │   └── UserDTO.java
│       ├── entity/
│       │   ├── User.java
│       │   ├── Role.java               # Enum
│       │   ├── AuthProvider.java       # Enum (LOCAL, GOOGLE, KAKAO, NAVER)
│       │   └── RefreshToken.java
│       ├── repository/
│       │   ├── UserRepository.java
│       │   └── RefreshTokenRepository.java
│       └── service/
│           ├── AuthService.java
│           └── UserService.java
│
└── global/                             # 글로벌 계층 (공통 기능)
    ├── common/                         # 공통 클래스
    │   ├── code/
    │   │   └── ResultCode.java         # API 응답 코드 Enum
    │   ├── controller/
    │   │   └── HealthController.java
    │   ├── dto/
    │   │   ├── ApiResponse.java        # 표준 API 응답
    │   │   └── PageResponse.java       # 페이징 응답
    │   ├── entity/
    │   │   └── BaseEntity.java         # 감사 필드 (createdAt, updatedAt)
    │   ├── enums/
    │   │   └── Status.java             # 공통 상태 Enum
    │   └── service/
    │       └── RedisService.java       # Redis 캐시 서비스
    │
    ├── config/                         # 설정 클래스
    │   ├── db/
    │   │   ├── JpaConfig.java
    │   │   ├── MyBatisConfig.java
    │   │   └── RedisConfig.java
    │   ├── security/
    │   │   └── SecurityConfig.java     # Spring Security 설정
    │   └── web/
    │       ├── CorsConfig.java
    │       ├── SwaggerConfig.java
    │       └── WebMvcConfig.java
    │
    ├── error/                          # 에러 처리
    │   ├── ErrorCode.java              # 에러 코드 Enum
    │   ├── GlobalExceptionHandler.java # 전역 예외 처리
    │   └── exception/
    │       ├── BusinessException.java
    │       ├── AuthenticationException.java
    │       └── ResourceNotFoundException.java
    │
    ├── security/                       # 보안 컴포넌트
    │   ├── jwt/
    │   │   ├── JwtTokenProvider.java   # JWT 생성/검증
    │   │   ├── JwtAuthenticationFilter.java
    │   │   ├── JwtAuthenticationEntryPoint.java
    │   │   └── JwtAccessDeniedHandler.java
    │   ├── oauth2/                     # OAuth2 (조건부 활성화)
    │   │   ├── CustomOAuth2UserService.java
    │   │   ├── OAuth2AuthenticationSuccessHandler.java
    │   │   ├── OAuth2AuthenticationFailureHandler.java
    │   │   ├── HttpCookieOAuth2AuthorizationRequestRepository.java
    │   │   ├── OAuth2UserInfo.java
    │   │   └── CustomUserPrincipal.java
    │   └── service/
    │       └── CustomUserDetailsService.java
    │
    └── util/                           # 유틸리티
        ├── CookieUtils.java
        ├── SecurityUtils.java
        └── StringUtils.java
```

### Resources 구조

```
src/main/resources/
├── application.yml             # 통합 설정 (H2 기본값)
├── application-oauth.yml       # OAuth2 전용 프로필
├── banner.txt                  # Spring 배너
├── logback-spring.xml          # 로깅 설정
├── mapper/                     # MyBatis XML Mapper
│   └── SampleMapper.xml
└── sql/                        # SQL 스크립트
    └── data.sql
```

---

## 설정 파일 구조

### 설정 전략

```
┌─────────────────────────────────────────────────────────────┐
│                    application.yml                          │
│  (H2 기본값 + 환경변수 오버라이드 ${VAR:default})            │
└─────────────────────────────────────────────────────────────┘
                            │
        ┌───────────────────┼───────────────────┐
        ▼                   ▼                   ▼
   [로컬 개발]          [OAuth2 테스트]      [K8s 배포]
   그대로 사용          +oauth 프로필        환경변수 주입
```

### 핵심 환경변수

| 환경변수 | 기본값 | 설명 |
|---------|--------|------|
| `DB_URL` | H2 In-Memory | 데이터베이스 URL |
| `DB_USERNAME` | sa | DB 사용자명 |
| `DB_PASSWORD` | (empty) | DB 비밀번호 |
| `DB_DRIVER` | org.h2.Driver | JDBC 드라이버 |
| `JPA_DIALECT` | H2Dialect | Hibernate Dialect |
| `JPA_DDL_AUTO` | create-drop | DDL 전략 |
| `JWT_SECRET` | (base64 key) | JWT 서명 키 |
| `JWT_ACCESS_VALIDITY` | 86400 | Access Token 유효시간(초) |
| `JWT_REFRESH_VALIDITY` | 604800 | Refresh Token 유효시간(초) |
| `REDIS_HOST` | localhost | Redis 호스트 |
| `REDIS_PORT` | 6379 | Redis 포트 |
| `SWAGGER_ENABLED` | true | Swagger 활성화 |
| `H2_CONSOLE_ENABLED` | true | H2 콘솔 활성화 |
| `LOG_LEVEL_APP` | DEBUG | 애플리케이션 로그 레벨 |

### OAuth2 활성화 (application-oauth.yml)

```yaml
# OAuth2 활성화 방법:
# 1. 환경변수: SPRING_PROFILES_ACTIVE=oauth
# 2. 명령줄: java -jar app.jar --spring.profiles.active=oauth

# 필수 환경변수 설정:
# GOOGLE_CLIENT_ID, GOOGLE_CLIENT_SECRET
# KAKAO_CLIENT_ID, KAKAO_CLIENT_SECRET
# NAVER_CLIENT_ID, NAVER_CLIENT_SECRET
```

---

## 핵심 컴포넌트

### 1. BaseEntity (감사 필드)

```java
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    @CreatedBy
    @Column(length = 100, updatable = false)
    private String createdBy;
    
    @LastModifiedBy
    @Column(length = 100)
    private String updatedBy;
}
```

### 2. ApiResponse (표준 응답)

```java
@Getter
@Builder
public class ApiResponse<T> {
    private final int status;
    private final String code;
    private final String message;
    private final T data;
    private final LocalDateTime timestamp;
    
    // 성공 응답
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
            .status(200)
            .code("SUCCESS")
            .message("요청이 성공적으로 처리되었습니다.")
            .data(data)
            .timestamp(LocalDateTime.now())
            .build();
    }
    
    // 에러 응답
    public static <T> ApiResponse<T> error(ErrorCode errorCode) {
        return ApiResponse.<T>builder()
            .status(errorCode.getStatus())
            .code(errorCode.getCode())
            .message(errorCode.getMessage())
            .timestamp(LocalDateTime.now())
            .build();
    }
}
```

### 3. ResultCode (응답 코드)

```java
public enum ResultCode {
    // 성공
    SUCCESS(200, "S001", "요청이 성공적으로 처리되었습니다."),
    CREATED(201, "S002", "리소스가 성공적으로 생성되었습니다."),
    
    // 인증/인가
    UNAUTHORIZED(401, "A001", "인증이 필요합니다."),
    FORBIDDEN(403, "A002", "접근 권한이 없습니다."),
    
    // 비즈니스 에러
    INVALID_INPUT(400, "B001", "입력값이 올바르지 않습니다."),
    RESOURCE_NOT_FOUND(404, "B002", "요청한 리소스를 찾을 수 없습니다.");
    
    private final int status;
    private final String code;
    private final String message;
}
```

### 4. GlobalExceptionHandler

```java
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException e) {
        log.error("Business Exception: {}", e.getMessage());
        return ResponseEntity
            .status(e.getErrorCode().getStatus())
            .body(ApiResponse.error(e.getErrorCode()));
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidation(
            MethodArgumentNotValidException e) {
        Map<String, String> errors = e.getBindingResult()
            .getFieldErrors()
            .stream()
            .collect(Collectors.toMap(
                FieldError::getField,
                FieldError::getDefaultMessage
            ));
        return ResponseEntity.badRequest()
            .body(ApiResponse.error(ErrorCode.INVALID_INPUT, errors));
    }
}
```

---

## 보안 아키텍처

### 인증 흐름

```
┌─────────────────────────────────────────────────────────────────┐
│                        Client Request                           │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                  JwtAuthenticationFilter                        │
│  1. Authorization 헤더에서 Bearer 토큰 추출                      │
│  2. JwtTokenProvider.validateToken() 호출                       │
│  3. SecurityContext에 Authentication 설정                       │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       SecurityConfig                            │
│  • AUTH_WHITELIST: 인증 제외 경로                               │
│  • .anyRequest().authenticated(): 그 외 인증 필요               │
└─────────────────────────────────────────────────────────────────┘
```

### JWT 토큰 구조

```java
// Access Token (86400초 = 24시간)
{
  "sub": "user@email.com",
  "userId": 1,
  "roles": ["ROLE_USER"],
  "iss": "springbase",
  "iat": 1700000000,
  "exp": 1700086400
}

// Refresh Token (604800초 = 7일)
{
  "sub": "user@email.com",
  "type": "REFRESH",
  "iss": "springbase",
  "iat": 1700000000,
  "exp": 1700604800
}
```

### SecurityConfig 주요 설정

```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    
    // 인증 제외 경로
    private static final String[] AUTH_WHITELIST = {
        "/api/v1/auth/**",          // 로그인/회원가입
        "/swagger-ui/**",           // Swagger
        "/v3/api-docs/**",
        "/h2-console/**",           // H2 Console
        "/actuator/health",         // Health Check
        "/api/v1/codes/**"          // 공통코드 (공개)
    };
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource))
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(AUTH_WHITELIST).permitAll()
                .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated())
            .addFilterBefore(jwtAuthenticationFilter, 
                UsernamePasswordAuthenticationFilter.class);
        
        // OAuth2 조건부 활성화
        if (isOAuth2Enabled()) {
            http.oauth2Login(...);
        }
        
        return http.build();
    }
}
```

### OAuth2 조건부 활성화

```java
// OAuth2 컴포넌트에 조건부 어노테이션 적용
@Service
@ConditionalOnProperty(
    prefix = "spring.security.oauth2.client.registration.google", 
    name = "client-id"
)
public class CustomOAuth2UserService extends DefaultOAuth2UserService {
    // OAuth2 client-id가 설정되어 있을 때만 빈 생성
}
```

---

## API 응답 표준

### 성공 응답

```json
{
  "status": 200,
  "code": "SUCCESS",
  "message": "요청이 성공적으로 처리되었습니다.",
  "data": {
    "id": 1,
    "title": "Sample Title"
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

### 페이징 응답

```json
{
  "status": 200,
  "code": "SUCCESS",
  "message": "요청이 성공적으로 처리되었습니다.",
  "data": {
    "content": [...],
    "page": 0,
    "size": 10,
    "totalElements": 100,
    "totalPages": 10,
    "first": true,
    "last": false
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

### 에러 응답

```json
{
  "status": 400,
  "code": "B001",
  "message": "입력값이 올바르지 않습니다.",
  "data": {
    "email": "이메일 형식이 올바르지 않습니다.",
    "password": "비밀번호는 8자 이상이어야 합니다."
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## 데이터베이스 설정

### 로컬 개발 (H2)

```yaml
# application.yml 기본값
spring:
  datasource:
    url: jdbc:h2:mem:springbase;DB_CLOSE_DELAY=-1;MODE=PostgreSQL
    username: sa
    password: 
    driver-class-name: org.h2.Driver
  h2:
    console:
      enabled: true
      path: /h2-console
  jpa:
    hibernate:
      ddl-auto: create-drop
```

**H2 Console 접속:** http://localhost:8080/api/h2-console

### PostgreSQL (운영)

```bash
# 환경변수 설정
export DB_URL=jdbc:postgresql://localhost:5432/springbase
export DB_USERNAME=postgres
export DB_PASSWORD=password
export DB_DRIVER=org.postgresql.Driver
export JPA_DIALECT=org.hibernate.dialect.PostgreSQLDialect
export JPA_DDL_AUTO=validate
export H2_CONSOLE_ENABLED=false
```

### Oracle (선택)

```gradle
// build.gradle에 드라이버 추가
runtimeOnly 'com.oracle.database.jdbc:ojdbc11:23.3.0.23.09'
```

```bash
export DB_URL=jdbc:oracle:thin:@localhost:1521:xe
export DB_DRIVER=oracle.jdbc.OracleDriver
export JPA_DIALECT=org.hibernate.dialect.OracleDialect
```

---

## Kubernetes 배포

### ConfigMap 예시

```yaml
apiVersion: v1
kind: ConfigMap
metadata:
  name: springbase-config
data:
  APP_NAME: "springbase"
  SERVER_PORT: "8080"
  DB_URL: "jdbc:postgresql://postgres-svc:5432/springbase"
  DB_DRIVER: "org.postgresql.Driver"
  JPA_DIALECT: "org.hibernate.dialect.PostgreSQLDialect"
  JPA_DDL_AUTO: "validate"
  JPA_SHOW_SQL: "false"
  REDIS_HOST: "redis-svc"
  SWAGGER_ENABLED: "false"
  H2_CONSOLE_ENABLED: "false"
  LOG_LEVEL_APP: "INFO"
  LOG_LEVEL_SQL: "WARN"
```

### Secret 예시

```yaml
apiVersion: v1
kind: Secret
metadata:
  name: springbase-secret
type: Opaque
stringData:
  DB_USERNAME: "postgres"
  DB_PASSWORD: "your-secure-password"
  REDIS_PASSWORD: "redis-password"
  JWT_SECRET: "your-256-bit-jwt-secret-key-here"
  JASYPT_PASSWORD: "your-jasypt-encryption-key"
  # OAuth2 (필요시)
  GOOGLE_CLIENT_ID: "your-google-client-id"
  GOOGLE_CLIENT_SECRET: "your-google-client-secret"
```

### Deployment 예시

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: springbase
spec:
  replicas: 2
  template:
    spec:
      containers:
      - name: springbase
        image: springbase:1.0.0
        ports:
        - containerPort: 8080
        envFrom:
        - configMapRef:
            name: springbase-config
        - secretRef:
            name: springbase-secret
        livenessProbe:
          httpGet:
            path: /api/actuator/health/liveness
            port: 8080
          initialDelaySeconds: 30
          periodSeconds: 10
        readinessProbe:
          httpGet:
            path: /api/actuator/health/readiness
            port: 8080
          initialDelaySeconds: 10
          periodSeconds: 5
```

---

## 확장 가이드

### 새 도메인 추가 순서

```
1. domain/{도메인명}/ 디렉토리 생성

2. Entity 생성 (BaseEntity 상속)
   └── entity/{Entity}.java

3. Repository 생성
   └── repository/{Entity}Repository.java (JPA)
   └── mapper/{Entity}Mapper.java (MyBatis, 선택)

4. DTO 생성
   └── dto/{Entity}DTO.java (Request, Response 분리 권장)

5. Service 생성
   └── service/{Entity}Service.java

6. Controller 생성
   └── controller/{Entity}Controller.java

7. (MyBatis 사용 시) XML Mapper 생성
   └── resources/mapper/{Entity}Mapper.xml
```

### Spring Batch 확장

```gradle
// build.gradle에 추가
implementation 'org.springframework.boot:spring-boot-starter-batch'
```

```
src/main/java/com/framework/springbase/
├── batch/
│   ├── config/
│   │   └── BatchConfig.java
│   ├── job/
│   │   └── SampleBatchJob.java
│   ├── step/
│   │   └── SampleStep.java
│   ├── reader/
│   │   └── SampleItemReader.java
│   ├── processor/
│   │   └── SampleItemProcessor.java
│   └── writer/
│       └── SampleItemWriter.java
```

### MSA 분리 가이드

```
springbase (Base Framework)
├── springbase-core           # 공통 모듈
│   ├── global/common/
│   ├── global/error/
│   └── global/util/
│
├── springbase-user-service   # 사용자 서비스
│   └── domain/user/
│
├── springbase-order-service  # 주문 서비스
│   └── domain/order/
│
└── springbase-gateway        # API Gateway
    └── (Spring Cloud Gateway)
```

---

## 실행 방법

### 로컬 개발

```bash
# 1. 프로젝트 클론
git clone <repository-url>
cd springbase

# 2. 빌드
./gradlew build -x test

# 3. 실행 (H2, OAuth2 비활성화)
./gradlew bootRun
```

### 접속 URL

| 항목 | URL | 설명 |
|------|-----|------|
| Health | http://localhost:8080/api/actuator/health | 헬스체크 |
| Swagger | http://localhost:8080/api/swagger-ui.html | API 문서 |
| H2 Console | http://localhost:8080/api/h2-console | DB 콘솔 |

> **H2 Console 접속 정보:**
> - JDBC URL: `jdbc:h2:mem:springbase`
> - User Name: `sa`
> - Password: (비워두기)

### OAuth2 테스트

```bash
# OAuth2 환경변수 설정 후
export SPRING_PROFILES_ACTIVE=oauth
export GOOGLE_CLIENT_ID=your-client-id
export GOOGLE_CLIENT_SECRET=your-client-secret
./gradlew bootRun
```

### Docker 빌드

```bash
# Dockerfile
FROM eclipse-temurin:17-jre-alpine
COPY build/libs/springbase-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]

# 빌드 & 실행
docker build -t springbase:1.0.0 .
docker run -p 8080:8080 -e DB_URL=jdbc:h2:mem:test springbase:1.0.0
```

---

## 주요 엔드포인트

| Method | Endpoint | 설명 | 인증 |
|--------|----------|------|------|
| POST | `/api/v1/auth/signup` | 회원가입 | ❌ |
| POST | `/api/v1/auth/login` | 로그인 | ❌ |
| POST | `/api/v1/auth/refresh` | 토큰 갱신 | ❌ |
| GET | `/api/v1/users/me` | 내 정보 조회 | ✅ |
| GET | `/api/v1/codes/{groupCode}` | 공통코드 조회 | ❌ |
| GET | `/api/v1/samples` | 샘플 목록 | ✅ |
| POST | `/api/v1/samples` | 샘플 생성 | ✅ |
| GET | `/api/actuator/health` | 헬스체크 | ❌ |
| GET | `/api/swagger-ui.html` | Swagger UI | ❌ |

---

## 라이선스

MIT License

---

## 변경 이력

| 버전 | 날짜 | 내용 |
|------|------|------|
| 1.0.0 | 2026-02-06 | 초기 버전 |
| - | - | JWT + OAuth2 조건부 인증 |
| - | - | JPA + MyBatis 듀얼 영속성 |
| - | - | 통합 설정 파일 구조 |
| - | - | Kubernetes 배포 지원 |
