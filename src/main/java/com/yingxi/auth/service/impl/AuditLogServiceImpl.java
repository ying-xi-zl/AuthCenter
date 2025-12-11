package com.yingxi.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yingxi.auth.domain.AuditLog;
import com.yingxi.auth.service.AuditLogService;
import com.yingxi.auth.mapper.AuditLogMapper;
import org.springframework.stereotype.Service;

/**
* @author 86166
* @description 针对表【audit_log(审计日志表)】的数据库操作Service实现
* @createDate 2025-12-11 19:13:35
*/
@Service
public class AuditLogServiceImpl extends ServiceImpl<AuditLogMapper, AuditLog>
    implements AuditLogService {

}




