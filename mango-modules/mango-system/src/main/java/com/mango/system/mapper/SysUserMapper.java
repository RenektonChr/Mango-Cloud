package com.mango.system.mapper;

import org.apache.ibatis.annotations.Mapper;

/**
 * 用户数据访问层
 */
@Mapper
public interface SysUserMapper {
    /**
     * 查询用户总数
     */
    Long selectUserCount();

    /**
     * 查询正常用户总数
     */
    Long selectNormalUserCount();

    /**
     * 查询停用用户总数
     */
    Long selectDisabledUserCount();
}
