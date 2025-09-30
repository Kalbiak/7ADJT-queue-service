CREATE TABLE IF NOT EXISTS queue_entries (
  id              BIGSERIAL PRIMARY KEY,
  cpf             VARCHAR(32)  NOT NULL,
  risk            VARCHAR(10)  NOT NULL,
  status          VARCHAR(12)  NOT NULL,
  enqueued_at     TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
  last_updated_at TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_queue_active_order
  ON queue_entries (status, risk, enqueued_at);
