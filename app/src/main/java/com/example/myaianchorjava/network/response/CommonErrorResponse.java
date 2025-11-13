package com.example.myaianchorjava.network.response;

import com.squareup.moshi.Json;

/**
 * API 호출 실패 시 서버로부터 오는 공통 에러 응답 구조를 나타내는 클래스입니다.
 * {
 *   "error": {
 *     "code": "RESOURCE_NOT_FOUND",
 *     "message": "The requested video does not exist."
 *   }
 * }
 */
public class CommonErrorResponse {

    @Json(name = "error")
    private ErrorDetail error;

    public ErrorDetail getError() {
        return error;
    }

    public void setError(ErrorDetail error) {
        this.error = error;
    }

    /**
     * 에러의 상세 내용(코드, 메시지)을 담는 내부 클래스입니다.
     */
    public static class ErrorDetail {

        @Json(name = "code")
        private String code;

        @Json(name = "message")
        private String message;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
