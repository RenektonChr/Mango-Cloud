package com.mango.auth.service;

import com.mango.common.core.constant.HttpStatus;
import com.mango.common.core.exception.ServiceException;

import org.springframework.stereotype.Service;

@Service
public class SysLoginService {

    public String login(String username, String password) {
        return username;
    }

    public String register(String username, String password, String confirmPassword) {
        checkPasswordEqual(password, confirmPassword);

        return username;
    }

    private static void checkPasswordEqual(String password, String confirmPassword) {
        if(!password.equals(confirmPassword)) {
            throw new ServiceException(HttpStatus.BAD_REQUEST, "两次密码不一致");
        }

        System.out.println("密码确认校验通过");
    }
}
