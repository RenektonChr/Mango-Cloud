package com.mango.system.service.impl;

import com.mango.system.mapper.SysUserMapper;
import com.mango.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class SysUserServiceImpl implements ISysUserService {
    private static final Logger log = LoggerFactory.getLogger(SysUserServiceImpl.class);

    private final SysUserMapper sysUserMapper;

    public SysUserServiceImpl(SysUserMapper sysUserMapper) {
        this.sysUserMapper = sysUserMapper;

        log.info("Mapper 实际运行时类型：{}",
                sysUserMapper.getClass().getName());
    }

    @Override
    public Long selectUserCount() {
        log.info("【用户服务-01】开始查询用户总数");

        Long count = sysUserMapper.selectUserCount();

        log.info("【用户服务-02】查询完成，用户总数为 {}", count);

        return count;
    }

    @Override
    public Long selectNormalUserCount() {
        log.info("【用户服务-02】开始查询正常用户总数");

        Long count = sysUserMapper.selectNormalUserCount();

        log.info("【用户服务-02】查询完成，正常用户总数为 {}", count);

        return count;
    }

    @Override
    public Long selectDisabledUserCount() {
        log.info("【用户服务-03】开始查询停用用户总数");

        Long count = sysUserMapper.selectDisabledUserCount();

        log.info("【用户服务-03】查询完成，停用用户总数为 {}", count);

        return count;
    }
}
