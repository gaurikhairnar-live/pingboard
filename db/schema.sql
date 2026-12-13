CREATE TABLE users (
  id            BIGINT AUTO_INCREMENT PRIMARY KEY,
  email         VARCHAR(255) NOT NULL UNIQUE,
  password_hash VARCHAR(100) NOT NULL,
  name          VARCHAR(100) NOT NULL,
  created_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE monitors (
  id                 BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id            BIGINT NOT NULL,
  name               VARCHAR(100) NOT NULL,
  url                VARCHAR(2048) NOT NULL,
  check_interval_sec INT NOT NULL DEFAULT 300,
  timeout_ms         INT NOT NULL DEFAULT 10000,
  expected_status    INT NOT NULL DEFAULT 200,
  is_active          BOOLEAN NOT NULL DEFAULT TRUE,
  current_status     ENUM('UNKNOWN','UP','DOWN') NOT NULL DEFAULT 'UNKNOWN',
  next_check_at      DATETIME NULL,
  created_at         TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_monitor_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  CONSTRAINT chk_interval CHECK (check_interval_sec >= 60),
  CONSTRAINT chk_timeout CHECK (timeout_ms BETWEEN 1000 AND 60000)
);

CREATE TABLE check_results (
  id               BIGINT AUTO_INCREMENT PRIMARY KEY,
  monitor_id       BIGINT NOT NULL,
  checked_at       DATETIME(3) NOT NULL,
  status           ENUM('UP','DOWN') NOT NULL,
  http_status_code INT NULL,
  response_time_ms INT NULL,
  failure_type     ENUM('TIMEOUT','DNS','CONNECTION_REFUSED','SSL','HTTP_4XX','HTTP_5XX','CONTENT_MISMATCH') NULL,
  error_message    VARCHAR(500) NULL,
  CONSTRAINT fk_result_monitor FOREIGN KEY (monitor_id) REFERENCES monitors(id) ON DELETE CASCADE,
  INDEX idx_results_monitor_time (monitor_id, checked_at)
);

CREATE TABLE incidents (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  monitor_id  BIGINT NOT NULL,
  started_at  DATETIME NOT NULL,
  resolved_at DATETIME NULL,
  cause       VARCHAR(100) NULL,
  CONSTRAINT fk_incident_monitor FOREIGN KEY (monitor_id) REFERENCES monitors(id) ON DELETE CASCADE,
  INDEX idx_incidents_monitor_start (monitor_id, started_at)
);