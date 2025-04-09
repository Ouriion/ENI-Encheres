package eni.encheres.dao.categorie;

import eni.encheres.bo.Categorie;
import eni.encheres.dao.Dao;

import java.util.List;

public interface CategorieDAO extends Dao<Categorie> {
    Categorie read(int id);
    List<Categorie> findAll();
}
