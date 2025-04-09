package eni.encheres.bll.utilisateur.impl;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.utilisateur.UtilisateurDAO;
import eni.encheres.exception.BusinessCode;
import eni.encheres.exception.BusinessException;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    private static final String REGEX_USERNAME = "^[a-zA-Z0-9]+$";

    private static final String REGEX_EMAIL = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    private final UtilisateurDAO utilisateurDAO;

    public UtilisateurServiceImpl(UtilisateurDAO utilisateurDAO) {
        this.utilisateurDAO = utilisateurDAO;
    }

    @Override
    public Utilisateur getUser(String pseudo) {
        return utilisateurDAO.findUser(pseudo);
    }

    @Override
    public void createUser(Utilisateur utilisateur, String confirmationMdp) throws BusinessException {
        BusinessException businessException = new BusinessException();
        boolean isValid = true;

        isValid &= checkUsername(utilisateur.getPseudo(), businessException);
        isValid &= checkEmail(utilisateur.getEmail(), businessException);
        isValid &= checkPassword(utilisateur.getMotDePasse(), confirmationMdp, businessException);

        if(isValid) {
            PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
            utilisateur.setMotDePasse(encoder.encode(utilisateur.getMotDePasse()));
            utilisateurDAO.insertUser(utilisateur);
        } else {
            throw businessException;
        }
    }

    @Override
    public void deleteUser(Long idUtilisateur) {
        utilisateurDAO.deleteUser(idUtilisateur);
    }

    private boolean checkUsername(String pseudo, BusinessException businessException) {
        List<String> usernameList = utilisateurDAO.getAllUsernames();

        for (String username : usernameList) {
            if (username.equals(pseudo)) {
                businessException.addKey(BusinessCode.PSEUDO_ALREADY_EXISTS);
                return false;
            }
        }

        if (!pseudo.matches(REGEX_USERNAME)) {
            businessException.addKey(BusinessCode.INVALID_PSEUDO);
            return false;
        }

        return true;
    }

    private boolean checkEmail(String email, BusinessException businessException) {
        List<String> emailList = utilisateurDAO.getAllEmails();

        for (String email1 : emailList) {
            if (email1.equals(email)) {
                businessException.addKey(BusinessCode.EMAIL_ALREADY_EXISTS);
                return false;
            }
        }

        if(!email.matches(REGEX_EMAIL)) {
            businessException.addKey(BusinessCode.INVALID_EMAIL);
            return false;
        }

        return true;
    }

    private boolean checkPassword(String password, String confirmationMdp, BusinessException businessException) {
        if(!password.equals(confirmationMdp)) {
            businessException.addKey(BusinessCode.PASSWORD_NOT_MATCH);
            return false;
        }
        return true;
    }

}
