package eni.encheres.bll.retrait;

import eni.encheres.bo.Retrait;
import eni.encheres.exception.BusinessException;

import java.util.List;

public interface RetraitService {
    void creerRetrait(Retrait retrait, long noArticle);
    Retrait consulterRetraitParNoArticle(long noArticle);
    List<Retrait> consulterRetraits();
    void supprimerRetraitsEnCoursParVendeur(long userId);
    void supprimerRetraitParNoArticle(long idArticleVendu);
    void updateRetrait(Retrait retrait, long idRetrait);
    void supprimerTousRetraitsParVendeur(long userId);

    boolean validerRetrait(Retrait retrait, long noArticle) throws BusinessException;
}
