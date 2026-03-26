package com.hhs.IntelligenceTeaGarden.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 定义统一的通用返回类传给前端
 *
 * @param <T>
 * @author hhs
 */
@Data
public class ResponseResult<T> implements Serializable {

    private int code;

    private T data;

    private String message;

    private String description;

    public ResponseResult(int code, T data, String message, String description) {
        this.code = code;
        this.data = data;
        this.message = message;
        this.description = description;
    }

    public ResponseResult(int code, T data, String message) {
        this(code, data, message, "");
    }

    public ResponseResult(int code, T data) {
        this(code, data, "", "");
    }

    public ResponseResult(ErrorCode errorCode) {
        this(errorCode.getCode(), null, errorCode.getMessage(), errorCode.getDescription());
    }
}
