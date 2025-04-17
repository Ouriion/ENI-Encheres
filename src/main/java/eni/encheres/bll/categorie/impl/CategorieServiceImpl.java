package eni.encheres.bll.categorie.impl;

import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bo.Categorie;
import eni.encheres.dao.categorie.CategorieDAO;
import eni.encheres.exception.BusinessCode;
import eni.encheres.exception.BusinessException;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieServiceImpl implements CategorieService {

    private CategorieDAO categorieDAO;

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

    @Override
    public void modifyCategorie(Categorie categorie) throws BusinessException {
        this.verifierCategorie(categorie);
        categorieDAO.updateCategory(categorie.getNoCategorie(), categorie.getLibelle());
    }

    @Override
    public void deleteCategorie(int noCategorie) throws BusinessException {
        this.verifierCategorieAvantSuppression(noCategorie);
        categorieDAO.deleteCategory(noCategorie);
    }

    @Override
    public void createCategorie(Categorie categorie) throws BusinessException {
        this.verifierCategorieAvantAjout(categorie);
        categorieDAO.createCategory(categorie);
    }


    @Override
    public boolean verifierCategorie(Categorie categorie) throws BusinessException {
        BusinessException be = new BusinessException();
        boolean isValid = true;

        try {
            isValid &= validerCategorie(categorie, be);
            isValid &= validerLibelleCategorie(categorie.getLibelle(), be);
            isValid &= validerNoCategorie(categorie, be);
        } catch (BusinessException e) {
            List<String> exceptions = e.getKeys();
            be.getKeys().addAll(exceptions);
        }

        if (!isValid) {
            throw be;
        }
        return isValid;
    }

    @Override
    public boolean verifierCategorieAvantSuppression(int noCategorie) throws BusinessException {
        BusinessException be = new BusinessException();
        boolean isValid = true;

        try {
            isValid &= validerSuppressionCategorie(noCategorie, be);
        } catch (BusinessException e) {
            List<String> exceptions = e.getKeys();
            be.getKeys().addAll(exceptions);
        }

        if (!isValid) {
            throw be;
        }
        return isValid;
    }

    @Override
    public boolean verifierCategorieAvantAjout(Categorie categorie) {
        BusinessException be = new BusinessException();
        boolean isValid = true;

        try {
            isValid &= validerLibelleCategorie(categorie.getLibelle(), be);
        } catch (BusinessException e) {
            List<String> exceptions = e.getKeys();
            be.getKeys().addAll(exceptions);
        }

        if (!isValid) {
            throw be;
        }
        return isValid;
    }


    /**
     * Validation de la catégorie
     */
    private boolean validerCategorie(Categorie categorie, BusinessException be) {
        if (categorie == null) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_CATEGORIE_NULL);
            return false;
        }
        return true;
    }

    private boolean validerNoCategorie(Categorie categorie, BusinessException be) {
        if (categorie.getNoCategorie() <= 0) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_CATEGORIE_ID_INCONNU);
            return false;
        }

        try {
            Categorie categorieEnBase = consulterCategorieParId(categorie.getNoCategorie());
            if (categorieEnBase == null) {
                be.addKey(BusinessCode.VALIDATION_ARTICLE_CATEGORIE_ID_INCONNU);
                return false;
            }
        } catch (DataAccessException e) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_CATEGORIE_ID_INCONNU);
            return false;
        }
        return true;
    }

    private boolean validerLibelleCategorie(String libelle, BusinessException be) {
        if (libelle == null || libelle.isBlank()) {
            be.addKey(BusinessCode.VALIDATION_ARTICLEC_ATEGORIE_LIBELLE_NULL);
            return false;
        }
        return true;
    }


    private boolean validerSuppressionCategorie (int noCategorie, BusinessException be) {
        if (categorieDAO.isCategorieExistsInArticle(noCategorie) > 0) {
            be.addKey(BusinessCode.VALIDATION_CATEGORIE_SUPPRESSION);
            return false;
        }
        return true;
    }

}



