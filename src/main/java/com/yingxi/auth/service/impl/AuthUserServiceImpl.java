package com.yingxi.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yingxi.auth.domain.AuthUser;
import com.yingxi.auth.service.AuthUserService;
import com.yingxi.auth.mapper.AuthUserMapper;
import org.springframework.stereotype.Service;

/**
* @author 86166
* @description 针对表【auth_user(认证用户表)】的数据库操作Service实现
* @createDate 2025-12-11 19:15:22
*/
@Service
public class AuthUserServiceImpl extends ServiceImpl<AuthUserMapper, AuthUser>
    implements AuthUserService{

}




