package com.framework.springbase.global.util;

import org.apache.commons.text.StringEscapeUtils;
import org.owasp.encoder.Encode;
import org.owasp.html.PolicyFactory;
import org.owasp.html.Sanitizers;

/**
 * 보안 관련 유틸리티 클래스
 * XSS 방지, HTML Sanitize, 입력값 검증 등
 *
 * @author Framework
 * @since 1.0.0
 */
public final class SecurityUtils {

    private SecurityUtils() {
        throw new IllegalStateException("Utility class");
    }

    // OWASP HTML Sanitizer 정책
    private static final PolicyFactory BASIC_POLICY = Sanitizers.FORMATTING
            .and(Sanitizers.LINKS)
            .and(Sanitizers.BLOCKS)
            .and(Sanitizers.TABLES);

    private static final PolicyFactory STRICT_POLICY = Sanitizers.FORMATTING;

    // ==================== XSS 방지 ====================

    /**
     * HTML 태그 제거 (가장 엄격)
     * 모든 HTML 태그를 완전히 제거
     */
    public static String stripHtml(String input) {
        if (input == null) {
            return null;
        }
        return input.replaceAll("<[^>]*>", "");
    }

    /**
     * HTML Sanitize - 기본 포맷팅만 허용
     * 링크, 테이블, 기본 서식(bold, italic) 허용
     */
    public static String sanitizeHtml(String input) {
        if (input == null) {
            return null;
        }
        return BASIC_POLICY.sanitize(input);
    }

    /**
     * HTML Sanitize - 엄격 (기본 서식만 허용)
     */
    public static String sanitizeHtmlStrict(String input) {
        if (input == null) {
            return null;
        }
        return STRICT_POLICY.sanitize(input);
    }

    // ==================== 출력 인코딩 (OWASP Encoder) ====================

    /**
     * HTML 컨텍스트용 인코딩
     * < > & " ' 등을 HTML 엔티티로 변환
     */
    public static String encodeForHtml(String input) {
        if (input == null) {
            return null;
        }
        return Encode.forHtml(input);
    }

    /**
     * HTML 속성용 인코딩
     */
    public static String encodeForHtmlAttribute(String input) {
        if (input == null) {
            return null;
        }
        return Encode.forHtmlAttribute(input);
    }

    /**
     * JavaScript용 인코딩
     */
    public static String encodeForJavaScript(String input) {
        if (input == null) {
            return null;
        }
        return Encode.forJavaScript(input);
    }

    /**
     * URL 파라미터용 인코딩
     */
    public static String encodeForUrl(String input) {
        if (input == null) {
            return null;
        }
        return Encode.forUriComponent(input);
    }

    /**
     * CSS용 인코딩
     */
    public static String encodeForCss(String input) {
        if (input == null) {
            return null;
        }
        return Encode.forCssString(input);
    }

    // ==================== SQL Injection 방지 ====================

    /**
     * SQL 특수문자 이스케이프
     * 주의: PreparedStatement 사용이 더 안전함
     */
    public static String escapeSql(String input) {
        if (input == null) {
            return null;
        }
        return input.replace("'", "''")
                    .replace("\\", "\\\\")
                    .replace("\"", "\\\"");
    }

    // ==================== 일반 이스케이프 ====================

    /**
     * Java 문자열 이스케이프
     */
    public static String escapeJava(String input) {
        if (input == null) {
            return null;
        }
        return StringEscapeUtils.escapeJava(input);
    }

    /**
     * JSON 이스케이프
     */
    public static String escapeJson(String input) {
        if (input == null) {
            return null;
        }
        return StringEscapeUtils.escapeJson(input);
    }

    /**
     * XML 이스케이프
     */
    public static String escapeXml(String input) {
        if (input == null) {
            return null;
        }
        return StringEscapeUtils.escapeXml11(input);
    }

    // ==================== 위험 패턴 검사 ====================

    /**
     * SQL Injection 패턴 검사
     */
    public static boolean containsSqlInjectionPattern(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        String lowerInput = input.toLowerCase();
        String[] patterns = {
            "select ", "insert ", "update ", "delete ",
            "drop ", "truncate ", "alter ", "create ",
            "union ", "exec ", "execute ", "--", "/*", "*/"
        };
        for (String pattern : patterns) {
            if (lowerInput.contains(pattern)) {
                return true;
            }
        }
        return false;
    }

    /**
     * XSS 패턴 검사
     */
    public static boolean containsXssPattern(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        String lowerInput = input.toLowerCase();
        String[] patterns = {
            "<script", "javascript:", "onerror=", "onload=",
            "onclick=", "onmouseover=", "onfocus=", "onblur=",
            "eval(", "expression(", "vbscript:", "data:"
        };
        for (String pattern : patterns) {
            if (lowerInput.contains(pattern)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 경로 조작(Path Traversal) 패턴 검사
     */
    public static boolean containsPathTraversalPattern(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        return input.contains("..") || input.contains("./") || input.contains(".\\");
    }
}
