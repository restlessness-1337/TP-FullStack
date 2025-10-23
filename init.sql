-- Script d'initialisation pour MariaDB
-- Ce script sera exécuté automatiquement au premier démarrage du conteneur

-- Créer la base de données springboot (déjà créée par les variables d'environnement)
USE springboot;

-- Créer la table Proprietaire
CREATE TABLE IF NOT EXISTS proprietaire (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    prenom VARCHAR(255) NOT NULL
);

-- Créer la table Voiture
CREATE TABLE IF NOT EXISTS voiture (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    marque VARCHAR(255) NOT NULL,
    modele VARCHAR(255) NOT NULL,
    couleur VARCHAR(255) NOT NULL,
    immatricule VARCHAR(255) NOT NULL,
    annee INT NOT NULL,
    prix INT NOT NULL,
    proprietaire_id BIGINT,
    FOREIGN KEY (proprietaire_id) REFERENCES proprietaire(id)
);

-- Insérer des données de test
INSERT INTO proprietaire (nom, prenom) VALUES 
('Hassan', 'Ali'),
('Bani', 'Najat');

INSERT INTO voiture (marque, modele, couleur, immatricule, annee, prix, proprietaire_id) VALUES 
('Toyota', 'Corolla', 'Grise', 'A-1-9090', 2018, 95000, 1),
('Ford', 'Fiesta', 'Rouge', 'A-2-8090', 2015, 90000, 1),
('Honda', 'CRV', 'Bleu', 'A-3-7090', 2016, 140000, 2);
