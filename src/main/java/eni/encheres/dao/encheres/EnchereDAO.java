package eni.encheres.dao.encheres;

import eni.encheres.bo.Enchere;

public interface EnchereDAO {
    void insertEnchere(Enchere enchere);
    Enchere getHigherPriceByNoArticle(Long noArticle);
    void deleteEnchereByEnchereur(long idUser);
}
