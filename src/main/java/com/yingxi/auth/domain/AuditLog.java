package com.yingxi.auth.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 审计日志表
 * @TableName audit_log
 */
@TableName(value ="audit_log")
@Data
public class AuditLog {
    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户ID（引用 auth_user.auth_id）
     */
    private String authId;

    /**
     * 操作类型
     */
    private String actionType;

    /**
     * 操作详情
     */
    private String actionDetail;

    /**
     * 资源类型
     */
    private String resourceType;

    /**
     * 资源ID
     */
    private String resourceId;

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
     * 是否成功
     */
    private Integer success;

    /**
     * 错误码
     */
    private String errorCode;

    /**
     * 错误信息
     */
    private String errorMessage;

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
    @TableLogic
    private Integer isDelete;
}