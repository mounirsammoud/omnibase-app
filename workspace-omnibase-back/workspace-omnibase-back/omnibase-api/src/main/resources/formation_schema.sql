-- SQL script to create Formation related tables
CREATE TABLE formation (
    id BIGINT NOT NULL PRIMARY KEY,
    titre VARCHAR(255) NOT NULL,
    description TEXT,
    organisme VARCHAR(255),
    lieu VARCHAR(255),
    date_debut DATE,
    date_fin DATE,
    type_formation VARCHAR(50),
    statut VARCHAR(50),
    created_at DATE,
    updated_at DATE,
    deleted_at DATE,
    is_deleted BOOLEAN DEFAULT FALSE
);

CREATE TABLE formation_participant (
    formation_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    PRIMARY KEY (formation_id, user_id),
    CONSTRAINT fk_formation FOREIGN KEY (formation_id) REFERENCES formation (id),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES _user (id)
);
