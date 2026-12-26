package com.mango.auth.service;

import com.mango.common.core.constant.HttpStatus;
import com.mango.common.core.domain.R;
import com.mango.common.core.exception.ServiceException;

public class SysLoginService {
    public String login(String username, String password) {
        checkUsername(username);
        checkPassword(password);

        return username;
    }

    private static void checkUsername(String username) {
        if(username == null || username.isBlank()) {
            throw new ServiceException(HttpStatus.BAD_REQUEST, "用户名不能为空");
        }

        if(username.length() < 3) {
            throw new ServiceException(HttpStatus.BAD_REQUEST, "用户名长度不能小于3位");
        }

        if(username.length() > 20) {
            throw new ServiceException(HttpStatus.BAD_REQUEST, "用户名长度不能超过20位");
        }

        System.out.println("用户名校验通过");
    }

    private static void checkPassword(String password) {
        if(password == null || password.isBlank()) {
            throw new ServiceException(HttpStatus.BAD_REQUEST, "密码不能为空");
        }

        if(password.length() < 6) {
            throw new ServiceException(HttpStatus.BAD_REQUEST, "密码长度不能小于6位");
        }

        if(password.length() > 20) {
            throw new ServiceException(HttpStatus.BAD_REQUEST, "密码长度不能超过20位");
        }

        System.out.println("密码校验通过");
    }
}
