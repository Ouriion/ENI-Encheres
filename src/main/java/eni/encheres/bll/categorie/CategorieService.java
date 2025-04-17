package eni.encheres.bll.categorie;

import eni.encheres.bo.Categorie;
import eni.encheres.bo.Retrait;
import eni.encheres.exception.BusinessException;

import java.util.List;

public interface CategorieService {
    List<Categorie> consulterCategories();
    Categorie consulterCategorieParId(int id);
    void modifyCategorie(Categorie categorie) throws BusinessException;
    void deleteCategorie(int id);
    void createCategorie(Categorie categorie);
    boolean verifierCategorie(Categorie categorie) throws BusinessException;
    boolean verifierCategorieAvantSuppression(int noCategorie) throws BusinessException;
    boolean verifierCategorieAvantAjout(Categorie categorie);
}