package eni.encheres.dao.categorie;

import eni.encheres.bo.Categorie;
import java.util.List;
import eni.encheres.dao.Dao;

public interface CategorieDAO extends Dao<Categorie> {
    Categorie read(long id);
    List<Categorie> findAll();
}
