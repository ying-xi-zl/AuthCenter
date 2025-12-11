package com.yingxi.auth.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 认证用户表
 * @TableName auth_user
 */
@TableName(value ="auth_user")
@Data
public class AuthUser {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 全局认证ID（UUID）
     */
    private String authId;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 用户名
     */
    private String username;

    /**
     * bcrypt哈希
     */
    private String password;

    /**
     * 是否启用
     */
    private Integer isEnabled;

    /**
     * 是否锁定
     */
    private Integer isLocked;

    /**
     * 连续失败次数
     */
    private Integer failedAttempts;

    /**
     * 锁定截止时间
     */
    private Date lockedUntil;

    /**
     * 最后修改密码时间
     */
    private Date lastPasswordChange;

    /**
     * 最后登录时间
     */
    private Date lastLoginTime;

    /**
     * 最后登录IP
     */
    private String lastLoginIp;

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