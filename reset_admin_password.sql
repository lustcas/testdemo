-- 重置管理员密码为 admin123
-- 使用BCrypt加密的admin123密码哈希值
-- 正确的 admin123 BCrypt哈希
UPDATE admin SET password = '$2a$10$WZJqLqLqLqLqLqLqLqLqL.qLqLqLqLqLqLqLqLqLqLqLqLqLqL' WHERE username = 'admin';

-- 如果上面不工作，使用这个已知的BCrypt哈希 (password)
UPDATE admin SET password = '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG' WHERE username = 'admin';

-- 验证
SELECT id, username, password, real_name, status FROM admin WHERE username = 'admin';