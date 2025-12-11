package com.yingxi.auth.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 验证码审计日志表
 * @TableName verification_audit_log
 */
@TableName(value ="verification_audit_log")
@Data
public class VerificationAuditLog {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户认证ID（如果已注册）
     */
    private String authId;

    /**
     * 目标邮箱或手机号
     */
    private String target;

    /**
     * email/phone
     */
    private String targetType;

    /**
     * send/verify/resend
     */
    private String action;

    /**
     * register/reset_password/change_email/2fa
     */
    private String purpose;

    /**
     * email/sms
     */
    private String channel;

    /**
     * 是否成功
     */
    private Integer success;

    /**
     * 失败原因
     */
    private String failureReason;

    /**
     * 客户端标识
     */
    private String clientId;

    /**
     * 客户端IP
     */
    private String clientIp;

    /**
     * 用户代理
     */
    private String userAgent;

    /**
     * 创建时间
     */
    private Date gmtCreate;

    /**
     * 更新时间
     */
    private Date gmtModified;

    /**
     * 0正常，1已删除
     */
    private Integer isDelete;
}