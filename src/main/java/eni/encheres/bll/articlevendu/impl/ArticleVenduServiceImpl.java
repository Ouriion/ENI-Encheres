package eni.encheres.bll.articlevendu.impl;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.dao.articlevendu.ArticleVenduDAO;
import eni.encheres.dao.categorie.CategorieDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleVenduServiceImpl implements ArticleVenduService {

    private ArticleVenduDAO articleVenduDAO;
    private CategorieDAO categorieDAO;

    public ArticleVenduServiceImpl(ArticleVenduDAO articleVenduDAO, CategorieDAO categorieDAO) {
        this.articleVenduDAO = articleVenduDAO;
        this.categorieDAO = categorieDAO;
    }

    @Override
    public List<ArticleVendu> consulterArticles() {
        return articleVenduDao.findAll();
    }

    @Override
    public List<ArticleVendu> consulterArticlesParEnchereur(long enchereurId) {
        return articleVenduDao.getArticleVenduByEnchereur(enchereurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParEnchereurRemportee(long enchereurId) {
        return articleVenduDao.getArticleVenduRemporteByEnchereur(enchereurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParVendeurEnCours(long vendeurId) {
        return articleVenduDao.getArticleVenduByVendeurEnCours(vendeurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParVendeurNonDebutees(long vendeurId) {
        return articleVenduDao.getArticleVenduByVendeurNonDebutees(vendeurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParVendeurTerminee(long vendeurId) {
        return articleVenduDao.getArticleVenduByVendeurTerminees(vendeurId);
    }

    @Override
    public ArticleVendu consulterArticleVenduParId(long id) {
        return null;
    }

    @Override
    public void creerArticleVendu(ArticleVendu articleVendu) {
        articleVenduDAO.creer(articleVendu);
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

