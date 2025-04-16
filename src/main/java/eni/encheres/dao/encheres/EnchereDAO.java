package eni.encheres.dao.encheres;

import eni.encheres.bo.Enchere;
import eni.encheres.dto.EncherisseurDTO;

import java.util.List;

public interface EnchereDAO {
    void insertEnchere(Enchere enchere);
    Enchere getHigherPriceByNoArticle(Long noArticle);
    void deleteOngoingEncheresByEnchereur(long idUser);
    void deleteAllEncheresByEnchereur(long idUser);
    void deleteAllEncheresByVendeur(long idUser);
    List<EncherisseurDTO> selectEncherisseurDTO(long idArticle);
}
