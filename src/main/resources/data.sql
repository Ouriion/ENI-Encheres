USE ENCHERES;

    --------- SUPPRESSION DES TABLES ----------

DROP TABLE IF EXISTS ENCHERES;
DROP TABLE IF EXISTS RETRAITS;
DROP TABLE IF EXISTS ARTICLES_VENDUS;
DROP TABLE IF EXISTS CATEGORIES;
DROP TABLE IF EXISTS UTILISATEURS_MESSAGES;
DROP TABLE IF EXISTS UTILISATEURS;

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
    etat_vente                    VARCHAR(250),
    prix_vente                    INTEGER,
    no_utilisateur                INTEGER NOT NULL,
    no_categorie                  INTEGER NOT NULL
);

CREATE TABLE UTILISATEURS_MESSAGES (
    id                             INTEGER IDENTITY(1,1) NOT NULL CONSTRAINT messages_pk PRIMARY KEY,
    from_no_utilisateur            INTEGER NOT NULL,
    to_no_utilisateur              INTEGER NOT NULL,
    lu                             bit NOT NULL DEFAULT '0',
    date_envoi                     DATETIME2 NOT NULL,
    message                        VARCHAR(MAX) NOT NULL,
    sujet                          VARCHAR(50) NOT NULL
);

IF (COL_LENGTH('UTILISATEURS', 'actif') IS NULL)
ALTER TABLE UTILISATEURS
    ADD actif bit NOT NULL DEFAULT 1;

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

ALTER TABLE UTILISATEURS_MESSAGES
    ADD CONSTRAINT messages_from_utilisateur_fk FOREIGN KEY ( from_no_utilisateur ) REFERENCES UTILISATEURS ( no_utilisateur )
        ON DELETE NO ACTION
        ON UPDATE no action

ALTER TABLE UTILISATEURS_MESSAGES
    ADD CONSTRAINT messages_to_utilisateur_fk FOREIGN KEY ( to_no_utilisateur ) REFERENCES UTILISATEURS ( no_utilisateur )
        ON DELETE NO ACTION
        ON UPDATE no action

    ------- INSERTION DE DONNEES -------


-- NB : Les mots de passe sont password

INSERT INTO UTILISATEURS (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur)
VALUES ('admin', 'Mouse', 'Minnie', 'minnie.mouse@disney.com', '0123456789', '29 rue de Cendrillon', '75001', 'Paris',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 1),
       ('mickey', 'Mouse', 'Mickey', 'mickey.mouse@disney.com', '0123456789', '9 allée des Sept Nains', '29200', 'Brest',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 0),
       ('donald', 'Donald', 'Duck', 'donald.duck@disney.com', '0123456789', '124 Boulevard de Mufasa', '29200', 'Brest',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 0),
       ('dingo', 'Goof', 'Dingo', 'dingo.goof@disney.com', '0123456789', '48 rue de la Belle', '75001', 'Paris', '{bcrypt}$2y$10$SLj/wrJQWR7NICHFBvabDOU3hJgiDH4IevUQpUm5hn53mtrBwic9y', 100, 0);

INSERT INTO CATEGORIES (libelle) VALUES ('Informatique'), ('Ameublement'), ('Vêtement'), ('Sport&Loisirs');

INSERT INTO ARTICLES_VENDUS (nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, etat_vente, prix_vente, no_utilisateur, no_categorie)
VALUES
    ('Télévision 4K', 'Télévision LED 55 pouces, résolution 4K.', '2025-04-20', '2025-04-25', 500, 'en cours', NULL, 1, 1),
    ('T-shirt en coton', 'T-shirt 100% coton, taille M.', '2023-10-05', '2025-05-02', 20, 'en cours', NULL, 1, 3),
    ('Canapé en cuir', 'Canapé 3 places en cuir véritable.', '2023-10-03', '2025-04-19', 800, 'en cours', NULL, 2, 2),
    ('Jeu de société', 'Jeu de société pour toute la famille.', '2023-10-07', '2025-04-09', 30, 'en cours', NULL, 2, 4),
    ('Vélo de montagne', 'Vélo tout terrain en excellent état.', '2023-09-01', '2025-09-10', 300, 'en cours', NULL, 1, 4),
    ('Montre connectée', 'Montre avec suivi dactivité et notifications.', '2023-09-05', '2025-04-30', 150, 'en cours', NULL, 1, 1),
    ('Chaise de bureau', 'Chaise ergonomique pour le télétravail.', '2023-09-10', '2025-04-12', 80, 'en cours', NULL, 2, 2),
    ('Console de jeux', 'Console de jeux dernière génération.', '2023-09-12', '2025-05-02', 400, 'en cours', NULL, 2, 1),
    ('Table de Salle à Manger', 'Table en bois massif, 6 places.', '2025-06-12', '2025-06-19', 250, 'en cours', NULL, 2, 2),
    ('Pantalon de Sport', 'Pantalon de sport, taille L.', '2025-06-05', '2025-06-12', 30, 'en cours', NULL, 2, 3),
    ('Tennis de Table', 'Table de tennis de table pliable.', '2025-06-15', '2025-06-22', 150, 'en cours', NULL, 2, 4),
    ('Smartphone', 'Smartphone de marque Z, 128 Go.', '2025-06-20', '2025-06-27', 600, 'en cours', NULL, 2, 1),
    ('Canapé Convertible', 'Canapé convertible en tissu, couleur gris.', '2025-06-10', '2025-06-17', 400, 'en cours', NULL, 2, 2),
    ('Tente de Camping', 'Tente 4 places, imperméable.', '2025-06-15', '2025-06-22', 80, 'en cours', NULL, 2, 4),
    ('Casque Audio', 'Casque audio sans fil, réduction de bruit.', '2025-06-20', '2025-06-27', 100, 'en cours', NULL, 2, 1),
    ('Bureau en Bois', 'Bureau en bois avec tiroirs.', '2025-06-12', '2025-06-19', 200, 'en cours', NULL, 2, 2);

INSERT INTO RETRAITS (no_article, rue, code_postal, ville)
VALUES
    (1, '59 rue de la Télévision', '75001', 'Paris'),
    (2, '13 rue du T-Shirt', '75001', 'Paris'),
    (3, '15 rue du Canapé', '29200', 'Brest'),
    (4, '91 rue du Jeu-Vidéo', '29200', 'Brest'),
    (5, '53 rue du Vélo', '75001', 'Paris'),
    (6, '21 rue de la Montre', '75001', 'Paris'),
    (7, '153 rue de la Chaise', '29200', 'Brest'),
    (8, '152 rue de la Console', '29200', 'Brest'),
    (9, '987 Chemin des Tables', '69006', 'Lyon'),            -- Table de Salle à Manger
    (10, '135 Rue du Sport', '13007', 'Marseille'),            -- Pantalon de Sport
    (12, '246 Avenue des Loisirs', '31008', 'Toulouse'),       -- Tennis de Table
    (13, '369 Rue des Smartphones', '75009', 'Paris'),         -- Smartphone
    (14, N'147 Boulevard des Canapés', '69010', 'Lyon'),      -- Canapé Convertible
    (15, '369 Chemin des Tentes', '31012', 'Toulouse'),       -- Tente de Camping
    (16, '159 Rue des Casques', '75013', 'Paris');

INSERT INTO ENCHERES (no_utilisateur, no_article, date_enchere, montant_enchere)
VALUES
    (2, 5, '2023-10-03 11:00:00', 600),
    (2, 6, '2023-10-08 14:00:00', 50),
    (1, 4, '2023-10-09 15:00:00', 35),
    (3, 6, '2025-04-10 15:00:00', 40);

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 5) IS NULL
UPDATE ARTICLES_VENDUS SET prix_vente = 600 WHERE no_article = 5;

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 6) IS NULL
                                           UPDATE ARTICLES_VENDUS SET prix_vente = 50, prix_initial = 30 WHERE no_article = 6;

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 4) IS NULL
                                           UPDATE ARTICLES_VENDUS SET prix_vente = 35 WHERE no_article = 4;

INSERT INTO UTILISATEURS_MESSAGES (from_no_utilisateur, to_no_utilisateur, date_envoi, message, sujet)
VALUES
    (1, 2, '2025-04-10 15:00:00', N'Bonjour,
Vous vendez un canapé en cuir. Vendez-vous aussi un fauteuil ?', N'Canapé en cuir'),
    (2, 1, '2025-04-10 15:30:00', N'Bonjour, Non pas pour le moment. Mais je vends une chaise de bureau.', N'Re : Canapé en cuir'),
    (3, 2, GETDATE(), 'Lorem ipsum dolor sit amet, consectetur adipiscing elit. Curabitur nisi sem, efficitur a consectetur at, feugiat vitae urna. Cras egestas ex id accumsan porta. Nunc venenatis velit ac faucibus suscipit. Quisque sit amet lacus dictum, finibus lectus eu, consequat leo. In vehicula orci id accumsan consequat. Ut rhoncus lacus a justo ultrices pellentesque. Phasellus placerat vel urna sit amet commodo. Maecenas cursus tellus purus, a varius ex porta quis. Ut ullamcorper, sem et lacinia tempor, magna ipsum porttitor ipsum, at volutpat enim metus nec nulla. Fusce venenatis ac ex at facilisis. Donec nibh risus, euismod ac euismod vitae, dapibus a quam. Ut sit amet aliquam orci, consequat elementum felis. Quisque at tortor ut dolor ornare molestie et nec augue. Integer luctus vel nibh vel viverra. Proin efficitur iaculis orci ac dapibus.
Donec feugiat eros turpis, a consectetur eros ornare nec. Etiam egestas tristique nisl non pretium. Cras iaculis sapien ac semper interdum. Duis ultrices viverra diam, sed laoreet urna malesuada sit amet. Curabitur sit amet fermentum erat, a faucibus eros. Vivamus fermentum sollicitudin eros pulvinar maximus. Nam pretium dignissim fringilla. Nunc faucibus ex vitae orci dignissim, a cursus turpis vestibulum. Sed urna tellus, gravida eu ex at, finibus scelerisque neque. Morbi in tellus consequat, dignissim ligula nec, gravida urna. Suspendisse tincidunt ultrices quam, sed commodo elit tempus ac. ', 'Eiusmod quas libero');

UPDATE UTILISATEURS_MESSAGES SET lu = 1 WHERE sujet = 'Canapé en cuir';