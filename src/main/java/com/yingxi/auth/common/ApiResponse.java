package com.yingxi.auth.common;

import com.yingxi.auth.exception.BizException;
import lombok.Data;

/**
 * @author
 * @ClassName ApiResponse
 * @date 2025-10-29 16:42
 */
@Data
public class ApiResponse<T> {
    private boolean success;
    private String errorCode;

    private String errorMsg;

    private T data;

//    private String traceId= TracerContextUtil.getTraceId();

    public ApiResponse(T object) {
        this.success = true;
        this.data = object;
    }

    public ApiResponse(String errorCode, String errorMsg) {
        this.success = false;
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }

    public static <T> ApiResponse<T> of(T object) {
        return new ApiResponse<T>(object);
    }

    public static <T> ApiResponse<T> okOp() {
        return new ApiResponse<T>(null);
    }

    public static <T> ApiResponse<T> bizErrorOp(String errorCode, String errorMsg) {
        return new ApiResponse<T>(errorCode, errorMsg);
    }

    public static <T> ApiResponse<T> bizErrorOp(BizException e) {
        return new ApiResponse<T>(e.getCode(), e.getMessage());
    }

    public static <T> ApiResponse<T> unKnownErrorOp(String errorCode, String errorMsg) {
        return new ApiResponse<T>("UNKOWN", errorMsg);
    }
}
