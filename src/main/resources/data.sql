USE ENCHERES;

    ------- UTILISATEURS -----

-- Les mot de passe sont password

-- Vérifier si l'utilisateur admin existe déjà avant de l'ajouter
IF NOT EXISTS (SELECT 1 FROM UTILISATEURS WHERE pseudo = 'admin')
    INSERT INTO UTILISATEURS (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur)
    VALUES ('admin', 'Doe', 'John', 'john.doe@example.com', '0123456789', '123 Rue Exemple', '75001', 'Paris',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 1);

-- Vérifier si l'utilisateur user existe déjà avant de l'ajouter
IF NOT EXISTS (SELECT 1 FROM UTILISATEURS WHERE pseudo = 'user')
    INSERT INTO UTILISATEURS (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur)
    VALUES ('user', 'Doe', 'John', 'john.doe@example.com', '0123456789', '123 Rue Exemple', '75001', 'Paris',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 0);

   ---------- ARTICLES VENDUS ----------

--- NB : Certains scripts peuvent donner des erreurs de type "ne respecte pas la règle de clé étrangère..." :
--- Il suffit de modifier les id utilisés comme clé étrangères dans les INSERT par rapport aux valeurs des id présent dans votre BDD
--- (notamment no_utilisateur et no_article)

IF (SELECT COUNT(*) FROM CATEGORIES) < 4
    INSERT INTO CATEGORIES (libelle) VALUES ('Informatique'), ('Ameublement'), ('Vêtement'), ('Sport&Loisirs');

IF (SELECT COUNT(*) FROM ARTICLES_VENDUS) < 4
    INSERT INTO ARTICLES_VENDUS (nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, prix_vente, no_utilisateur, no_categorie)
    VALUES
        ('Télévision 4K', 'Télévision LED 55 pouces, résolution 4K.', '2023-10-01', '2023-10-10', 500, NULL, 1, 1),
        ('T-shirt en coton', 'T-shirt 100% coton, taille M.', '2023-10-05', '2023-10-15', 20, NULL, 1, 2),
        ('Canapé en cuir', 'Canapé 3 places en cuir véritable.', '2023-10-03', '2023-10-12', 800, NULL, 2, 3),
        ('Jeu de société', 'Jeu de société pour toute la famille.', '2023-10-07', '2023-10-17', 30, NULL, 2, 4);

-- Mettre à jour les dates de fin des enchères
UPDATE ARTICLES_VENDUS
SET date_fin_encheres = DATEADD(DAY, ABS(CHECKSUM(NEWID()) % 10), DATEADD(DAY, -1, GETDATE()))
WHERE date_fin_encheres < DATEADD(DAY, -1, GETDATE())
   OR date_fin_encheres > DATEADD(DAY, 20, GETDATE());

-- Un article pas encore mis en vente
UPDATE ARTICLES_VENDUS SET date_debut_encheres = DATEADD(DAY, 1, GETDATE()) WHERE no_article = 6;
-- Un article dont la vente est finie
UPDATE ARTICLES_VENDUS SET date_fin_encheres = DATEADD(DAY, -1, GETDATE()) WHERE no_article = 3;


IF (SELECT COUNT(*) FROM ARTICLES_VENDUS) < 6
    INSERT INTO ARTICLES_VENDUS (nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, prix_vente, no_utilisateur, no_categorie)
    VALUES
        ('Vélo de montagne', 'Vélo tout terrain en excellent état.', '2023-09-01', '2023-09-10', 300, NULL, 1, 1),
        ('Montre connectée', 'Montre avec suivi dactivité et notifications.', '2023-09-05', '2023-09-15', 150, NULL, 1, 1),
        ('Chaise de bureau', 'Chaise ergonomique pour le télétravail.', '2023-09-10', '2023-09-20', 80, NULL, 2, 3),
        ('Console de jeux', 'Console de jeux dernière génération.', '2023-09-12', '2023-09-22', 400, NULL, 2, 1);

IF (COL_LENGTH('UTILISATEURS', 'actif') IS NULL)
    ALTER TABLE UTILISATEURS
    ADD actif bit NOT NULL DEFAULT 1;
    
IF (SELECT COUNT(*) FROM RETRAITS) < 8
    INSERT INTO RETRAITS (no_article, rue, code_postal, ville)
    VALUES
        (1, '1 rue de Paris', '75001', 'Paris'),
        (2, '2 rue de Lyon', '69001', 'Lyon'),
        (3, '3 rue de Marseille', '13001', 'Marseille'),
        (4, '4 rue de Lille', '59000', 'Lille'),
        (5, '1 rue de Paris', '75001', 'Paris'),
        (6, '2 rue de Lyon', '69001', 'Lyon'),
        (7, '3 rue de Marseille', '13001', 'Marseille'),
        (8, '4 rue de Lille', '59000', 'Lille');

IF (SELECT COUNT(*) FROM ENCHERES) < 4
    INSERT INTO ENCHERES (no_utilisateur, no_article, date_enchere, montant_enchere)
    VALUES
        (1, 5, '2023-10-02 10:00:00', 550),
        (2, 5, '2023-10-03 11:00:00', 600),
        (2, 6, '2023-10-06 12:00:00', 25),
        (1, 6, '2023-10-08 14:00:00', 50),
        (2, 4, '2023-10-09 15:00:00', 35);

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 5) < 600
                                           UPDATE ARTICLES_VENDUS SET prix_vente = 600 WHERE no_article = 5;

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 6) < 50
                                           UPDATE ARTICLES_VENDUS SET prix_vente = 50, prix_initial = 30 WHERE no_article = 5;

IF (SELECT prix_vente FROM ARTICLES_VENDUS WHERE no_article = 4) < 35
                                           UPDATE ARTICLES_VENDUS SET prix_vente = 35 WHERE no_article = 5;
