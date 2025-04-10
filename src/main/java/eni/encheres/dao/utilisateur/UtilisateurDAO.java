package eni.encheres.dao.utilisateur;

import eni.encheres.bo.Utilisateur;

import java.util.List;

public interface UtilisateurDAO {

    Utilisateur findUserByPseudo(String pseudo);
    Utilisateur findUserById(long noUtilisateur);
    List<String> getAllUsernames();
    List<String> getAllEmails();
    void insertUser(Utilisateur utilisateur);
    void updateUserCredit(Utilisateur utilisateur);
    void deleteUser(Long idUtilisateur);
    List<Utilisateur> findAll();
}
