package com.yingxi.auth.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 刷新令牌表
 * @TableName refresh_token
 */
@TableName(value ="refresh_token")
@Data
public class RefreshToken {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 令牌ID（业务可见）
     */
    private String tokenId;

    /**
     * 用户ID（引用 auth_user.auth_id）
     */
    private String authId;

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
     * 令牌哈希
     */
    private String tokenHash;

    /**
     * 令牌家族ID
     */
    private String familyId;

    /**
     * 前一个令牌ID
     */
    private String previousTokenId;

    /**
     * 
     */
    private Date issuedAt;

    /**
     * 过期时间
     */
    private Date expiresAt;

    /**
     * 是否已撤销
     */
    private Integer isRevoked;

    /**
     * 撤销时间
     */
    private Date revokedAt;

    /**
     * 撤销原因
     */
    private String revokedReason;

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