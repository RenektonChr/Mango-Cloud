package com.mango.auth.controller;

import com.mango.common.core.constant.HttpStatus;
import com.mango.common.core.domain.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 测试接口
 */
@RestController
public class HelloController {
    @GetMapping("/hello")
    public R<String> hello() {
        return R.ok("Hello Mango Cloud");
    }

    @GetMapping("/number")
    public R<Integer> number() {
        return R.ok(100, "查询成功");
    }

    @GetMapping("/user")
    public R<Map<String, Object>> user() {
        Map<String, Object> user = Map.of(
                "userId", 1,
                "username", "admin",
                "nickname", "芒果"
        );

        return R.ok(user);
    }

    @GetMapping("/error-test")
    public R<Void> errorTest() {
        return R.fail(HttpStatus.UNAUTHORIZED, "请先登录");
    }
}
