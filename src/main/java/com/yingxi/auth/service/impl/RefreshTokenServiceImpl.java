package com.yingxi.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yingxi.auth.domain.RefreshToken;
import com.yingxi.auth.service.RefreshTokenService;
import com.yingxi.auth.mapper.RefreshTokenMapper;
import org.springframework.stereotype.Service;

/**
* @author 86166
* @description 针对表【refresh_token(刷新令牌表)】的数据库操作Service实现
* @createDate 2025-12-11 19:17:24
*/
@Service
public class RefreshTokenServiceImpl extends ServiceImpl<RefreshTokenMapper, RefreshToken>
    implements RefreshTokenService{

}




