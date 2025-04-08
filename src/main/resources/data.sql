USE ENCHERES;

    -- Les mot de passe sont password

-- Vérifier si l'utilisateur admin existe déjà avant de l'ajouter
IF NOT EXISTS (SELECT 1 FROM UTILISATEURS WHERE pseudo = 'admin')
    INSERT INTO UTILISATEURS (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur)
    VALUES ('admin', 'Doe', 'John', 'john.doe@example.com', '0123456789', '123 Rue Exemple', '75001', 'Paris',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 1);

-- Vérifier si l'utilisateur user existe déjà avant de l'ajouter
IF NOT EXISTS (SELECT 1 FROM UTILISATEURS WHERE pseudo = 'user')
    INSERT INTO UTILISATEURS (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur)
    VALUES ('user', 'Doe', 'John', 'john.doe@example.com', '0123456789', '123 Rue Exemple', '75001', 'Paris',  '{bcrypt}$2a$12$pvzOYrDqWd5RVsy3U5hqeeWjVp0RIo3rS1QeubDP0IQHkT01aaC3.', 100, 0);