package eni.encheres.bll.retrait;

import eni.encheres.bo.Retrait;
import eni.encheres.exception.BusinessException;

import java.util.List;

public interface RetraitService {
    void creerRetrait(Retrait retrait, long noArticle);
    boolean validerRetrait(Retrait retrait, long noArticle) throws BusinessException;
    Retrait consulterRetraitParNoArticle(long noArticle);
    List<Retrait> consulterRetraits();
    void supprimerRetraitsParVendeur(long userId);
    void supprimerRetraitParNoArticle(long idArticleVendu);
    void updateRetrait(Retrait retrait, long idRetrait);
}
