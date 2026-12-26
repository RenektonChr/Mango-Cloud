package com.mango.auth.form;

public class RegisterBody extends LoginBody {
    private String confirmPassword;

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword() {
        this.confirmPassword = confirmPassword;
    }
}
