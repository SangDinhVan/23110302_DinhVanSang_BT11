INSERT INTO roles(name) VALUES ('ROLE_USER');
INSERT INTO roles(name) VALUES ('ROLE_ADMIN');


-- mật khẩu = 123456 (BCrypt ví dụ dưới), nếu khác thì signup để tạo mới
INSERT INTO users(id, email, password, full_name, enabled) VALUES
    (1, 'admin@example.com', '$2a$10$Cql5K3.2yCw3g3kqL8QJjO2Q6tJ0z4sQeU6b1Y5eZb1Y4wO0P8nPi', 'Admin', TRUE);
INSERT INTO user_roles(user_id, role_id)
VALUES (1, (SELECT id FROM roles WHERE name='ROLE_ADMIN')),
       (1, (SELECT id FROM roles WHERE name='ROLE_USER'));