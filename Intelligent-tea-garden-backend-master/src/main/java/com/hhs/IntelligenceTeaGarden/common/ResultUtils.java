package com.hhs.IntelligenceTeaGarden.common;

/**
 * 定义返回工具类
 *
 * @author hhs
 */
public class ResultUtils {

    /**
     * 成功
     * @param data
     * @param <T>
     * @return
     */
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(0, data, "ok");
    }

    /**
     * 失败
     *
     * @param errorCode
     * @return
     */
    public static ResponseResult error(ErrorCode errorCode) {
        return new ResponseResult<>(errorCode);
    }

    /**
     * 失败
     *
     * @param code
     * @param message
     * @param description
     * @return
     */
    public static ResponseResult error(int code, String message, String description) {
        return new ResponseResult(code, null, message, description);
    }

    /**
     * 失败
     *
     * @param errorCode
     * @return
     */
    public static ResponseResult error(ErrorCode errorCode, String message, String description) {
        return new ResponseResult(errorCode.getCode(), null, message, description);
    }

    /**
     * 失败
     *
     * @param errorCode
     * @return
     */
    public static ResponseResult error(ErrorCode errorCode, String description) {
        return new ResponseResult(errorCode.getCode(), errorCode.getMessage(), description);
    }
}
