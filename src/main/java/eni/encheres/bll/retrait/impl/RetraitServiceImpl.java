package eni.encheres.bll.retrait.impl;

import eni.encheres.bll.retrait.RetraitService;
import eni.encheres.bo.Retrait;
import eni.encheres.dao.retrait.RetraitDAO;
import eni.encheres.exception.BusinessCode;
import eni.encheres.exception.BusinessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RetraitServiceImpl implements RetraitService {

    private final RetraitDAO retraitDAO;

    public RetraitServiceImpl(RetraitDAO retraitDAO) {
        this.retraitDAO = retraitDAO;
    }

    @Override
    public void creerRetrait(Retrait retrait, long noArticle) {
        retraitDAO.create(retrait, noArticle);
    }

    @Override
    public void supprimerRetraitsEnCoursParVendeur(long userId) {
        retraitDAO.deleteOngoingByVendeur(userId);
    }

    @Override
    public void supprimerRetraitParNoArticle(long idArticleVendu) {
        retraitDAO.deleteByNumArticle(idArticleVendu);
    }

    @Override
    public Retrait consulterRetraitParNoArticle(long noArticle) {
        return retraitDAO.read(noArticle);
    }

    @Override
    public List<Retrait> consulterRetraits() {
        return retraitDAO.findAll();
    }

    @Override
    public void updateRetrait(Retrait retrait, long idArticle) {
        retraitDAO.updateRetrait(retrait, idArticle);
    }

    @Override
    public void supprimerTousRetraitsParVendeur(long userId) {
        retraitDAO.deleteAllByVendeur(userId);
    }

    @Override
    public boolean validerRetrait(Retrait retrait, long noArticle) throws BusinessException {
        BusinessException be = new BusinessException();

        boolean isValid = true;
        isValid &= validerRetrait(retrait, be);
        isValid &= validerNoArticle(noArticle, be);
        isValid &= validerRue(retrait.getRue(), be);
        isValid &= validerCodePostal(retrait.getCodePostal(), be);
        isValid &= validerVille(retrait.getVille(), be);

        if(!isValid) {
            throw be;
        }
        return isValid;
    }

    private boolean validerVille(String ville, BusinessException be) {
        if (ville == null || ville.isBlank()) {
            be.addKey(BusinessCode.VALIDATION_RETRAIT_VILLE_NULL);
            return false;
        }
        return true;
    }

    private boolean validerCodePostal(String codePostal, BusinessException be) {

        if (codePostal == null || codePostal.isBlank()) {
            be.addKey(BusinessCode.VALIDATION_RETRAIT_CP_NULL);
            return false;
        }
        return true;
    }

    private boolean validerRue(String rue, BusinessException be) {
        if (rue == null || rue.isBlank()) {
            be.addKey(BusinessCode.VALIDATION_RETRAIT_RUE_NULL);
            return false;
        }
        return true;
    }

    private boolean validerNoArticle(long noArticle, BusinessException be) {
        if (noArticle <= 0) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_RETRAIT_ID_INCONNU);
            return false;
        }
        return true;
    }

    private boolean validerRetrait(Retrait retrait, BusinessException be) {
        if (retrait == null) {
            be.addKey(BusinessCode.VALIDATION_RETRAIT_NULL);
            return false;
        }
        return true;
    }
}
