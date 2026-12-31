package com.mango.system.service.impl;

import com.mango.common.core.exception.ServiceException;
import com.mango.system.domain.SysUser;
import com.mango.system.domain.vo.SysUserVO;
import com.mango.system.mapper.SysUserMapper;
import com.mango.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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

    /**
     * 将用户实体转换为用户展示对象
     */
    private SysUserVO convertToVO(SysUser user) {

        SysUserVO vo = new SysUserVO();

        vo.setUserId(user.getUserId());
        vo.setUserName(user.getUserName());
        vo.setNickName(user.getNickName());
        vo.setEmail(user.getEmail());
        vo.setStatus(user.getStatus());
        vo.setCreateTime(user.getCreateTime());

        String statusName = getStatusName(user.getStatus());
        vo.setStatusName(statusName);

        return vo;
    }

    private String getStatusName(String status) {
        // 自己实现
        if("0".equals(status)) {
            return "正常";
        }else {
            return "停用";
        }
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

    @Override
    public List<SysUserVO> selectUserList() {
        log.info("【用户列表-01】开始查询用户列表");
        List<SysUser> userList = sysUserMapper.selectUserList();

        log.info("【用户列表-02】数据库返回 {} 条记录", userList.size());

        List<SysUserVO> result = new ArrayList<>();
        for (SysUser user : userList) {
            SysUserVO userVo = this.convertToVO(user);

            result.add(userVo);
        }

        log.info("【用户列表-03】用户对象转换完成");
        
        return result;
    }

    @Override
    public List<SysUserVO> selectNormalUserList() {
        log.info("【正常用户列表-01】开始查询用户列表");

        List<SysUser> normalUserList = sysUserMapper.selectNormalUserList();

        log.info("【正常用户列表-02】数据库返回 {} 条记录", normalUserList.size());

        List<SysUserVO> result = new ArrayList<>();

        for(SysUser user : normalUserList) {
            SysUserVO userVo = this.convertToVO(user);

            result.add(userVo);
        }

        return result;
    }
}
