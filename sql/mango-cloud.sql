-- 创建数据库
CREATE DATABASE IF NOT EXISTS `mango-cloud`
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_0900_ai_ci;

-- 使用数据库
USE `mango-cloud`;

-- 用户信息表
CREATE TABLE IF NOT EXISTS sys_user
(
    user_id     BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',

    user_name   VARCHAR(30)  NOT NULL COMMENT '用户账号',
    nick_name   VARCHAR(30)  NOT NULL COMMENT '用户昵称',
    password    VARCHAR(255) NOT NULL COMMENT '密码哈希',

    email       VARCHAR(254) DEFAULT NULL COMMENT '用户邮箱',
    phonenumber VARCHAR(20)  DEFAULT NULL COMMENT '手机号码',

    sex         CHAR(1)      NOT NULL DEFAULT '2'
        COMMENT '用户性别（0男 1女 2未知）',

    avatar      VARCHAR(255) DEFAULT NULL COMMENT '头像地址',

    status      CHAR(1)      NOT NULL DEFAULT '0'
        COMMENT '账号状态（0正常 1停用）',

    del_flag    CHAR(1)      NOT NULL DEFAULT '0'
        COMMENT '删除标记（0存在 2删除）',

    login_ip    VARCHAR(45)  DEFAULT NULL COMMENT '最后登录IP',
    login_date  DATETIME     DEFAULT NULL COMMENT '最后登录时间',

    create_by   VARCHAR(64)  DEFAULT NULL COMMENT '创建者',

    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
        COMMENT '创建时间',

    update_by   VARCHAR(64)  DEFAULT NULL COMMENT '更新者',

    update_time DATETIME     DEFAULT NULL
        ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    remark      VARCHAR(500) DEFAULT NULL COMMENT '备注',

    PRIMARY KEY (user_id),

    UNIQUE KEY uk_sys_user_name (user_name)

) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COMMENT = '用户信息表';