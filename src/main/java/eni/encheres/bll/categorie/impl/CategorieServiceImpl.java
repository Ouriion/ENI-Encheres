package eni.encheres.bll.categorie.impl;

import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bo.Categorie;
import eni.encheres.dao.categorie.CategorieDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieServiceImpl implements CategorieService {

    private final CategorieDAO categorieDAO;

    public CategorieServiceImpl(CategorieDAO categorieDAO) {
        this.categorieDAO = categorieDAO;
    }

    @Override
    public List<Categorie> consulterCategories() {
        return categorieDAO.findAll();
    }

    @Override
    public Categorie consulterCategorieParId(int id) {
        return categorieDAO.read(id);
    }
}
