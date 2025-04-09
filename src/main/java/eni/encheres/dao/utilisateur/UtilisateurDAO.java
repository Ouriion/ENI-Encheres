package eni.encheres.dao.utilisateur;

import eni.encheres.bo.Utilisateur;

import java.util.List;

public interface UtilisateurDAO {

    Utilisateur findUser(String pseudo);
    List<String> getAllUsernames();
    List<String> getAllEmails();
    void insertUser(Utilisateur utilisateur);
    void deleteUser(Long idUtilisateur);
}
