
ALTER TABLE users ADD COLUMN IF NOT EXISTS token VARCHAR(255) UNIQUE;


UPDATE users SET token = 'admin-token-123' WHERE email = 'admin@lottery.com';
UPDATE users SET token = 'user-token-123' WHERE email = 'user@lottery.com';