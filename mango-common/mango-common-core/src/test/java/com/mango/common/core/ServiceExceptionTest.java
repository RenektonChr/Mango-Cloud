package com.mango.common.core;

import com.mango.common.core.constant.HttpStatus;
import com.mango.common.core.domain.R;
import com.mango.common.core.exception.ServiceException;

public class ServiceExceptionTest {
    public static void main(String[] args) {

        R<String> result1 = login("", "123456");
        System.out.println(result1.getMsg());
        R<String> result2 = login("ab", "123456");
        System.out.println(result2.getMsg());
        R<String> result3 = login("admin", "");
        System.out.println(result3.getMsg());
        R<String> result4 = login("admin", "123");
        System.out.println(result4.getMsg());
        R<String> result5 = login("admin", "123456");
        System.out.println(result5.getMsg());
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

    public static R<String> login(String username, String password) {
        try {
            checkUsername(username);
            checkPassword(password);

            return R.ok(username, "登录成功");

        } catch (ServiceException e) {

            return R.fail(e.getCode(), e.getMessage());
        }
    }
}
