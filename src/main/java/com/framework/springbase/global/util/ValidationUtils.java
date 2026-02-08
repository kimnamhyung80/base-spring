package com.framework.springbase.global.util;

import org.apache.commons.validator.routines.EmailValidator;
import org.apache.commons.validator.routines.UrlValidator;
import org.passay.*;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/**
 * 입력값 검증 유틸리티
 * 이메일, URL, 비밀번호 정책 등 검증
 *
 * @author Framework
 * @since 1.0.0
 */
public final class ValidationUtils {

    private ValidationUtils() {
        throw new IllegalStateException("Utility class");
    }

    // 정규식 패턴
    private static final Pattern PHONE_PATTERN = Pattern.compile("^01[0-9]-?\\d{3,4}-?\\d{4}$");
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9_]{3,20}$");
    private static final Pattern ALPHANUMERIC_PATTERN = Pattern.compile("^[a-zA-Z0-9]+$");

    // ==================== 이메일 검증 ====================

    /**
     * 이메일 형식 검증
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return EmailValidator.getInstance().isValid(email);
    }

    // ==================== URL 검증 ====================

    /**
     * URL 형식 검증 (http, https)
     */
    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String[] schemes = {"http", "https"};
        UrlValidator urlValidator = new UrlValidator(schemes);
        return urlValidator.isValid(url);
    }

    /**
     * 안전한 URL 검증 (https만)
     */
    public static boolean isValidSecureUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String[] schemes = {"https"};
        UrlValidator urlValidator = new UrlValidator(schemes);
        return urlValidator.isValid(url);
    }

    // ==================== 전화번호 검증 ====================

    /**
     * 한국 휴대폰 번호 검증
     */
    public static boolean isValidPhoneNumber(String phone) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    // ==================== 사용자명 검증 ====================

    /**
     * 사용자명 검증 (영문, 숫자, 밑줄, 3-20자)
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        return USERNAME_PATTERN.matcher(username).matches();
    }

    // ==================== 비밀번호 정책 검증 (Passay) ====================

    /**
     * 비밀번호 강도 검증
     * - 최소 8자, 최대 128자
     * - 대문자 1자 이상
     * - 소문자 1자 이상
     * - 숫자 1자 이상
     * - 특수문자 1자 이상
     * - 공백 불가
     */
    public static PasswordValidationResult validatePassword(String password) {
        if (password == null) {
            return new PasswordValidationResult(false, List.of("비밀번호를 입력해주세요."));
        }

        PasswordValidator validator = new PasswordValidator(Arrays.asList(
            // 길이: 8-128자
            new LengthRule(8, 128),
            // 대문자 1자 이상
            new CharacterRule(EnglishCharacterData.UpperCase, 1),
            // 소문자 1자 이상
            new CharacterRule(EnglishCharacterData.LowerCase, 1),
            // 숫자 1자 이상
            new CharacterRule(EnglishCharacterData.Digit, 1),
            // 특수문자 1자 이상
            new CharacterRule(EnglishCharacterData.Special, 1),
            // 공백 불가
            new WhitespaceRule()
        ));

        RuleResult result = validator.validate(new PasswordData(password));

        if (result.isValid()) {
            return new PasswordValidationResult(true, List.of());
        } else {
            List<String> messages = validator.getMessages(result).stream()
                .map(ValidationUtils::translatePasswordMessage)
                .toList();
            return new PasswordValidationResult(false, messages);
        }
    }

    /**
     * 비밀번호 검증 결과
     */
    public record PasswordValidationResult(boolean valid, List<String> messages) {
        public String getFirstMessage() {
            return messages.isEmpty() ? "" : messages.get(0);
        }
    }

    /**
     * Passay 메시지 한글 번역
     */
    private static String translatePasswordMessage(String message) {
        if (message.contains("Password must be")) {
            if (message.contains("or more characters")) {
                return "비밀번호는 8자 이상이어야 합니다.";
            }
            if (message.contains("or fewer characters")) {
                return "비밀번호는 128자 이하여야 합니다.";
            }
        }
        if (message.contains("uppercase")) {
            return "대문자를 1자 이상 포함해야 합니다.";
        }
        if (message.contains("lowercase")) {
            return "소문자를 1자 이상 포함해야 합니다.";
        }
        if (message.contains("digit")) {
            return "숫자를 1자 이상 포함해야 합니다.";
        }
        if (message.contains("special")) {
            return "특수문자를 1자 이상 포함해야 합니다.";
        }
        if (message.contains("whitespace")) {
            return "공백은 사용할 수 없습니다.";
        }
        return message;
    }

    // ==================== 기타 검증 ====================

    /**
     * 영문+숫자만 허용
     */
    public static boolean isAlphanumeric(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        return ALPHANUMERIC_PATTERN.matcher(input).matches();
    }

    /**
     * 숫자만 포함하는지 검사
     */
    public static boolean isNumeric(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        return input.chars().allMatch(Character::isDigit);
    }

    /**
     * 문자열 길이 검증
     */
    public static boolean isLengthBetween(String input, int min, int max) {
        if (input == null) {
            return min <= 0;
        }
        int length = input.length();
        return length >= min && length <= max;
    }

    /**
     * null 또는 빈 문자열 검사
     */
    public static boolean isNullOrEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    /**
     * null 또는 빈 문자열이 아닌지 검사
     */
    public static boolean isNotNullOrEmpty(String input) {
        return !isNullOrEmpty(input);
    }
}
