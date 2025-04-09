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

//    BusinessException businessException = new BusinessException();

    @Autowired
    private ArticleVenduDAO articleVenduDao;

    @Autowired
    private CategorieDAO categorieDao;

    @Override
    public List<ArticleVendu> consulterArticles() {
        return articleVenduDao.findAll();
    }

    @Override
    public ArticleVendu consulterArticleVenduParId(long id) {
        return null;
    }

    @Override
    public void creerArticleVendu(ArticleVendu articleVendu) {

    }

    @Override
    public List<Categorie> consulterCategories() {
        return categorieDao.findAll();
    }

//    @Override
//    public ArticleVendu consulterArticleVenduParId(long id) {
//        ArticleVendu articleVendu = articleVenduDao.read(id);
//        articleVendu.setActeurs(participantDao.findActeurs(id));
//        articleVendu.setAvis(avisDao.findByArticleVendu(id));
//        return articleVendu;
//    }

//    @Override
//    @Transactional // transaction côté SQL (si qqc plante, tout s'arrête)
//    public void creerArticleVendu(ArticleVendu articleVendu) {
//        if(articleVenduIsValid(articleVendu)) {
//            long idArticleVendu = articleVenduDao.create(articleVendu);
//            articleVendu.getActeurs().forEach(acteur -> participantDao.createActeur(idArticleVendu, acteur));
//        } else {
//            throw businessException;
//        }
//    }
//
//    private boolean articleVenduIsValid(ArticleVendu articleVendu) {
//        businessException = new BusinessException();
//
//        return checkArticleVenduTitre(articleVendu.getTitre());
//    }

}
