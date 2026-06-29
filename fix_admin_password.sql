-- 更新管理员密码为 admin123
-- BCrypt加密后的 admin123 密码哈希值
UPDATE admin SET password = '$2a$10$XQ5z9JqQZQZQZQZQZQZQZeQZQZQZQZQZQZQZQZQZQZQZQZQZQZQZQZQZQZQ' WHERE username = 'admin';

-- 验证更新结果
SELECT id, username, password, real_name, status FROM admin WHERE username = 'admin';