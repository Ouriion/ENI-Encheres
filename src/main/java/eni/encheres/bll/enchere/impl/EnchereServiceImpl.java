package eni.encheres.bll.enchere.impl;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.enchere.EnchereService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Enchere;
import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.encheres.EnchereDAO;
import eni.encheres.dto.EncherisseurDTO;
import eni.encheres.exception.BusinessCode;
import eni.encheres.exception.BusinessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnchereServiceImpl implements EnchereService {

    private final EnchereDAO enchereDAO;
    private final UtilisateurService utilisateurService;
    private final ArticleVenduService articleVenduService;

    public EnchereServiceImpl(EnchereDAO enchereDAO, UtilisateurService utilisateurService, ArticleVenduService articleVenduService) {
        this.enchereDAO = enchereDAO;
        this.utilisateurService = utilisateurService;
        this.articleVenduService = articleVenduService;
    }

    @Override
    @Transactional
    public void createEnchere(Enchere enchere, float minValue) throws BusinessException {
        BusinessException businessException = new BusinessException();
        boolean isValid = true;

        isValid &= checkUserPoints(enchere.getUtilisateur().getCredit(), enchere.getMontantEnchere(), businessException);
        isValid &= checkMontantEnchere(enchere.getMontantEnchere(), minValue, businessException);

        if (isValid) {
             // recupere la dernière enchere la plus haute pour cet article
            Enchere previousEnchere = getHighestPriceByNoArticle(enchere.getArticleVendu().getNoArticle());

            if (previousEnchere != null) {
                float creditActuel = previousEnchere.getUtilisateur().getCredit();
                float montantEnchere = previousEnchere.getMontantEnchere();

                // Maj du crédit de l'utilisateur qui avait fait l'enchère la plus haute : le recréditer des points qu'il avait enchéris
                utilisateurService.updateUserCredit(previousEnchere.getUtilisateur(), creditActuel + montantEnchere);
            }

             // Maj du crédit du nouvel enchéreur
            float creditActuel = enchere.getUtilisateur().getCredit();
            float montantEnchere = enchere.getMontantEnchere();
            utilisateurService.updateUserCredit(enchere.getUtilisateur(), creditActuel - montantEnchere);

             // Ajout de l'enchere en BDD
            enchereDAO.insertEnchere(enchere);

            // Mise à jour du prix de l'article par rapport au prix de l'enchère
            enchere.getArticleVendu().setPrixVente(enchere.getMontantEnchere());

            // Maj du prix_vente de l'article
            articleVenduService.updatePrixVente(enchere.getArticleVendu());
        } else {
            throw businessException;
        }

    }

    private boolean checkUserPoints(float credit, float montantEnchere, BusinessException businessException) {
        if ((credit - montantEnchere) < 0) {
            businessException.addKey(BusinessCode.VALIDATION_ENCHERE_NOT_ENOUGH_CREDIT);
            return false;
        }
        return true;
    }

    private boolean checkMontantEnchere(float montantEnchere, float prixEnchereMin, BusinessException businessException) {
        if(montantEnchere < prixEnchereMin) {
            businessException.addKey(BusinessCode.VALIDATION_ENCHERE_UNDER_MINIMAL_PRICE);
            return false;
        }
        return true;
    }

    @Override
    public Enchere getHighestPriceByNoArticle(Long noArticle) {
        Enchere enchere = enchereDAO.getHigherPriceByNoArticle(noArticle);
        if(enchere != null) {
            Utilisateur user = utilisateurService.getUserById(enchere.getUtilisateur().getNoUtilisateur());
            enchere.setUtilisateur(user);
        }
        return enchere;
    }

    @Override
    public void supprimerEncheresEnCoursParEnchereur(long userId) {
        enchereDAO.deleteOngoingEncheresByEnchereur(userId);
    }

    @Override
    public void supprimerToutesEncheresParEnchereur(long userId) {
        enchereDAO.deleteAllEncheresByEnchereur(userId);
    }

    @Override
    public void supprimerToutesEncheresParVendeur(long noArticle) {
        enchereDAO.deleteAllEncheresByVendeur(noArticle);
    }

    @Override
    public List<EncherisseurDTO> consulterTousEncherisseursParIdArticle(long idArticle) {
        return enchereDAO.selectEncherisseurDTO(idArticle);
    }
}
