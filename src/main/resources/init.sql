-- =============================================
--  Script SQL - Campus Eco-Responsable
--  A executer dans pgAdmin ou psql UNE SEULE FOIS
--  (Spring Boot cree la table automatiquement,
--   ce script est juste pour reference / data test)
-- =============================================

-- Creer la base de donnees si elle n'existe pas encore
-- (a faire depuis pgAdmin ou en ligne de commande)
-- CREATE DATABASE campus_eco;

-- Table principale
CREATE TABLE IF NOT EXISTS signalements (
    id          BIGSERIAL       PRIMARY KEY,
    type        VARCHAR(100)    NOT NULL,
    description TEXT            NOT NULL,
    statut      VARCHAR(50)     NOT NULL DEFAULT 'En cours',
    date        TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Donnees de test pour verifier que ca marche
INSERT INTO signalements (type, description, statut) VALUES
    ('Fuite d''eau',            'Robinet qui coule dans les toilettes du bloc A', 'En cours'),
    ('Gaspillage d''energie',   'Lumières allumées dans la salle 204 depuis hier soir', 'Nouveau'),
    ('Salle inutilisée éclairée','Salle TP Info ouverte et éclairée tout le weekend', 'Traité');

-- Verifier le contenu
SELECT * FROM signalements ORDER BY date DESC;
