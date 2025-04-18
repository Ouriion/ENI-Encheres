package eni.encheres.bll.utilisateur.impl;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.CarteBancaire;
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
    public Utilisateur getUserByPseudo(String pseudo) {
        return utilisateurDAO.findUserByPseudo(pseudo);
    }

    @Override
    public Utilisateur getUserById(long noUtilisateur) {
        return utilisateurDAO.findUserById(noUtilisateur);
    }

    @Override
    public Utilisateur getUserByEmail(String email) { return utilisateurDAO.findUserByEmail(email);}

    @Override
    public void sendEmail(String email) {
        Utilisateur utilisateur = getUserByEmail(email);
        if (utilisateur != null) {
            utilisateurDAO.sendEmail(utilisateur.getEmail());
            System.out.println("lien de réinitialisation : http://localhost:8080/reset-password/"+ utilisateur.getNoUtilisateur()+" email envoyé avec succès!");
        }
    }

    @Override
    public void createUser(Utilisateur utilisateur, String confirmationMdp) throws BusinessException {
        BusinessException businessException = new BusinessException();
        boolean isValid = true;

        isValid &= checkUsername(utilisateur.getPseudo(), businessException);
        isValid &= checkEmail(utilisateur.getEmail(), businessException);
        isValid &= checkPassword(utilisateur.getMotDePasse(), confirmationMdp, businessException);
        System.out.println(utilisateur.getMotDePasse());

        if(isValid) {
            PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
            utilisateur.setMotDePasse(encoder.encode(utilisateur.getMotDePasse()));
            utilisateurDAO.insertUser(utilisateur);
        } else {
            throw businessException;
        }
    }

    @Override
    public void updateUser(Utilisateur utilisateur, long  id, String confirmationMdp) throws BusinessException {
        BusinessException businessException = new BusinessException();
        boolean isValid = true;
        isValid &= checkUsernameForUpdate(utilisateur.getPseudo(), id, businessException);
        isValid &= checkEmailForUpdate(utilisateur.getEmail(), id, businessException);
        isValid &= checkPassword(utilisateur.getMotDePasse(), confirmationMdp, businessException);

        if(isValid) {
            PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
            utilisateur.setMotDePasse(encoder.encode(utilisateur.getMotDePasse()));
            utilisateurDAO.updateUser(utilisateur);
        } else {
            throw businessException;
        }
    }

    @Override
    public void updateUserCredit(Utilisateur utilisateur, float nouveauCredit) {
        utilisateur.setCredit(nouveauCredit);
        utilisateurDAO.updateUserCredit(utilisateur);
    }

    @Override
    public void updateUserCreditAfterPaiement(Utilisateur utilisateur, CarteBancaire carteBancaire) throws BusinessException {
        BusinessException businessException = new BusinessException();
        boolean isValid = true;
        isValid &= checkCardNumber(carteBancaire.getNumeroCarte(), businessException);
        isValid &= checkCvv(carteBancaire.getCryptogramme(), businessException);
        isValid &= checkPaymentNotNull((carteBancaire.getMontant()), businessException);

        if(isValid) {
            float nouveauCredit = utilisateur.getCredit() + carteBancaire.getPointsCredites();
            utilisateur.setCredit(nouveauCredit);
            utilisateurDAO.updateUserCredit(utilisateur);
        } else {
            throw businessException;
        }
    }

    @Override
    public void deleteUser(Long idUtilisateur) {
        utilisateurDAO.deleteUser(idUtilisateur);
    }

    @Override
    public void checkActualPassword(long noUtilisateur, String motDePasseActuel) throws BusinessException {
        BusinessException businessException = new BusinessException();
        Utilisateur utilisateurBDD = utilisateurDAO.findUserById(noUtilisateur);
        if(!utilisateurBDD.getMotDePasse().equals(motDePasseActuel)){
            businessException.addKey(BusinessCode.VALIDATION_USER_ACTUAL_PASSWORD_NOT_MATCH);
        }
    }

    @Override
    public void changePassword(Utilisateur utilisateur, String confirmationMdp, Utilisateur userForm) throws BusinessException {
        BusinessException businessException = new BusinessException();
        boolean isValid;
        isValid = checkPassword(userForm.getMotDePasse(), confirmationMdp, businessException);
        if (isValid) {
            PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
            utilisateur.setMotDePasse(encoder.encode(userForm.getMotDePasse()));
            utilisateurDAO.updateUserPassword(utilisateur);
        }
    }

    @Override
    public void desactivateUser(long userId) {
        utilisateurDAO.desactivateUser(userId);
    }

    @Override
    public void reactivateUser(long userId) {
        utilisateurDAO.reactivateUser(userId);
    }

    @Override
    public List<Utilisateur> getAllUsers() {
        return utilisateurDAO.findAll();
    }

    @Override
    public List<Utilisateur> getAllAdmins() {
        return utilisateurDAO.findAllAdmins();
    }

    private boolean checkUsername(String pseudo, BusinessException businessException) {
        List<String> usernameList = utilisateurDAO.getAllUsernames();

        for (String username : usernameList) {
                if (username.equals(pseudo)) {
                    businessException.addKey(BusinessCode.VALIDATION_USER_PSEUDO_ALREADY_EXISTS);
                    return false;
                }
        }

        if (!pseudo.matches(REGEX_USERNAME)) {
            businessException.addKey(BusinessCode.VALIDATION_USER_INVALID_PSEUDO);
            return false;
        }

        return true;
    }

    private boolean checkEmail(String email, BusinessException businessException) {
        List<String> emailList = utilisateurDAO.getAllEmails();

        for (String email1 : emailList) {
                if (email1.equals(email)) {
                    businessException.addKey(BusinessCode.VALIDATION_USER_EMAIL_ALREADY_EXISTS);
                    return false;
                }
        }

        if(!email.matches(REGEX_EMAIL)) {
            businessException.addKey(BusinessCode.VALIDATION_USER_INVALID_EMAIL);
            return false;
        }

        return true;
    }

    private boolean checkPassword(String password, String confirmationMdp, BusinessException businessException) {
        if(!password.equals(confirmationMdp)) {
            businessException.addKey(BusinessCode.VALIDATION_USER_PASSWORD_NOT_MATCH);
            return false;
        }
        return true;
    }

    private boolean checkCardNumber(String numeroCarte, BusinessException businessException) {
        if (numeroCarte.length() != 16) {
            businessException.addKey(BusinessCode.VALIDATION_CARTECREDIT_NUMERO_CARTE);
            return false;
        }
        return true;
    }

    private boolean checkCvv(String cvv, BusinessException businessException) {
        if (cvv.length() != 3) {
            businessException.addKey(BusinessCode.VALIDATION_CARTECREDIT_CRYPTOGRAMME);
            return false;
        }
        return true;
    }

    private boolean checkPaymentNotNull(float montant, BusinessException businessException) {
        if (montant <= 0 ) {
            businessException.addKey(BusinessCode.VALIDATION_CARTECREDIT_MONTANT_NOT_NULL);
            return false;
        }
        return true;
    }

    private boolean checkUsernameForUpdate(String pseudo, Long id, BusinessException businessException) {
        List<Utilisateur> users = utilisateurDAO.findAll();

        for (Utilisateur user : users) {
            if (user.getPseudo().equals(pseudo) && user.getNoUtilisateur() != id) {
                businessException.addKey(BusinessCode.VALIDATION_USER_PSEUDO_ALREADY_EXISTS);
                return false;
            }
        }

        if (!pseudo.matches(REGEX_USERNAME)) {
            businessException.addKey(BusinessCode.VALIDATION_USER_INVALID_PSEUDO);
            return false;
        }

        return true;
    }

    private boolean checkEmailForUpdate(String email, Long id, BusinessException businessException) {
        List<Utilisateur> users = utilisateurDAO.findAll();

        for (Utilisateur user : users) {
            if (user.getEmail().equals(email) && user.getNoUtilisateur() != id) {
                businessException.addKey(BusinessCode.VALIDATION_USER_EMAIL_ALREADY_EXISTS);
                return false;
            }
        }

        if(!email.matches(REGEX_EMAIL)) {
            businessException.addKey(BusinessCode.VALIDATION_USER_INVALID_EMAIL);
            return false;
        }

        return true;
    }

}
