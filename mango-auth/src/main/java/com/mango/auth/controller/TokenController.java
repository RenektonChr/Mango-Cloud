package com.mango.auth.controller;

import com.mango.auth.form.LoginBody;
import com.mango.auth.form.RegisterBody;
import com.mango.auth.service.SysLoginService;
import com.mango.common.core.domain.R;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TokenController {

    private final SysLoginService sysLoginService;

    private static final Logger log = LoggerFactory.getLogger(TokenController.class);

    /**
     * 构造方法注入
     */
    public TokenController(SysLoginService sysLoginService) {
        this.sysLoginService = sysLoginService;
    }

    @PostMapping("/login")
    public R<String> login(@Valid @RequestBody LoginBody form) {
        log.info("【登录-01】接收到登录请求");

        String username = form.getUsername();
        String password = form.getPassword();

        String data = sysLoginService.login(username, password);

        log.info("【登录-02】登录参数校验通过");

        return R.ok(data, "登录成功");

    }

    @PostMapping("/register")
    public R<String> register(@Valid @RequestBody RegisterBody form) {
        String username = form.getUsername();
        String password = form.getPassword();
        String confirmPassword = form.getConfirmPassword();

        log.info("用户名：{}\n密码：{}\n确认密码：{}", username, password, confirmPassword);

        String data = this.sysLoginService.register(username, password, confirmPassword);

        return R.ok(data, "注册成功");
    }
}
