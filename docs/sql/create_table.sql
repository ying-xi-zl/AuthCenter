create database if not exists auth_db;
use auth_db;
CREATE TABLE IF NOT EXISTS auth_user
(
    id                   BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    auth_id              CHAR(36)     NOT NULL UNIQUE COMMENT '全局认证ID（UUID）',
    email                VARCHAR(255) UNIQUE COMMENT '邮箱',
    phone                VARCHAR(20) UNIQUE COMMENT '手机号',
    username             VARCHAR(100) UNIQUE COMMENT '用户名',
    password             VARCHAR(255) NOT NULL COMMENT 'bcrypt哈希',
    is_enabled           TINYINT(1)            DEFAULT 1 COMMENT '是否启用',
    is_locked            TINYINT(1)            DEFAULT 0 COMMENT '是否锁定',
    failed_attempts      INT                   DEFAULT 0 COMMENT '连续失败次数',
    locked_until         DATETIME(6)  NULL COMMENT '锁定截止时间',
    last_password_change DATETIME(6)  NULL COMMENT '最后修改密码时间',
    last_login_time      DATETIME(6)  NULL COMMENT '最后登录时间',
    last_login_ip        VARCHAR(45) COMMENT '最后登录IP',
    gmt_create           DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6) COMMENT '创建时间',
    gmt_modified         DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6) COMMENT '更新时间',
    is_delete            TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '0正常，1已删除',
    UNIQUE KEY uk_auth_id (auth_id),
    UNIQUE KEY uk_email (email),
    UNIQUE KEY uk_phone (phone),
    UNIQUE KEY uk_username (username),
    KEY idx_created_time (gmt_create),
    KEY idx_update_time (gmt_modified)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='认证用户表';

CREATE TABLE IF NOT EXISTS refresh_token
(
    id                BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    token_id          VARCHAR(64)  NOT NULL COMMENT '令牌ID（业务可见）',
    auth_id           CHAR(36)     NOT NULL COMMENT '用户ID（引用 auth_user.auth_id）',
    client_id         VARCHAR(100) NOT NULL COMMENT '客户端标识',
    client_ip         VARCHAR(45)  NULL COMMENT '客户端IP',
    user_agent        VARCHAR(255) NULL COMMENT '用户代理',
    token_hash        VARCHAR(255) NOT NULL COMMENT '令牌哈希',
    family_id         VARCHAR(64)  NULL COMMENT '令牌家族ID',
    previous_token_id VARCHAR(64)  NULL COMMENT '前一个令牌ID',
    issued_at         DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    expires_at        DATETIME(6)  NOT NULL COMMENT '过期时间',
    is_revoked        TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '是否已撤销',
    revoked_at        DATETIME(6)  NULL COMMENT '撤销时间',
    revoked_reason    VARCHAR(100) NULL COMMENT '撤销原因',
    gmt_create           DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6) COMMENT '创建时间',
    gmt_modified         DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6) COMMENT '更新时间',
    is_delete            TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '0正常，1已删除',
    UNIQUE KEY uk_token_id (token_id),
    UNIQUE KEY uk_token_hash (token_hash),
    KEY idx_auth_rev_exp (auth_id, is_revoked, expires_at),
    KEY idx_family_id (family_id),
    KEY idx_client_id (client_id),
    KEY idx_expires_at (expires_at),
    KEY idx_created_time (gmt_create),
    KEY idx_update_time (gmt_modified)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='刷新令牌表';

CREATE TABLE IF NOT EXISTS audit_log
(
    id            BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    auth_id       CHAR(36)     NULL COMMENT '用户ID（引用 auth_user.auth_id）',
    action_type   VARCHAR(50)  NOT NULL COMMENT '操作类型',
    action_detail VARCHAR(500) NULL COMMENT '操作详情',
    resource_type VARCHAR(50)  NULL COMMENT '资源类型',
    resource_id   VARCHAR(100) NULL COMMENT '资源ID',
    client_id     VARCHAR(100) NULL COMMENT '客户端标识',
    client_ip     VARCHAR(45)  NULL COMMENT '客户端IP',
    user_agent    VARCHAR(255) NULL COMMENT '用户代理',
    success       TINYINT(1)            DEFAULT 1 COMMENT '是否成功',
    error_code    VARCHAR(50)  NULL COMMENT '错误码',
    error_message VARCHAR(500) NULL COMMENT '错误信息',
    gmt_create           DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6) COMMENT '创建时间',
    gmt_modified         DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6) COMMENT '更新时间',
    is_delete            TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '0正常，1已删除',
    KEY idx_auth_id (auth_id),
    KEY idx_action_type (action_type),
    KEY idx_created_time (gmt_create),
    KEY idx_update_time (gmt_modified),
    KEY idx_client_id (client_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='审计日志表';

CREATE TABLE IF NOT EXISTS verification_audit_log
(
    id             BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    auth_id        CHAR(36)     NULL COMMENT '用户认证ID（如果已注册）',
    target         VARCHAR(255) NOT NULL COMMENT '目标邮箱或手机号',
    target_type    VARCHAR(20)  NOT NULL COMMENT 'email/phone',
    action         VARCHAR(20)  NOT NULL COMMENT 'send/verify/resend',
    purpose        VARCHAR(50)  NOT NULL COMMENT 'register/reset_password/change_email/2fa',
    channel        VARCHAR(20)  NOT NULL COMMENT 'email/sms',
    success        TINYINT(1)            DEFAULT 1 COMMENT '是否成功',
    failure_reason VARCHAR(200) NULL COMMENT '失败原因',
    client_id      VARCHAR(100) NULL COMMENT '客户端标识',
    client_ip      VARCHAR(45)  NULL COMMENT '客户端IP',
    user_agent     VARCHAR(255) NULL COMMENT '用户代理',
    gmt_create           DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6) COMMENT '创建时间',
    gmt_modified         DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6) COMMENT '更新时间',
    is_delete            TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '0正常，1已删除',
    KEY idx_target (target),
    KEY idx_auth_id (auth_id),
    KEY idx_action_purpose (action, purpose),
    KEY idx_created_time (gmt_create),
    KEY idx_update_time (gmt_modified),
    KEY idx_success (success),
    KEY idx_target_type (target_type)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='验证码审计日志表';