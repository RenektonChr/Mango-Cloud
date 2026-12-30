package com.mango.system.mapper;

import com.mango.system.domain.SysUser;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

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

    /**
     * 查询未删除的用户列表
     */
    List<SysUser> selectUserList();

    /* 查询正常用户列表 */
    List<SysUser> selectNormalUserList();
}
