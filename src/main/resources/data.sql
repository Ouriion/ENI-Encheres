USE ENCHERES;

    --------- SUPPRESSION DES TABLES ----------

-- Suppression des contraintes de clés étrangères
ALTER TABLE ARTICLES_VENDUS DROP CONSTRAINT IF EXISTS ventes_utilisateur_fk;
ALTER TABLE ARTICLES_VENDUS DROP CONSTRAINT IF EXISTS articles_vendus_categories_fk;
ALTER TABLE RETRAITS DROP CONSTRAINT IF EXISTS retraits_articles_vendus_fk;
ALTER TABLE ENCHERES DROP CONSTRAINT IF EXISTS encheres_articles_vendus_fk;
ALTER TABLE ARTICLES_VENDUS DROP CONSTRAINT IF EXISTS encheres_utilisateur_fk;

-- Suppression des tables
DROP TABLE IF EXISTS ENCHERES;
DROP TABLE IF EXISTS RETRAITS;
DROP TABLE IF EXISTS ARTICLES_VENDUS;
DROP TABLE IF EXISTS UTILISATEURS;
DROP TABLE IF EXISTS CATEGORIES;

    --------- CREATION DES TABLES ----------

CREATE TABLE CATEGORIES (
    no_categorie   INTEGER IDENTITY(1,1) NOT NULL CONSTRAINT categorie_pk PRIMARY KEY,
    libelle        VARCHAR(250) NOT NULL
);

CREATE TABLE ENCHERES (
    no_utilisateur   INTEGER NOT NULL,
    no_article       INTEGER NOT NULL,
    date_enchere     datetime NOT NULL,
    montant_enchere  INTEGER NOT NULL,
    constraint enchere_pk PRIMARY KEY (no_utilisateur, no_article)
);

CREATE TABLE RETRAITS (
    no_article         INTEGER NOT NULL CONSTRAINT retrait_pk PRIMARY KEY,
    rue              VARCHAR(250) NOT NULL,
    code_postal      VARCHAR(5) NOT NULL,
    ville            VARCHAR(250) NOT NULL
);

CREATE TABLE UTILISATEURS (
    no_utilisateur   INTEGER IDENTITY(1,1) NOT NULL CONSTRAINT utilisateur_pk PRIMARY KEY,
    pseudo           VARCHAR(250) NOT NULL,
    nom              VARCHAR(250) NOT NULL,
    prenom           VARCHAR(250) NOT NULL,
    email            VARCHAR(250) NOT NULL,
    telephone        VARCHAR(10),
    rue              VARCHAR(250) NOT NULL,
    code_postal      VARCHAR(5) NOT NULL,
    ville            VARCHAR(250) NOT NULL,
    mot_de_passe     VARCHAR(255) NOT NULL,
    credit           INTEGER NOT NULL,
    administrateur   bit NOT NULL
);

CREATE TABLE ARTICLES_VENDUS (
    no_article                    INTEGER IDENTITY(1,1) NOT NULL CONSTRAINT articles_vendus_pk PRIMARY KEY,
    nom_article                   VARCHAR(30) NOT NULL,
    description                   VARCHAR(300) NOT NULL,
    date_debut_encheres           DATE NOT NULL,
    date_fin_encheres             DATE NOT NULL,
    prix_initial                  INTEGER,
    prix_vente                    INTEGER,
    no_utilisateur                INTEGER NOT NULL,
    no_categorie                  INTEGER NOT NULL
);

ALTER TABLE ARTICLES_VENDUS
    ADD CONSTRAINT encheres_utilisateur_fk FOREIGN KEY ( no_utilisateur ) REFERENCES UTILISATEURS ( no_utilisateur )
        ON DELETE NO ACTION
        ON UPDATE no action

ALTER TABLE ENCHERES
    ADD CONSTRAINT encheres_articles_vendus_fk FOREIGN KEY ( no_article )
        REFERENCES ARTICLES_VENDUS ( no_article )
        ON DELETE NO ACTION
        ON UPDATE no action

ALTER TABLE RETRAITS
    ADD CONSTRAINT retraits_articles_vendus_fk FOREIGN KEY ( no_article )
        REFERENCES ARTICLES_VENDUS ( no_article )
        ON DELETE NO ACTION
        ON UPDATE no action

ALTER TABLE ARTICLES_VENDUS
    ADD CONSTRAINT articles_vendus_categories_fk FOREIGN KEY ( no_categorie )
        REFERENCES categories ( no_categorie )
        ON DELETE NO ACTION
        ON UPDATE no action

ALTER TABLE ARTICLES_VENDUS
    ADD CONSTRAINT ventes_utilisateur_fk FOREIGN KEY ( no_utilisateur )
        REFERENCES utilisateurs ( no_utilisateur )
        ON DELETE NO ACTION
        ON UPDATE no action

    ------- INSERTION DE DONNEES -------


-- NB : Les mots de passe sont password

INSERT INTO UTILISATEURS (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur)

VALUES ('admin', 'Mouse', 'Minnie', 'minnie.mouse@disney.com', '0123456789', '1 rue de Paris', '75001', 'Paris',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 1),
       ('user', 'Mouse', 'Mickey', 'mickey.mouse@disney.com', '0123456789', '1 rue de Brest', '29200', 'Brest',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 0);

INSERT INTO CATEGORIES (libelle) VALUES ('Informatique'), ('Ameublement'), ('Vêtement'), ('Sport&Loisirs');

INSERT INTO ARTICLES_VENDUS (nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, prix_vente, no_utilisateur, no_categorie)
VALUES
    ('Télévision 4K', 'Télévision LED 55 pouces, résolution 4K.', '2023-10-01', '2025-04-25', 500, NULL, 1, 1),
    ('T-shirt en coton', 'T-shirt 100% coton, taille M.', '2023-10-05', '2025-05-02', 20, NULL, 1, 3),
    ('Canapé en cuir', 'Canapé 3 places en cuir véritable.', '2023-10-03', '2025-04-19', 800, NULL, 2, 2),
    ('Jeu de société', 'Jeu de société pour toute la famille.', '2023-10-07', '2025-04-09', 30, NULL, 2, 4),
    ('Vélo de montagne', 'Vélo tout terrain en excellent état.', '2023-09-01', '2025-09-10', 300, NULL, 1, 4),
    ('Montre connectée', 'Montre avec suivi dactivité et notifications.', '2023-09-05', '2025-04-30', 150, NULL, 1, 1),
    ('Chaise de bureau', 'Chaise ergonomique pour le télétravail.', '2023-09-10', '2025-04-12', 80, NULL, 2, 2),
    ('Console de jeux', 'Console de jeux dernière génération.', '2023-09-12', '2025-05-02', 400, NULL, 2, 1);

INSERT INTO ARTICLES_VENDUS (nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, prix_vente, no_utilisateur, no_categorie) VALUES
                                                                                                                                                           ('Ordinateur Portable', 'Ordinateur portable dernière génération', '2025-04-20', '2025-04-30', 500, NULL, 1, 1), -- Informatique (Enchère à venir)
                                                                                                                                                           ('Smartphone', 'Smartphone avec écran OLED', '2025-04-05', '2025-04-15', 400, NULL, 1, 1), -- Informatique (Enchère en cours)
                                                                                                                                                           ('Table de Salle à Manger', 'Table en bois massif, 6 places', '2025-03-10', '2025-03-20', 600, NULL, 1, 2), -- Ameublement (Enchère terminée)
                                                                                                                                                           ('Jean Slim', 'Jean slim fit, taille L', '2025-04-12', '2025-04-22', 40, NULL, 2, 3), -- Vêtement (Enchère en cours)
                                                                                                                                                           ('Raquette de Tennis', 'Raquette de tennis en excellent état', '2025-04-01', '2025-04-11', 80, NULL, 2, 4), -- Sport&Loisirs (Enchère terminée)
                                                                                                                                                           ('Imprimante 3D', 'Imprimante 3D pour les passionnés', '2025-03-28', '2025-04-07', 700, NULL, 1, 1), -- Informatique (Enchère terminée)
                                                                                                                                                           ('Canapé Convertible', 'Canapé convertible, très confortable', '2025-03-05', '2025-03-15', 400, NULL, 1, 2), -- Ameublement (Enchère terminée)
                                                                                                                                                           ('Sweat à Capuche', 'Sweat à capuche, taille S', '2025-04-14', '2025-04-24', 30, NULL, 2, 3), -- Vêtement (Enchère en cours)
                                                                                                                                                           ('Tapis de Yoga', 'Tapis de yoga antidérapant', '2025-03-20', '2025-03-30', 25, NULL, 2, 4); -- Sport&Loisirs (Enchère terminée)


INSERT INTO ARTICLES_VENDUS (nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, prix_vente, no_utilisateur, no_categorie) VALUES
                                                                                                                                                           ('Ordinateur Portable', 'Ordinateur portable dernière génération', '2025-04-20', '2025-04-30', 500, NULL, 1, 1), -- Informatique (Enchère à venir)
                                                                                                                                                           ('Smartphone', 'Smartphone avec écran OLED', '2025-04-05', '2025-04-15', 400, NULL, 1, 1), -- Informatique (Enchère en cours)
                                                                                                                                                           ('Table de Salle à Manger', 'Table en bois massif, 6 places', '2025-03-10', '2025-03-20', 600, NULL, 1, 2), -- Ameublement (Enchère terminée)
                                                                                                                                                           ('Jean Slim', 'Jean slim fit, taille L', '2025-04-12', '2025-04-22', 40, NULL, 2, 3), -- Vêtement (Enchère en cours)
                                                                                                                                                           ('Raquette de Tennis', 'Raquette de tennis en excellent état', '2025-04-01', '2025-04-11', 80, NULL, 2, 4), -- Sport&Loisirs (Enchère terminée)
                                                                                                                                                           ('Imprimante 3D', 'Imprimante 3D pour les passionnés', '2025-03-28', '2025-04-07', 700, NULL, 1, 1), -- Informatique (Enchère terminée)
                                                                                                                                                           ('Canapé Convertible', 'Canapé convertible, très confortable', '2025-03-05', '2025-03-15', 400, NULL, 1, 2), -- Ameublement (Enchère terminée)
                                                                                                                                                           ('Sweat à Capuche', 'Sweat à capuche, taille S', '2025-04-14', '2025-04-24', 30, NULL, 2, 3), -- Vêtement (Enchère en cours)
                                                                                                                                                           ('Tapis de Yoga', 'Tapis de yoga antidérapant', '2025-03-20', '2025-03-30', 25, NULL, 2, 4); -- Sport&Loisirs (Enchère terminée)


INSERT INTO ARTICLES_VENDUS (nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, prix_vente, no_utilisateur, no_categorie) VALUES
                                                                                                                                                           ('Ordinateur Portable', 'Ordinateur portable dernière génération', '2025-04-20', '2025-04-30', 500, NULL, 1, 1), -- Informatique (Enchère à venir)
                                                                                                                                                           ('Smartphone', 'Smartphone avec écran OLED', '2025-04-05', '2025-04-15', 400, NULL, 1, 1), -- Informatique (Enchère en cours)
                                                                                                                                                           ('Table de Salle à Manger', 'Table en bois massif, 6 places', '2025-03-10', '2025-03-20', 600, NULL, 1, 2), -- Ameublement (Enchère terminée)
                                                                                                                                                           ('Jean Slim', 'Jean slim fit, taille L', '2025-04-12', '2025-04-22', 40, NULL, 2, 3), -- Vêtement (Enchère en cours)
                                                                                                                                                           ('Raquette de Tennis', 'Raquette de tennis en excellent état', '2025-04-01', '2025-04-11', 80, NULL, 2, 4), -- Sport&Loisirs (Enchère terminée)
                                                                                                                                                           ('Imprimante 3D', 'Imprimante 3D pour les passionnés', '2025-03-28', '2025-04-07', 700, NULL, 1, 1), -- Informatique (Enchère terminée)
                                                                                                                                                           ('Canapé Convertible', 'Canapé convertible, très confortable', '2025-03-05', '2025-03-15', 400, NULL, 1, 2), -- Ameublement (Enchère terminée)
                                                                                                                                                           ('Sweat à Capuche', 'Sweat à capuche, taille S', '2025-04-14', '2025-04-24', 30, NULL, 2, 3), -- Vêtement (Enchère en cours)
                                                                                                                                                           ('Tapis de Yoga', 'Tapis de yoga antidérapant', '2025-03-20', '2025-03-30', 25, NULL, 2, 4); -- Sport&Loisirs (Enchère terminée)

IF (COL_LENGTH('UTILISATEURS', 'actif') IS NULL)
ALTER TABLE UTILISATEURS
    ADD actif bit NOT NULL DEFAULT 1;

INSERT INTO RETRAITS (no_article, rue, code_postal, ville)
VALUES
    (1, '1 rue de Paris', '75001', 'Paris'),
    (2, '1 rue de Paris', '75001', 'Paris'),
    (3, '1 rue de Brest', '29200', 'Brest'),
    (4, '1 rue de Brest', '29200', 'Brest'),
    (5, '1 rue de Paris', '75001', 'Paris'),
    (6, '1 rue de Paris', '75001', 'Paris'),
    (7, '1 rue de Brest', '29200', 'Brest'),
    (8, '1 rue de Brest', '29200', 'Brest');

INSERT INTO ENCHERES (no_utilisateur, no_article, date_enchere, montant_enchere)
VALUES
    (2, 5, '2023-10-03 11:00:00', 600),
    (2, 6, '2023-10-08 14:00:00', 50),
    (1, 4, '2023-10-09 15:00:00', 35);

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 5) IS NULL
UPDATE ARTICLES_VENDUS SET prix_vente = 600 WHERE no_article = 5;

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 6) IS NULL
                                           UPDATE ARTICLES_VENDUS SET prix_vente = 50, prix_initial = 30 WHERE no_article = 6;

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 4) IS NULL
                                           UPDATE ARTICLES_VENDUS SET prix_vente = 35 WHERE no_article = 4;

