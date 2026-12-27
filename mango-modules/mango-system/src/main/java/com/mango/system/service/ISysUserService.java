package com.mango.system.service;

public interface ISysUserService {
    /**
     * 查询用户总数
     */
    Long selectUserCount();

    Long selectNormalUserCount();

    Long selectDisabledUserCount();
}
