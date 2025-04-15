package eni.encheres.bll.enchere;

import eni.encheres.bo.Enchere;
import eni.encheres.exception.BusinessException;

public interface EnchereService {
    void createEnchere(Enchere enchere, float minValue) throws BusinessException;
    Enchere getHighestPriceByNoArticle(Long noArticle);
    void supprimerEncheresEnCoursParEnchereur(long userId);
    void supprimerToutesEncheresParEnchereur(long userId);
    void supprimerToutesEncheresParVendeur(long noArticle);
}
