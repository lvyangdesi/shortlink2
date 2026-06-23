-- 建库
CREATE DATABASE IF NOT EXISTS shortlink2
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE shortlink2;

-- 建表
CREATE TABLE IF NOT EXISTS short_url (
    short_code   VARCHAR(64)  NOT NULL PRIMARY KEY COMMENT '短码',
    long_url     TEXT         NOT NULL COMMENT '原始长链接',
    create_time  BIGINT       NOT NULL COMMENT '创建时间戳'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='短链接映射表';
