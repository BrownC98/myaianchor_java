package com.example.myaianchorjava.network.response;

/**
 * 비디오 생성 요청 보낸 직후 받을 반환 객체
 */
public class CreateVideoResponse {
    private Long id;

//    PENDING	영상 생성 요청이 시스템에 접수되었으나, 아직 처리 대기 중인 상태.
//    PROCESSING	영상 생성이 시작되어 진행 중인 상태.
//    COMPLETED	영상 생성이 성공적으로 완료된 상태.
//    FAILED	영상 생성 중 오류가 발생하여 실패한 상태.
    private String status;
    private String message;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "VideoGenerationResponse{" +
                "id=" + id +
                ", status='" + status + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
