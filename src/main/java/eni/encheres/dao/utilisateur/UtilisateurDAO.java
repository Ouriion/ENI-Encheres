package eni.encheres.dao.utilisateur;

import eni.encheres.bo.Utilisateur;

import java.util.List;
import java.util.Map;

public interface UtilisateurDAO {

    Utilisateur findUserByPseudo(String pseudo);
    Utilisateur findUserById(long noUtilisateur);
    List<String> getAllUsernames();
    List<String> getAllEmails();
    List<Long> getUserIdByUsername(String pseudo);
    void insertUser(Utilisateur utilisateur);
    void updateUserCredit(Utilisateur utilisateur);
    void updateUser(Utilisateur utilisateur);
    void deleteUser(Long idUtilisateur);
    void desactivateUser(long userId);
    void reactivateUser(long userId);
    List<Utilisateur> findAll();

}
