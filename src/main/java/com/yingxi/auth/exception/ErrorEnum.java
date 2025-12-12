package com.yingxi.auth.exception;

import org.apache.commons.lang3.StringUtils;

/**
 * 统一错误码枚举
 * 设计原则：
 * 1. 所有错误码使用数字字符串（便于排序、分类、国际化）
 * 2. 前3位对应HTTP状态码，便于前端统一处理
 * 3. 同一类别错误码预留间隔（如40101、40111、40121）
 *
 * @author
 * @date 2025-10-27 16:31
 */
public enum ErrorEnum {

    // ==================== 认证授权错误（4xx） ====================
    // === 401 未认证 ===
    LOGIN_FAILED("40101", "用户名或密码错误"),
    TOKEN_EXPIRED("40102", "令牌已过期"),
    TOKEN_INVALID("40103", "令牌无效"),
    REFRESH_INVALID("40104", "刷新令牌无效"),
    // 预留 40105-40109 供扩展

    // === 403 禁止访问 ===
    ACCOUNT_DISABLED("40301", "账户已被禁用"),
    NO_PERMISSION("40302", "无权限"),
    NOT_USER_SELF("40303", "非当前登录用户"),
    OPERATE_ILLEGAL("40304", "业务操作非法"),
    UN_SUPPORT("40305", "不支持该操作"),
    // 预留 40306-40309 供扩展

    // === 423 锁定 ===
    ACCOUNT_LOCKED("42301", "账户已被锁定"),
    // 预留 42302-42309 供扩展

    // === 429 请求过多 ===
    RATE_LIMIT("42901", "请求过于频繁"),
    // 预留 42902-42909 供扩展

    // === 409 冲突 ===
    USER_EXISTS("40901", "用户已存在"),
    DB_DUPLICATE_KEY("40902", "数据表唯一键重复"),
    SEQ_IDEMPOTENCE("40903", "流水幂等"),
    // 预留 40904-40909 供扩展


    // ==================== 客户端请求错误（4xx） ====================
    // === 400 错误请求 ===
    CAPTCHA_ERROR("40001", "验证码错误"),
    CAPTCHA_EXPIRED("40002", "验证码已过期"),
    PARAM_ILLEGAL("40011", "参数非法"),
    PARAM_NOT_NULL("40012", "参数不能为空"),
    PARAM_VALIDATE_FAIL("40013", "参数校验失败"),
    PASSWORD_WEAK("40021", "密码强度不足"),
    PASSWORD_MISMATCH("40022", "旧密码错误"),
    DICT_VERSION_NOT_EXIST("40031", "字典值版本记录不存在"),
    // 预留间隔供扩展


    // ==================== 服务器错误（5xx） ====================
    // === 500 服务器内部错误 ===
    SERVER_ERROR("50001", "服务器异常"),
    THIRD_EXCEPTION("50002", "第三方服务调用异常"),
    CACHE_ERR("50003", "缓存异常"),
    OSS_READ_EXCEPTION("50004", "OSS文件读取异常"),
    SFTP_UPLOAD_EXCEPTION("50005", "SFTP文件上传异常"),
    FILE_GEN_ERROR("50006", "文件生成错误"),
    DB_OPERATE_ERROR("50011", "数据库操作异常"),
    DB_LOCK_TIMEOUT("50012", "数据库锁超时"),
    // 预留 50013-50019 供扩展


    // ==================== 通用错误 ====================
    REQUEST_FAIL("40051", "请求失败"),
    SAL_THIRD_EXCEPTION("50021", "第三方服务异常"),

    // === 未知错误 ===
    UNKNOWN("99999", "未知错误");

    private final String code;
    private final String desc;

    ErrorEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    /**
     * 根据错误码获取枚举
     */
    public static ErrorEnum getByCode(String code) {
        if (StringUtils.isBlank(code)) {
            return null;
        }
        for (ErrorEnum error : values()) {
            if (StringUtils.equals(error.getCode(), code)) {
                return error;
            }
        }
        return null;
    }

    /**
     * 获取错误描述（支持占位符替换）
     */
    public String getFormattedDesc(Object... args) {
        if (args == null || args.length == 0) {
            return this.desc;
        }
        try {
            return String.format(this.desc.replaceAll("\\{.*?\\}", "%s"), args);
        } catch (Exception e) {
            return this.desc;
        }
    }
}