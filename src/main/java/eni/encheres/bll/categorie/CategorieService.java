package eni.encheres.bll.categorie;

import eni.encheres.bo.Categorie;

import java.util.List;

public interface CategorieService {
    List<Categorie> consulterCategories();
    Categorie consulterCategorieParId(int id);
}
