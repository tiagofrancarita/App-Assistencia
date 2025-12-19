INSERT INTO roles (role_name) VALUES ('ROLE_CLIENTE') ON DUPLICATE KEY UPDATE role_name=role_name;
INSERT INTO roles (role_name) VALUES ('ROLE_FUNCIONARIO') ON DUPLICATE KEY UPDATE role_name=role_name;
INSERT INTO roles (role_name) VALUES ('ROLE_ADMIN') ON DUPLICATE KEY UPDATE role_name=role_name;