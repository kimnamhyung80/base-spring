package com.framework.springbase.global.util;

import org.springframework.util.StringUtils;

import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.util.regex.Pattern;

/**
 * ================================================================
 * 문자열 유틸리티
 * ================================================================
 * 문자열 관련 공통 유틸리티 메서드
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
public final class StringUtil {

    // 정규식 패턴
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "^01[016789]-?\\d{3,4}-?\\d{4}$");
    private static final Pattern NUMBER_PATTERN = Pattern.compile("^[0-9]+$");
    private static final Pattern ALPHA_PATTERN = Pattern.compile("^[a-zA-Z]+$");
    private static final Pattern ALPHANUMERIC_PATTERN = Pattern.compile("^[a-zA-Z0-9]+$");

    // 랜덤 문자열 생성용
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final String NUMBERS = "0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    private StringUtil() {
        throw new IllegalStateException("Utility class");
    }

    // ==================== 빈 값 체크 ====================

    /**
     * 문자열이 비어있는지 확인 (null 또는 빈 문자열)
     */
    public static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    /**
     * 문자열이 비어있지 않은지 확인
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * 문자열이 공백인지 확인 (null, 빈 문자열, 공백만 있는 경우)
     */
    public static boolean isBlank(String str) {
        return !StringUtils.hasText(str);
    }

    /**
     * 문자열이 공백이 아닌지 확인
     */
    public static boolean isNotBlank(String str) {
        return StringUtils.hasText(str);
    }

    // ==================== 유효성 검사 ====================

    /**
     * 이메일 유효성 검사
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * 전화번호 유효성 검사 (한국 휴대폰)
     */
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * 숫자만 포함하는지 확인
     */
    public static boolean isNumeric(String str) {
        return str != null && NUMBER_PATTERN.matcher(str).matches();
    }

    /**
     * 알파벳만 포함하는지 확인
     */
    public static boolean isAlpha(String str) {
        return str != null && ALPHA_PATTERN.matcher(str).matches();
    }

    /**
     * 알파벳과 숫자만 포함하는지 확인
     */
    public static boolean isAlphanumeric(String str) {
        return str != null && ALPHANUMERIC_PATTERN.matcher(str).matches();
    }

    // ==================== 문자열 변환 ====================

    /**
     * null을 빈 문자열로 변환
     */
    public static String nvl(String str) {
        return str == null ? "" : str;
    }

    /**
     * null을 기본값으로 변환
     */
    public static String nvl(String str, String defaultValue) {
        return str == null ? defaultValue : str;
    }

    /**
     * camelCase -> snake_case
     */
    public static String toSnakeCase(String camelCase) {
        if (camelCase == null) return null;
        return camelCase.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }

    /**
     * snake_case -> camelCase
     */
    public static String toCamelCase(String snakeCase) {
        if (snakeCase == null) return null;
        StringBuilder result = new StringBuilder();
        boolean nextUpper = false;
        for (char c : snakeCase.toCharArray()) {
            if (c == '_') {
                nextUpper = true;
            } else {
                result.append(nextUpper ? Character.toUpperCase(c) : c);
                nextUpper = false;
            }
        }
        return result.toString();
    }

    /**
     * 첫 글자 대문자
     */
    public static String capitalize(String str) {
        if (isEmpty(str)) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    /**
     * 첫 글자 소문자
     */
    public static String uncapitalize(String str) {
        if (isEmpty(str)) return str;
        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }

    // ==================== 마스킹 ====================

    /**
     * 이메일 마스킹 (예: te***@example.com)
     */
    public static String maskEmail(String email) {
        if (!isValidEmail(email)) return email;
        int atIndex = email.indexOf('@');
        if (atIndex <= 2) {
            return "*".repeat(atIndex) + email.substring(atIndex);
        }
        return email.substring(0, 2) + "*".repeat(atIndex - 2) + email.substring(atIndex);
    }

    /**
     * 전화번호 마스킹 (예: 010-****-1234)
     */
    public static String maskPhone(String phone) {
        if (isEmpty(phone)) return phone;
        String cleanPhone = phone.replaceAll("-", "");
        if (cleanPhone.length() == 11) {
            return cleanPhone.substring(0, 3) + "-****-" + cleanPhone.substring(7);
        } else if (cleanPhone.length() == 10) {
            return cleanPhone.substring(0, 3) + "-***-" + cleanPhone.substring(6);
        }
        return phone;
    }

    /**
     * 이름 마스킹 (예: 홍*동)
     */
    public static String maskName(String name) {
        if (isEmpty(name)) return name;
        int length = name.length();
        if (length == 2) {
            return name.charAt(0) + "*";
        } else if (length >= 3) {
            return name.charAt(0) + "*".repeat(length - 2) + name.charAt(length - 1);
        }
        return name;
    }

    // ==================== 랜덤 문자열 ====================

    /**
     * 랜덤 문자열 생성 (알파벳 + 숫자)
     */
    public static String randomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
        }
        return sb.toString();
    }

    /**
     * 랜덤 숫자 문자열 생성
     */
    public static String randomNumeric(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(NUMBERS.charAt(RANDOM.nextInt(NUMBERS.length())));
        }
        return sb.toString();
    }

    // ==================== 포맷팅 ====================

    /**
     * 숫자에 천 단위 콤마 추가
     */
    public static String formatNumber(long number) {
        return new DecimalFormat("#,###").format(number);
    }

    /**
     * 숫자에 천 단위 콤마 추가 (소수점 포함)
     */
    public static String formatNumber(double number, int decimalPlaces) {
        String pattern = "#,###." + "0".repeat(decimalPlaces);
        return new DecimalFormat(pattern).format(number);
    }

    /**
     * 전화번호 포맷팅 (하이픈 추가)
     */
    public static String formatPhone(String phone) {
        if (isEmpty(phone)) return phone;
        String cleanPhone = phone.replaceAll("[^0-9]", "");
        if (cleanPhone.length() == 11) {
            return cleanPhone.replaceFirst("(\\d{3})(\\d{4})(\\d{4})", "$1-$2-$3");
        } else if (cleanPhone.length() == 10) {
            return cleanPhone.replaceFirst("(\\d{3})(\\d{3})(\\d{4})", "$1-$2-$3");
        }
        return phone;
    }

    // ==================== 자르기 ====================

    /**
     * 문자열을 최대 길이로 자르기
     */
    public static String truncate(String str, int maxLength) {
        if (isEmpty(str) || str.length() <= maxLength) return str;
        return str.substring(0, maxLength);
    }

    /**
     * 문자열을 최대 길이로 자르고 말줄임표 추가
     */
    public static String truncateWithEllipsis(String str, int maxLength) {
        if (isEmpty(str) || str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }

    // ==================== 패딩 ====================

    /**
     * 왼쪽 패딩
     */
    public static String leftPad(String str, int size, char padChar) {
        if (str == null) str = "";
        int padLength = size - str.length();
        if (padLength <= 0) return str;
        return String.valueOf(padChar).repeat(padLength) + str;
    }

    /**
     * 오른쪽 패딩
     */
    public static String rightPad(String str, int size, char padChar) {
        if (str == null) str = "";
        int padLength = size - str.length();
        if (padLength <= 0) return str;
        return str + String.valueOf(padChar).repeat(padLength);
    }

    /**
     * 숫자 앞에 0 채우기
     */
    public static String zeroFill(int number, int length) {
        return leftPad(String.valueOf(number), length, '0');
    }
}
