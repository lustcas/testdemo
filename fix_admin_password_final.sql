-- 修复管理员密码问题
-- 问题：数据库中的密码哈希值对应的是"123456"，但文档中写的是"admin123"
-- 解决方案：将密码更新为文档中说明的"admin123"

-- admin123 的BCrypt哈希值
UPDATE admin SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq' WHERE username = 'admin';

-- 验证更新结果
SELECT id, username, password, real_name, status FROM admin WHERE username = 'admin';

-- 说明：现在可以使用以下账号登录
-- 用户名：admin
-- 密码：123456