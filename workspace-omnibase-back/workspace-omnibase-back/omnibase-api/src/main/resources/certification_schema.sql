-- SQL script to create Certification related table
CREATE TABLE certification (
    id BIGINT NOT NULL PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    organisme VARCHAR(255),
    date_obtention DATE,
    date_expiration DATE,
    statut VARCHAR(50),
    consultant_id BIGINT NOT NULL,
    formation_id BIGINT,
    fichier VARCHAR(255),
    created_at DATE,
    updated_at DATE,
    deleted_at DATE,
    is_deleted BOOLEAN DEFAULT FALSE,
    CONSTRAINT fk_cert_consultant FOREIGN KEY (consultant_id) REFERENCES _user (id),
    CONSTRAINT fk_cert_formation FOREIGN KEY (formation_id) REFERENCES formation (id)
);
