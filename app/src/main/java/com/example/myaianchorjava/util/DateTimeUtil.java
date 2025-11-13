package com.example.myaianchorjava.util;

import java.time.*;

/**
 * Instant를 현재 시간대의 개별 숫자로 변환하는 유틸리티 클래스
 */
public class DateTimeUtil {

    /**
     * Instant를 현재 시간대의 LocalDateTime으로 변환
     */
    private static LocalDateTime toLocalDateTime(Instant instant) {
        return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
    }

    /**
     * 년도 (예: 2025)
     */
    public static int getYear(Instant instant) {
        return toLocalDateTime(instant).getYear();
    }

    /**
     * 월 (1~12)
     * @param instant UTC Instant
     * @param zeroPadding true면 2자리로 패딩 (예: "01", "12"), false면 그대로 (예: "1", "12")
     */
    public static String getMonth(Instant instant, boolean zeroPadding) {
        int month = toLocalDateTime(instant).getMonthValue();
        return zeroPadding ? String.format("%02d", month) : String.valueOf(month);
    }

    /**
     * 일 (1~31)
     * @param instant UTC Instant
     * @param zeroPadding true면 2자리로 패딩 (예: "01", "31"), false면 그대로 (예: "1", "31")
     */
    public static String getDay(Instant instant, boolean zeroPadding) {
        int day = toLocalDateTime(instant).getDayOfMonth();
        return zeroPadding ? String.format("%02d", day) : String.valueOf(day);
    }

    /**
     * 시 (0~23, 24시간제)
     * @param instant UTC Instant
     * @param zeroPadding true면 2자리로 패딩 (예: "09", "23"), false면 그대로 (예: "9", "23")
     */
    public static String getHour(Instant instant, boolean zeroPadding) {
        int hour = toLocalDateTime(instant).getHour();
        return zeroPadding ? String.format("%02d", hour) : String.valueOf(hour);
    }

    /**
     * 분 (0~59)
     * @param instant UTC Instant
     * @param zeroPadding true면 2자리로 패딩 (예: "05", "59"), false면 그대로 (예: "5", "59")
     */
    public static String getMinute(Instant instant, boolean zeroPadding) {
        int minute = toLocalDateTime(instant).getMinute();
        return zeroPadding ? String.format("%02d", minute) : String.valueOf(minute);
    }

    /**
     * 초 (0~59)
     * @param instant UTC Instant
     * @param zeroPadding true면 2자리로 패딩 (예: "08", "59"), false면 그대로 (예: "8", "59")
     */
    public static String getSecond(Instant instant, boolean zeroPadding) {
        int second = toLocalDateTime(instant).getSecond();
        return zeroPadding ? String.format("%02d", second) : String.valueOf(second);
    }
}
