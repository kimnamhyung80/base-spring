package com.framework.springbase.global.util;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * ================================================================
 * HTTP 요청 유틸리티
 * ================================================================
 * HTTP 요청 관련 공통 유틸리티 메서드
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Slf4j
public final class RequestUtils {

    private RequestUtils() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * 현재 HttpServletRequest 가져오기
     */
    public static HttpServletRequest getCurrentRequest() {
        ServletRequestAttributes attributes = 
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes != null ? attributes.getRequest() : null;
    }

    /**
     * 클라이언트 IP 주소 가져오기
     * (프록시/로드밸런서 환경 대응)
     */
    public static String getClientIp() {
        HttpServletRequest request = getCurrentRequest();
        return getClientIp(request);
    }

    /**
     * 클라이언트 IP 주소 가져오기
     */
    public static String getClientIp(HttpServletRequest request) {
        if (request == null) return "unknown";

        String[] headerNames = {
                "X-Forwarded-For",
                "Proxy-Client-IP",
                "WL-Proxy-Client-IP",
                "HTTP_X_FORWARDED_FOR",
                "HTTP_X_FORWARDED",
                "HTTP_X_CLUSTER_CLIENT_IP",
                "HTTP_CLIENT_IP",
                "HTTP_FORWARDED_FOR",
                "HTTP_FORWARDED",
                "HTTP_VIA",
                "REMOTE_ADDR",
                "X-Real-IP"
        };

        for (String header : headerNames) {
            String ip = request.getHeader(header);
            if (ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip)) {
                // X-Forwarded-For는 여러 IP가 콤마로 구분되어 있을 수 있음
                if (ip.contains(",")) {
                    ip = ip.split(",")[0].trim();
                }
                return ip;
            }
        }

        return request.getRemoteAddr();
    }

    /**
     * User-Agent 가져오기
     */
    public static String getUserAgent() {
        HttpServletRequest request = getCurrentRequest();
        return getUserAgent(request);
    }

    /**
     * User-Agent 가져오기
     */
    public static String getUserAgent(HttpServletRequest request) {
        if (request == null) return "unknown";
        String userAgent = request.getHeader("User-Agent");
        return userAgent != null ? userAgent : "unknown";
    }

    /**
     * Referer 가져오기
     */
    public static String getReferer() {
        HttpServletRequest request = getCurrentRequest();
        return request != null ? request.getHeader("Referer") : null;
    }

    /**
     * 요청 URI 가져오기
     */
    public static String getRequestUri() {
        HttpServletRequest request = getCurrentRequest();
        return request != null ? request.getRequestURI() : null;
    }

    /**
     * 요청 URL 전체 가져오기 (쿼리스트링 포함)
     */
    public static String getFullRequestUrl() {
        HttpServletRequest request = getCurrentRequest();
        if (request == null) return null;

        String url = request.getRequestURL().toString();
        String queryString = request.getQueryString();
        return queryString != null ? url + "?" + queryString : url;
    }

    /**
     * HTTP Method 가져오기
     */
    public static String getMethod() {
        HttpServletRequest request = getCurrentRequest();
        return request != null ? request.getMethod() : null;
    }

    /**
     * 헤더 값 가져오기
     */
    public static String getHeader(String headerName) {
        HttpServletRequest request = getCurrentRequest();
        return request != null ? request.getHeader(headerName) : null;
    }

    /**
     * Authorization 헤더에서 Bearer 토큰 추출
     */
    public static String getBearerToken() {
        HttpServletRequest request = getCurrentRequest();
        return getBearerToken(request);
    }

    /**
     * Authorization 헤더에서 Bearer 토큰 추출
     */
    public static String getBearerToken(HttpServletRequest request) {
        if (request == null) return null;

        String authorization = request.getHeader("Authorization");
        if (authorization != null && authorization.startsWith("Bearer ")) {
            return authorization.substring(7);
        }
        return null;
    }

    /**
     * AJAX 요청인지 확인
     */
    public static boolean isAjaxRequest() {
        HttpServletRequest request = getCurrentRequest();
        return isAjaxRequest(request);
    }

    /**
     * AJAX 요청인지 확인
     */
    public static boolean isAjaxRequest(HttpServletRequest request) {
        if (request == null) return false;
        return "XMLHttpRequest".equals(request.getHeader("X-Requested-With"));
    }

    /**
     * 모바일 기기에서의 요청인지 확인
     */
    public static boolean isMobileRequest() {
        String userAgent = getUserAgent().toLowerCase();
        return userAgent.contains("mobile") || 
               userAgent.contains("android") || 
               userAgent.contains("iphone") ||
               userAgent.contains("ipad");
    }

    /**
     * 브라우저 종류 가져오기
     */
    public static String getBrowserType() {
        String userAgent = getUserAgent().toLowerCase();
        
        if (userAgent.contains("edg")) {
            return "Edge";
        } else if (userAgent.contains("chrome")) {
            return "Chrome";
        } else if (userAgent.contains("safari")) {
            return "Safari";
        } else if (userAgent.contains("firefox")) {
            return "Firefox";
        } else if (userAgent.contains("opera") || userAgent.contains("opr")) {
            return "Opera";
        } else if (userAgent.contains("msie") || userAgent.contains("trident")) {
            return "Internet Explorer";
        }
        return "Unknown";
    }

    /**
     * OS 종류 가져오기
     */
    public static String getOsType() {
        String userAgent = getUserAgent().toLowerCase();
        
        if (userAgent.contains("windows")) {
            return "Windows";
        } else if (userAgent.contains("mac")) {
            return "MacOS";
        } else if (userAgent.contains("linux")) {
            return "Linux";
        } else if (userAgent.contains("android")) {
            return "Android";
        } else if (userAgent.contains("iphone") || userAgent.contains("ipad")) {
            return "iOS";
        }
        return "Unknown";
    }
}
