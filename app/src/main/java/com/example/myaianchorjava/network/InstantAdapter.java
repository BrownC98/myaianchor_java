package com.example.myaianchorjava.network;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;

import java.time.Instant;
import java.time.format.DateTimeParseException;

/**
 * Moshi용 Instant 어댑터
 * ISO 8601 형식의 날짜 문자열을 Instant로 변환
 */
public class InstantAdapter {

    /**
     * JSON 문자열을 Instant로 변환
     * "2025-11-11T13:35:00.457257" 형식 지원
     */
    @FromJson
    public Instant fromJson(String json) {
        if (json == null || json.isEmpty()) {
            return null;
        }

        try {
            // ISO 8601 형식 파싱
            // "2025-11-11T13:35:00.457257"을 자동으로 UTC로 해석
            // Z가 없어도 Instant.parse()는 로컬 타임으로 취급하지 않으므로
            // 명시적으로 Z를 추가
            if (!json.endsWith("Z") && !json.contains("+") && !json.contains("Z")) {
                json = json + "Z";
            }
            return Instant.parse(json);
        } catch (DateTimeParseException e) {
            // 파싱 실패 시 null 반환 또는 예외 던지기
            throw new RuntimeException("Invalid date format: " + json, e);
        }
    }

    /**
     * Instant를 JSON 문자열로 변환
     */
    @ToJson
    public String toJson(Instant instant) {
        if (instant == null) {
            return null;
        }
        return instant.toString();  // ISO 8601 형식으로 자동 변환
    }
}