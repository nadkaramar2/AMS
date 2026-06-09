-- Local AMS login bootstrap for user Pankaj
-- Password at rest: 3DES-encrypted (app standard); verified via BCrypt at login.

CREATE DATABASE IF NOT EXISTS account_management_dev;
USE account_management_dev;

CREATE TABLE IF NOT EXISTS user_master (
  id INT(11) NOT NULL AUTO_INCREMENT,
  participant_id VARCHAR(50) NULL DEFAULT NULL,
  role_id VARCHAR(50) NULL DEFAULT NULL,
  user_id VARCHAR(50) NULL DEFAULT NULL,
  user_name VARCHAR(50) NULL DEFAULT NULL,
  title VARCHAR(50) NULL DEFAULT NULL,
  first_name VARCHAR(50) NULL DEFAULT NULL,
  middle_name VARCHAR(50) NULL DEFAULT NULL,
  last_name VARCHAR(50) NULL DEFAULT NULL,
  gender VARCHAR(50) NULL DEFAULT NULL,
  email VARCHAR(50) NULL DEFAULT NULL,
  country_code VARCHAR(50) NULL DEFAULT NULL,
  mobile_no VARCHAR(50) NULL DEFAULT NULL,
  address1 VARCHAR(50) NULL DEFAULT NULL,
  address2 VARCHAR(50) NULL DEFAULT NULL,
  address3 VARCHAR(50) NULL DEFAULT NULL,
  pincode VARCHAR(50) NULL DEFAULT NULL,
  jwtToken VARCHAR(255) NULL DEFAULT NULL,
  password VARCHAR(255) NULL DEFAULT NULL,
  last_login_date VARCHAR(50) NULL DEFAULT NULL,
  session_id VARCHAR(50) NULL DEFAULT NULL,
  city VARCHAR(50) NULL DEFAULT NULL,
  state VARCHAR(50) NULL DEFAULT NULL,
  country VARCHAR(50) NULL DEFAULT NULL,
  created_by VARCHAR(50) NULL DEFAULT NULL,
  created_date DATETIME NULL DEFAULT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS role_master (
  id INT(11) NOT NULL AUTO_INCREMENT,
  role_id VARCHAR(50) NULL DEFAULT NULL,
  participant_id VARCHAR(50) NULL DEFAULT NULL,
  description VARCHAR(50) NULL DEFAULT NULL,
  role_name VARCHAR(50) NULL DEFAULT NULL,
  menu_config_id VARCHAR(50) NULL DEFAULT NULL,
  created_by VARCHAR(50) NULL DEFAULT NULL,
  created_date VARCHAR(50) NULL DEFAULT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS participant_master (
  id INT(11) NOT NULL AUTO_INCREMENT,
  participant_id VARCHAR(50) NULL DEFAULT NULL,
  participant_name VARCHAR(100) NULL DEFAULT NULL,
  status VARCHAR(10) NULL DEFAULT 'A',
  created_by VARCHAR(50) NULL DEFAULT NULL,
  created_date DATETIME NULL DEFAULT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS participant_app_info (
  id INT(11) NOT NULL AUTO_INCREMENT,
  participant_id VARCHAR(50) NULL DEFAULT NULL,
  participant_sub_system VARCHAR(100) NULL DEFAULT NULL,
  secret_key VARCHAR(255) NULL DEFAULT NULL,
  api_key VARCHAR(255) NULL DEFAULT NULL,
  iv VARCHAR(255) NULL DEFAULT NULL,
  phrase VARCHAR(255) NULL DEFAULT NULL,
  salt VARCHAR(255) NULL DEFAULT NULL,
  created_date DATETIME NULL DEFAULT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS jwt_token (
  id INT(11) NOT NULL AUTO_INCREMENT,
  user_id VARCHAR(50) NULL DEFAULT NULL,
  token VARCHAR(500) NULL DEFAULT NULL,
  created_date_time DATETIME NULL DEFAULT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS configuration (
  id INT(11) NOT NULL AUTO_INCREMENT,
  participant_id VARCHAR(50) NULL DEFAULT NULL,
  idle_timeout INT(11) NULL DEFAULT 30,
  PRIMARY KEY (id)
);

DELETE FROM jwt_token WHERE user_id = 'Pankaj';

INSERT INTO participant_master (participant_id, participant_name, status, created_by, created_date)
SELECT 'SUPERADMIN', 'Super Admin', 'A', 'system', NOW()
WHERE NOT EXISTS (SELECT 1 FROM participant_master WHERE participant_id = 'SUPERADMIN');

INSERT INTO role_master (role_id, participant_id, description, role_name, created_by, created_date)
SELECT 'ADMIN', 'SUPERADMIN', 'Administrator', 'ADMIN', 'system', NOW()
WHERE NOT EXISTS (SELECT 1 FROM role_master WHERE role_id = 'ADMIN' AND participant_id = 'SUPERADMIN');

INSERT INTO participant_app_info (participant_id, participant_sub_system, secret_key, api_key, created_date)
SELECT 'SUPERADMIN', 'montra_backoffice', '76849f90acecd0ba54478ff1055f5d2f', 'local-dev-api-key', NOW()
WHERE NOT EXISTS (SELECT 1 FROM participant_app_info WHERE participant_sub_system = 'montra_backoffice');

INSERT INTO configuration (participant_id, idle_timeout)
SELECT 'SUPERADMIN', 30
WHERE NOT EXISTS (SELECT 1 FROM configuration WHERE participant_id = 'SUPERADMIN');

INSERT INTO configuration (participant_id, idle_timeout)
SELECT '0', 30
WHERE NOT EXISTS (SELECT 1 FROM configuration WHERE participant_id = '0');

DELETE FROM user_master WHERE user_id = 'Pankaj';

INSERT INTO user_master (
  participant_id, role_id, user_id, user_name, first_name, last_name,
  email, mobile_no, password, created_by, created_date
) VALUES (
  'SUPERADMIN', 'ADMIN', 'Pankaj', 'Pankaj', 'Pankaj', 'User',
  'pankaj@local.dev', '9999999999', 'ICau/ZA+fRl4JLM0CqBxcw==', 'system', NOW()
);
