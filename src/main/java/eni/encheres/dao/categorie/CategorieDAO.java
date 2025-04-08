package eni.encheres.dao.categorie;

import eni.encheres.bo.Categorie;

import java.util.List;

public interface CategorieDAO {
    Categorie read(int id);
    List<Categorie> findAll();
}
