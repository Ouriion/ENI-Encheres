package eni.encheres.bll.enchere;

import eni.encheres.bo.Enchere;
import eni.encheres.dto.EncherisseurDTO;
import eni.encheres.exception.BusinessException;

import java.util.List;

public interface EnchereService {
    void createEnchere(Enchere enchere, float minValue) throws BusinessException;
    Enchere getHighestPriceByNoArticle(Long noArticle);
    void supprimerEncheresEnCoursParEnchereur(long userId);
    void supprimerToutesEncheresParEnchereur(long userId);
    void supprimerToutesEncheresParVendeur(long noArticle);
    List<EncherisseurDTO> consulterTousEncherisseursParIdArticle(long idArticle);
}
