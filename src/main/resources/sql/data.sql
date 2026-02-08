-- ================================================================
-- Spring Base Framework - Initial Data
-- ================================================================
-- 초기 데이터 (공통 코드, 테스트 사용자 등)
--
-- @author Framework Team
-- @since 1.0.0
-- ================================================================

-- ==================== 관리자 계정 ====================
-- 비밀번호: Admin123! (BCrypt 암호화)
INSERT INTO users (email, username, password, name, provider, status, created_by, updated_by)
VALUES ('admin@framework.com', 'admin', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/X4L.oJxZy4Jz5VR5O', 
        '관리자', 'LOCAL', 'ACTIVE', 'system', 'system')
ON CONFLICT (email) DO NOTHING;

-- 관리자 역할 부여
INSERT INTO user_roles (user_id, role)
SELECT user_id, 'ROLE_ADMIN' FROM users WHERE email = 'admin@framework.com'
ON CONFLICT (user_id, role) DO NOTHING;

INSERT INTO user_roles (user_id, role)
SELECT user_id, 'ROLE_USER' FROM users WHERE email = 'admin@framework.com'
ON CONFLICT (user_id, role) DO NOTHING;

-- ==================== 공통 코드 그룹 ====================

-- 사용자 상태
INSERT INTO common_code_groups (group_code, group_name, description, sort_order, created_by, updated_by)
VALUES ('USER_STATUS', '사용자 상태', '사용자 계정 상태 코드', 1, 'system', 'system')
ON CONFLICT (group_code) DO NOTHING;

-- 게시물 상태
INSERT INTO common_code_groups (group_code, group_name, description, sort_order, created_by, updated_by)
VALUES ('POST_STATUS', '게시물 상태', '게시물/샘플 상태 코드', 2, 'system', 'system')
ON CONFLICT (group_code) DO NOTHING;

-- 인증 제공자
INSERT INTO common_code_groups (group_code, group_name, description, sort_order, created_by, updated_by)
VALUES ('AUTH_PROVIDER', '인증 제공자', 'OAuth2 인증 제공자', 3, 'system', 'system')
ON CONFLICT (group_code) DO NOTHING;

-- 사용 여부
INSERT INTO common_code_groups (group_code, group_name, description, sort_order, created_by, updated_by)
VALUES ('USE_YN', '사용 여부', '공통 사용 여부', 10, 'system', 'system')
ON CONFLICT (group_code) DO NOTHING;

-- 성별
INSERT INTO common_code_groups (group_code, group_name, description, sort_order, created_by, updated_by)
VALUES ('GENDER', '성별', '성별 코드', 11, 'system', 'system')
ON CONFLICT (group_code) DO NOTHING;

-- 카테고리 (샘플)
INSERT INTO common_code_groups (group_code, group_name, description, sort_order, created_by, updated_by)
VALUES ('CATEGORY', '카테고리', '게시물/샘플 카테고리', 20, 'system', 'system')
ON CONFLICT (group_code) DO NOTHING;

-- ==================== 공통 코드 ====================

-- 사용자 상태 코드
INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'ACTIVE', '활성', 'ACTIVE', 1, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'USER_STATUS'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'INACTIVE', '비활성', 'INACTIVE', 2, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'USER_STATUS'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'SUSPENDED', '정지', 'SUSPENDED', 3, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'USER_STATUS'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'WITHDRAWN', '탈퇴', 'WITHDRAWN', 4, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'USER_STATUS'
ON CONFLICT (group_id, code) DO NOTHING;

-- 게시물 상태 코드
INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'DRAFT', '임시저장', 'DRAFT', 1, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'POST_STATUS'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'PUBLISHED', '게시됨', 'PUBLISHED', 2, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'POST_STATUS'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'ARCHIVED', '보관됨', 'ARCHIVED', 3, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'POST_STATUS'
ON CONFLICT (group_id, code) DO NOTHING;

-- 인증 제공자 코드
INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'LOCAL', '로컬', 'LOCAL', 1, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'AUTH_PROVIDER'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'GOOGLE', '구글', 'GOOGLE', 2, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'AUTH_PROVIDER'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'KAKAO', '카카오', 'KAKAO', 3, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'AUTH_PROVIDER'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'NAVER', '네이버', 'NAVER', 4, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'AUTH_PROVIDER'
ON CONFLICT (group_id, code) DO NOTHING;

-- 사용 여부 코드
INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'Y', '사용', 'Y', 1, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'USE_YN'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'N', '미사용', 'N', 2, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'USE_YN'
ON CONFLICT (group_id, code) DO NOTHING;

-- 성별 코드
INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'M', '남성', 'M', 1, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'GENDER'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'F', '여성', 'F', 2, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'GENDER'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, sort_order, created_by, updated_by)
SELECT g.group_id, 'U', '기타', 'U', 3, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'GENDER'
ON CONFLICT (group_id, code) DO NOTHING;

-- 카테고리 코드
INSERT INTO common_codes (group_id, code, code_name, code_value, description, sort_order, created_by, updated_by)
SELECT g.group_id, 'TECH', '기술', 'TECH', '기술 관련 카테고리', 1, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'CATEGORY'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, description, sort_order, created_by, updated_by)
SELECT g.group_id, 'LIFE', '생활', 'LIFE', '생활 관련 카테고리', 2, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'CATEGORY'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, description, sort_order, created_by, updated_by)
SELECT g.group_id, 'HOBBY', '취미', 'HOBBY', '취미 관련 카테고리', 3, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'CATEGORY'
ON CONFLICT (group_id, code) DO NOTHING;

INSERT INTO common_codes (group_id, code, code_name, code_value, description, sort_order, created_by, updated_by)
SELECT g.group_id, 'ETC', '기타', 'ETC', '기타 카테고리', 99, 'system', 'system'
FROM common_code_groups g WHERE g.group_code = 'CATEGORY'
ON CONFLICT (group_id, code) DO NOTHING;

-- ==================== 샘플 데이터 ====================

-- 샘플 게시물
INSERT INTO samples (title, content, author, status, view_count, created_by, updated_by)
VALUES 
('Spring Boot 시작하기', 'Spring Boot 프레임워크에 대한 소개와 시작 방법입니다.', 'admin', 'PUBLISHED', 100, 'system', 'system'),
('JPA vs MyBatis', 'JPA와 MyBatis의 차이점과 각각의 장단점을 비교합니다.', 'admin', 'PUBLISHED', 250, 'system', 'system'),
('JWT 인증 구현', 'Spring Security와 JWT를 이용한 인증 시스템 구현 방법', 'admin', 'PUBLISHED', 180, 'system', 'system'),
('Redis 캐싱 전략', 'Spring Boot에서 Redis를 활용한 효과적인 캐싱 전략', 'admin', 'DRAFT', 50, 'system', 'system'),
('OAuth2 소셜 로그인', 'Google, Kakao, Naver OAuth2 연동 방법', 'admin', 'PUBLISHED', 320, 'system', 'system');
