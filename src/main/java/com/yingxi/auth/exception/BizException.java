package com.yingxi.auth.exception;

/**
 * @author
 * @ClassName BizException
 * @date 2025-10-29 16:54
 */
public class BizException extends RuntimeException{
    private String code;

    public BizException(String code, String message) {
        super(message,(Throwable) null);
        this.code = code;
    }

    public BizException(String code, String message, Throwable cause) {
        super(message,cause);
        this.code = code;
    }

    private BizException(Throwable e, ErrorEnum error, String errMsg) {
        super("["+error.getDesc()+"]"+errMsg,e);
        this.code = error.getCode();
    }

    public static BizException of(String code, String message){
        return new BizException(code,message);
    }

    public static BizException of(String code, String message, Throwable cause){
        return new BizException(code,message,cause);
    }

    public static BizException init(Throwable e, ErrorEnum error, String errMsg){
        return new BizException(e,error,errMsg);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
