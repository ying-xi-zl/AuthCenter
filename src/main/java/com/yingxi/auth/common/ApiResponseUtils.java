package com.yingxi.auth.common;


import com.yingxi.auth.exception.BizException;
import com.yingxi.auth.exception.ErrorEnum;

/**
 * @author
 * @ClassName ApiResponseUtils
 * @date 2025-10-29 16:41
 */
public abstract class ApiResponseUtils {

    public static <T> ApiResponse<T> success(){
        return ApiResponse.okOp();
    }

    public static <T> ApiResponse<T> success(T o){
        ApiResponse response = ApiResponse.okOp();
        response.setData(o);
        return response;
    }

    public static <T> ApiResponse<T> fail(String errorCode, String errorMsg){
        return ApiResponse.bizErrorOp(errorCode, errorMsg);
    }

    public static <T> ApiResponse<T> fail(String errorMsg){
        return ApiResponse.bizErrorOp(ErrorEnum.UNKNOWN.getCode(),errorMsg);
    }

    public static <T> ApiResponse<T> fail(ErrorEnum errorEnum){
        return new ApiResponse<>(errorEnum.getCode(),errorEnum.getDesc());
    }

    public static <T> ApiResponse<T> fail(BizException bizException){
        return ApiResponse.bizErrorOp(bizException);
    }
}
