CREATE TABLE posts (
    id_post BIGSERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    author VARCHAR(10) NOT NULL,
    password VARCHAR(255) NOT NULL,
    views INTEGER DEFAULT 0,
    flag_active BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP
);