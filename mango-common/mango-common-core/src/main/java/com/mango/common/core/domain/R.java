// 表示当前 Java 类所属的包，以后其他模块使用这个类时，需要导入：import com.mango.common.core.domain.R;
package com.mango.common.core.domain;

import com.mango.common.core.constant.HttpStatus;

/**
 * 统一响应对象
 */
public class R<T> {
    // 业务状态码
    private int code;

    // 响应消息
    private String msg;

    // 响应数据
    private T data;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    /**
     * 构建统一响应对象
     *
     * @param code 业务状态码
     * @param msg 响应消息
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 统一响应对象
     */
    private static <T> R<T> build(int code, String msg, T data) {
        R<T> result = new R<>();

        result.setCode(code);
        result.setMsg(msg);
        result.setData(data);

        return result;
    }

    public static <T> R<T> ok(T data, String msg) {
        return build(HttpStatus.SUCCESS, msg, data);
    }

    public static <T> R<T> ok(T data) {
        return build(HttpStatus.SUCCESS, "操作成功", data);
    }

    // Overloading
    public static <T> R<T> ok() {
        return build(HttpStatus.SUCCESS, "操作成功", null);
    }

    public static <T> R<T> fail(int code, String msg) {
        // 支持自定义状态码
        return build(code, msg, null);
    }

    public static <T> R<T> fail(String msg) {
        return build(HttpStatus.ERROR, msg, null);
    }

    public static <T> R<T> fail() {
        return build(HttpStatus.ERROR, "操作失败", null);
    }

    // 判断响应是否成功
    public boolean isSuccess() {
        return this.code == HttpStatus.SUCCESS;
    }
}
