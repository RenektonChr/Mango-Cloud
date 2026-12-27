package com.mango.auth.handler;

import com.mango.common.core.constant.HttpStatus;
import com.mango.common.core.domain.R;
import com.mango.common.core.exception.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 统一处理业务异常
     */
    @ExceptionHandler(ServiceException.class)
    public R<Void> handleServiceException(ServiceException e) {
        log.warn("【业务异常】状态码：{}，异常消息：{}", e.getCode(), e.getMessage());

        return R.fail(e.getCode(), e.getMessage());
    }

    /**
     * 请求体异常处理
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public R<Void> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        log.warn("【请求体结构异常】状态码：{}，异常消息：{}", HttpStatus.BAD_REQUEST, e.getMessage());

        return R.fail(HttpStatus.BAD_REQUEST, "请求体结构异常");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public R<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        FieldError fieldError = e.getBindingResult().getFieldError();

        String message= "请求参数错误";

        if(fieldError != null && fieldError.getDefaultMessage() != null) {
            message = fieldError.getDefaultMessage();
        }

        log.warn("【参数校验异常】{}", message);

        return R.fail(HttpStatus.BAD_REQUEST, message);
    }
}
