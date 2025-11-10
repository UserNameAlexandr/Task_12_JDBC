package org.example.task_12_spring_data_jdbc.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ErrorResponse {

    private String message;
    private Integer code;
    private String detail;

    public ErrorResponse(String message) {
        this.message = message;
    }

    public ErrorResponse(String message, Integer code) {
        this.message = message;
        this.code = code;
    }

    public ErrorResponse(String message, Integer code, String detail) {
        this.message = message;
        this.code = code;
        this.detail = detail;
    }
}
