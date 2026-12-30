package com.mango.system.service;

import com.mango.system.domain.vo.SysUserVO;

import java.util.List;

public interface ISysUserService {
    /**
     * 查询用户总数
     */
    Long selectUserCount();

    Long selectNormalUserCount();

    Long selectDisabledUserCount();

    List<SysUserVO> selectUserList();

    List<SysUserVO> selectNormalUserList();
}
