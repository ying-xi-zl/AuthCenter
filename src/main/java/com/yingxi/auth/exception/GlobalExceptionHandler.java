package com.yingxi.auth.exception;

import com.yingxi.auth.common.ApiResponse;
import com.yingxi.auth.common.ApiResponseUtils;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Hidden
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BizException.class)
    public ApiResponse<?> businessExceptionHandler(BizException e) {
        log.error("BizException", e);
        return ApiResponseUtils.fail(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(RuntimeException.class)
    public ApiResponse<?> runtimeExceptionHandler(RuntimeException e) {
        log.error("BizException", e);
        return ApiResponseUtils.fail(ErrorEnum.SERVER_ERROR.getDesc());
    }
}
