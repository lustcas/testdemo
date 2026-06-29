-- 插入一个测试用户账号
INSERT INTO user (username, password, real_name, email, phone, status, create_time) 
VALUES ('user01', '$2a$10$WZJqLqLqLqLqLqLqLqLqL.qLqLqLqLqLqLqLqLqLqLqLqLqLqL', '学生甲', 'user01@example.com', '13900139001', 1, NOW());

-- 查询用户表验证
SELECT * FROM user;