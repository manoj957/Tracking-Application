CREATE DATABASE tracking;
CREATE USER tracking_user WITH PASSWORD 'tracking_password';
GRANT ALL PRIVILEGES ON DATABASE tracking to tracking_user

CREATE SCHEMA IF NOT EXISTS entity Authorization tracking_user;
GRANT USAGE ON SCHEMA entity TO tracking_user;

GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE entity.users TO tracking_user;
GRANT SELECT, INSERT, UPDATE, DELETE ON TABLE entity.roles TO tracking_user;