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


    public ArticleVenduServiceImpl(ArticleVenduDAO articleVenduDAO) {
        this.articleVenduDAO = articleVenduDAO;
    }

    @Override
    public List<ArticleVendu> consulterArticles() {
        return articleVenduDAO.findAll();
    }

    @Override
    public List<ArticleVendu> consulterArticlesParEnchereur(long enchereurId) {
        return articleVenduDAO.getArticleVenduByEnchereur(enchereurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParEnchereurRemportee(long enchereurId) {
        return articleVenduDAO.getArticleVenduRemporteByEnchereur(enchereurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParVendeurEnCours(long vendeurId) {
        return articleVenduDAO.getArticleVenduByVendeurEnCours(vendeurId);
    }

    public void updatePrixVente(ArticleVendu articleVendu) {
        articleVenduDAO.updatePrixVente(articleVendu);
    }

    public List<ArticleVendu> consulterArticlesParVendeurNonDebutees(long vendeurId) {
        return articleVenduDAO.getArticleVenduByVendeurNonDebutees(vendeurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParVendeurTerminee(long vendeurId) {
        return articleVenduDAO.getArticleVenduByVendeurTerminees(vendeurId);
    }

    @Override
    public ArticleVendu consulterArticleVenduParId(long id) {
        return null;
    }

    @Override
    public void creerArticleVendu(ArticleVendu articleVendu) {
        articleVenduDAO.creer(articleVendu);
    }
}

