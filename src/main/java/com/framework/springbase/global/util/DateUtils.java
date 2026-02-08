package com.framework.springbase.global.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * ================================================================
 * 날짜/시간 유틸리티
 * ================================================================
 * 날짜 및 시간 관련 공통 유틸리티 메서드
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
public final class DateUtils {

    // ==================== 포맷터 상수 ====================
    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final DateTimeFormatter DATE_FORMAT_COMPACT = DateTimeFormatter.ofPattern("yyyyMMdd");
    public static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    public static final DateTimeFormatter DATETIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final DateTimeFormatter DATETIME_FORMAT_COMPACT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    public static final DateTimeFormatter DATETIME_FORMAT_ISO = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private DateUtils() {
        throw new IllegalStateException("Utility class");
    }

    // ==================== 현재 시간 ====================

    /**
     * 현재 날짜 반환
     */
    public static LocalDate today() {
        return LocalDate.now();
    }

    /**
     * 현재 시간 반환
     */
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    /**
     * 오늘 시작 시간 (00:00:00)
     */
    public static LocalDateTime startOfToday() {
        return LocalDate.now().atStartOfDay();
    }

    /**
     * 오늘 종료 시간 (23:59:59)
     */
    public static LocalDateTime endOfToday() {
        return LocalDate.now().atTime(LocalTime.MAX);
    }

    // ==================== 포맷팅 ====================

    /**
     * LocalDateTime -> String (기본 포맷: yyyy-MM-dd HH:mm:ss)
     */
    public static String format(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(DATETIME_FORMAT) : null;
    }

    /**
     * LocalDateTime -> String (커스텀 패턴)
     */
    public static String format(LocalDateTime dateTime, String pattern) {
        return dateTime != null ? dateTime.format(DateTimeFormatter.ofPattern(pattern)) : null;
    }

    /**
     * LocalDate -> String (기본 포맷: yyyy-MM-dd)
     */
    public static String format(LocalDate date) {
        return date != null ? date.format(DATE_FORMAT) : null;
    }

    /**
     * LocalDate -> String (커스텀 패턴)
     */
    public static String format(LocalDate date, String pattern) {
        return date != null ? date.format(DateTimeFormatter.ofPattern(pattern)) : null;
    }

    // ==================== 파싱 ====================

    /**
     * String -> LocalDateTime (기본 포맷: yyyy-MM-dd HH:mm:ss)
     */
    public static LocalDateTime parseDateTime(String dateTimeStr) {
        return dateTimeStr != null ? LocalDateTime.parse(dateTimeStr, DATETIME_FORMAT) : null;
    }

    /**
     * String -> LocalDateTime (커스텀 패턴)
     */
    public static LocalDateTime parseDateTime(String dateTimeStr, String pattern) {
        return dateTimeStr != null ? LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern(pattern)) : null;
    }

    /**
     * String -> LocalDate (기본 포맷: yyyy-MM-dd)
     */
    public static LocalDate parseDate(String dateStr) {
        return dateStr != null ? LocalDate.parse(dateStr, DATE_FORMAT) : null;
    }

    /**
     * String -> LocalDate (커스텀 패턴)
     */
    public static LocalDate parseDate(String dateStr, String pattern) {
        return dateStr != null ? LocalDate.parse(dateStr, DateTimeFormatter.ofPattern(pattern)) : null;
    }

    // ==================== 날짜 계산 ====================

    /**
     * 두 날짜 사이의 일수 계산
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * 두 시간 사이의 시간 계산 (시간 단위)
     */
    public static long hoursBetween(LocalDateTime startTime, LocalDateTime endTime) {
        return ChronoUnit.HOURS.between(startTime, endTime);
    }

    /**
     * 두 시간 사이의 분 계산
     */
    public static long minutesBetween(LocalDateTime startTime, LocalDateTime endTime) {
        return ChronoUnit.MINUTES.between(startTime, endTime);
    }

    /**
     * N일 전 날짜
     */
    public static LocalDate daysAgo(int days) {
        return LocalDate.now().minusDays(days);
    }

    /**
     * N일 후 날짜
     */
    public static LocalDate daysLater(int days) {
        return LocalDate.now().plusDays(days);
    }

    /**
     * N개월 전 날짜
     */
    public static LocalDate monthsAgo(int months) {
        return LocalDate.now().minusMonths(months);
    }

    /**
     * N개월 후 날짜
     */
    public static LocalDate monthsLater(int months) {
        return LocalDate.now().plusMonths(months);
    }

    // ==================== 유효성 검사 ====================

    /**
     * 날짜가 과거인지 확인
     */
    public static boolean isPast(LocalDate date) {
        return date != null && date.isBefore(LocalDate.now());
    }

    /**
     * 날짜가 미래인지 확인
     */
    public static boolean isFuture(LocalDate date) {
        return date != null && date.isAfter(LocalDate.now());
    }

    /**
     * 시간이 과거인지 확인
     */
    public static boolean isPast(LocalDateTime dateTime) {
        return dateTime != null && dateTime.isBefore(LocalDateTime.now());
    }

    /**
     * 시간이 미래인지 확인
     */
    public static boolean isFuture(LocalDateTime dateTime) {
        return dateTime != null && dateTime.isAfter(LocalDateTime.now());
    }

    /**
     * 날짜가 범위 내에 있는지 확인
     */
    public static boolean isBetween(LocalDate date, LocalDate startDate, LocalDate endDate) {
        return date != null && !date.isBefore(startDate) && !date.isAfter(endDate);
    }

    // ==================== 기간 시작/종료 ====================

    /**
     * 해당 월의 시작일
     */
    public static LocalDate startOfMonth(LocalDate date) {
        return date.withDayOfMonth(1);
    }

    /**
     * 해당 월의 마지막일
     */
    public static LocalDate endOfMonth(LocalDate date) {
        return date.withDayOfMonth(date.lengthOfMonth());
    }

    /**
     * 해당 연도의 시작일
     */
    public static LocalDate startOfYear(LocalDate date) {
        return date.withDayOfYear(1);
    }

    /**
     * 해당 연도의 마지막일
     */
    public static LocalDate endOfYear(LocalDate date) {
        return date.withDayOfYear(date.lengthOfYear());
    }

    /**
     * 해당 날짜의 시작 시간 (00:00:00)
     */
    public static LocalDateTime startOfDay(LocalDate date) {
        return date.atStartOfDay();
    }

    /**
     * 해당 날짜의 종료 시간 (23:59:59.999999999)
     */
    public static LocalDateTime endOfDay(LocalDate date) {
        return date.atTime(LocalTime.MAX);
    }
}
