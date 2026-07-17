-- ========================
-- 图书管理系统 初始化SQL
-- ========================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS book_manager
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE book_manager;

-- 创建图书表
CREATE TABLE IF NOT EXISTS t_book (
    id          INT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    name        VARCHAR(200)  NOT NULL COMMENT '书名',
    author      VARCHAR(100)  DEFAULT NULL COMMENT '作者',
    publisher   VARCHAR(200)  DEFAULT NULL COMMENT '出版社',
    price       DECIMAL(10,2) DEFAULT NULL COMMENT '价格',
    isbn        VARCHAR(50)   DEFAULT NULL COMMENT 'ISBN编号',
    category    VARCHAR(50)   DEFAULT NULL COMMENT '分类',
    stock       INT           DEFAULT 0 COMMENT '库存数量',
    create_time DATETIME      DEFAULT NULL COMMENT '创建时间',
    update_time DATETIME      DEFAULT NULL COMMENT '更新时间',
    INDEX idx_name (name),
    INDEX idx_category (category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书表';

-- 插入测试数据
INSERT INTO t_book (name, author, publisher, price, isbn, category, stock) VALUES
('深入理解Java虚拟机', '周志明', '机械工业出版社', 129.00, '978-7-111-64915-7', '计算机', 30),
('Spring实战（第6版）', 'Craig Walls', '人民邮电出版社', 89.00, '978-7-115-58906-0', '计算机', 25),
('高性能MySQL（第4版）', 'Silvia Botros', '电子工业出版社', 128.00, '978-7-121-44252-1', '计算机', 20),
('活着', '余华', '作家出版社', 38.00, '978-7-5063-5745-0', '文学', 50),
('三体', '刘慈欣', '重庆出版社', 93.00, '978-7-5366-9293-0', '文学', 40),
('人类简史', '尤瓦尔·赫拉利', '中信出版社', 68.00, '978-7-5086-6520-1', '历史', 35);
