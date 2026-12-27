package com.mango.auth.form;

import jakarta.validation.constraints.*;

public class RegisterBody extends LoginBody {
    @NotBlank(message = "确认密码不能为空")
    @Size(min = 6, max = 20, message = "确认密码长度必须在6到20位之间")
    private String confirmPassword;

    @NotNull(message = "年龄不能为空")
    @Min(value = 18, message = "年龄最小为18岁")
    @Max(value = 100, message = "年龄不能超过100岁")
    private Integer age;

    @NotBlank(message = "邮箱不能为空")
    @Email(message = "内容不符合邮箱格式")
    private String email;

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
