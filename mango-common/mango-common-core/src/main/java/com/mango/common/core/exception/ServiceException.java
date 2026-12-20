package com.mango.common.core.exception;

import com.mango.common.core.constant.HttpStatus;

public class ServiceException extends RuntimeException {
    /**
     * 业务状态码
     */
    private final int code;

    /**
     * 默认业务异常
     */
    public ServiceException(String message) {
        this(HttpStatus.ERROR, message);
    }

    /**
     * 自定义业务状态码和异常消息
     */
    public ServiceException(int code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 获取业务状态码
     */
    public int getCode() {
        return code;
    }
}
