package com.mango.auth.form;

/**
 * 用户登录的请求参数
 */
public class LoginBody {
    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
}
