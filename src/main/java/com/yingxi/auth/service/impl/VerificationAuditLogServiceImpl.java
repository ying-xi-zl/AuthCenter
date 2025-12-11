package com.yingxi.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yingxi.auth.domain.VerificationAuditLog;
import com.yingxi.auth.service.VerificationAuditLogService;
import com.yingxi.auth.mapper.VerificationAuditLogMapper;
import org.springframework.stereotype.Service;

/**
* @author 86166
* @description 针对表【verification_audit_log(验证码审计日志表)】的数据库操作Service实现
* @createDate 2025-12-11 19:17:43
*/
@Service
public class VerificationAuditLogServiceImpl extends ServiceImpl<VerificationAuditLogMapper, VerificationAuditLog>
    implements VerificationAuditLogService{

}




