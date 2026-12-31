package com.mango.system.controller;

import com.mango.common.core.domain.R;
import com.mango.system.domain.vo.SysUserVO;
import com.mango.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class SysUserController {
    private static final Logger log =
            LoggerFactory.getLogger(SysUserController.class);

    private final ISysUserService sysUserService;

    public SysUserController(ISysUserService sysUserService) {
        this.sysUserService = sysUserService;

        log.info("Service 实际运行时类型：{}",
                sysUserService.getClass().getName());
    }

    @GetMapping("/count")
    public R<Long> getUserCount() {
        log.info("【用户接口-01】接收到查询用户总数请求");

        Long count = sysUserService.selectUserCount();

        log.info("【用户接口-02】准备返回用户总数");

        return R.ok(count, "获取用户总数成功");
    }

    @GetMapping("/normal-count")
    public R<Long> getNormalUserCount() {
        log.info("【用户接口-02】接收到查询正常用户总数请求");

        Long count = sysUserService.selectNormalUserCount();

        log.info("【用户接口-02】准备返回正常用户总数");

        return R.ok(count, "获取正常用户总数成功");
    }

    @GetMapping("/disabled-count")
    public R<Long> getDisabledUserCount() {
        log.info("【用户接口-03】接收到查询停用用户总数请求");

        Long count = sysUserService.selectDisabledUserCount();

        log.info("【用户接口-03】准备返回停用用户总数");

        return R.ok(count, "获取停用用户总数成功");
    }

    @GetMapping("/list")
    public R<List<SysUserVO>> getList() {
        log.info("【用户接口】接收到查询用户列表请求");

        List<SysUserVO> userList = sysUserService.selectUserList();

        log.info("【用户接口】返回 {} 条用户记录", userList.size());

        return R.ok(userList, "获取用户列表成功");
    }

    @GetMapping("/normal-list")
    public R<List<SysUserVO>> getNormalList() {
        log.info("【正常用户列表】接收到查询用户列表请求");

        List<SysUserVO> normalUserList = sysUserService.selectNormalUserList();

        log.info("【正常用户列表接口】返回 {} 条用户记录", normalUserList.size());

        return R.ok(normalUserList, "获取正常用户列表成功");
    }

    @GetMapping("/info")
    public R<Map<String, Object>> getInfo() {
        log.info("【系统服务】接收到获取用户信息请求");

        Map<String, Object> user = Map.of(
                "userId", 1L,
                "userName", "admin",
                "nickName", "芒果",
                "status", "0"
        );

        return R.ok(user, "获取用户信息成功");
    }
}
