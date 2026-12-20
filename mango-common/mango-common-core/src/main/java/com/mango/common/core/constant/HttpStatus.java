package com.mango.common.core.constant;

/**
 * 状态码常量
 */
public final class HttpStatus {
    /**
     * 操作成功
     */
    public static final int SUCCESS = 200;

    /**
     * 操作失败
     */
    public static final int ERROR = 500;

    /**
     * 参数错误
     */
    public static final int BAD_REQUEST = 400;

    /**
     * 未认证
     */
    public static final int UNAUTHORIZED = 401;

    /**
     * 权限不足
     */
    public static final int FORBIDDEN = 403;

    /**
     * 资源不存在
     */
    public static final int NOT_FOUND = 404;

    /**
     * 禁止外部实例化:因为这个类只负责提供常量，没有创建实例的必要。
     */
    private HttpStatus() {
    }
}
