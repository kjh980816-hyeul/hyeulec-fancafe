-- 대회 오버레이 시스템 스키마 (2026-04-22)
-- HeidiSQL로 fancafe DB에 실행

-- ============ 대회 ============ (동시 1개만 활성화)
CREATE TABLE IF NOT EXISTS tournaments (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  name         VARCHAR(100) NOT NULL,
  status       VARCHAR(20)  NOT NULL DEFAULT 'ready',  -- ready | live | done
  ocr_token    VARCHAR(64)  NOT NULL,                  -- OCR 클라이언트 인증용
  created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============ 팀 ============
CREATE TABLE IF NOT EXISTS tournament_teams (
  id             BIGINT AUTO_INCREMENT PRIMARY KEY,
  tournament_id  BIGINT       NOT NULL,
  team_number    INT          NOT NULL,              -- 배그 표시 팀번호 (1~20)
  name           VARCHAR(100) NOT NULL,              -- 실제 팀명 (오버레이 표시용)
  logo_url       VARCHAR(500),
  color          VARCHAR(20)  DEFAULT '#c084ff',
  created_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_team_num (tournament_id, team_number),
  KEY idx_tournament (tournament_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============ 선수 ============
CREATE TABLE IF NOT EXISTS tournament_players (
  id             BIGINT AUTO_INCREMENT PRIMARY KEY,
  tournament_id  BIGINT       NOT NULL,
  team_id        BIGINT       NOT NULL,
  pubg_nick      VARCHAR(100) NOT NULL,              -- OCR 매칭 키
  chzzk_nick     VARCHAR(100) NOT NULL,              -- 오버레이 표시용
  chzzk_url      VARCHAR(500),
  profile_img    VARCHAR(500),
  created_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_pubg_nick (tournament_id, pubg_nick),
  KEY idx_team (team_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
