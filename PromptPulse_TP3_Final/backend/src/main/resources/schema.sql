CREATE TABLE IF NOT EXISTS conversation_messages (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
 conversation_id VARCHAR(120) NOT NULL,
 role VARCHAR(20) NOT NULL,
 content TEXT NOT NULL,
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX idx_conversation_messages_conversation ON conversation_messages(conversation_id, id);
