package eni.encheres.bll.impl;

import eni.encheres.bll.ArticleVenduService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Retrait;
import eni.encheres.dao.ArticleVenduDAO;
import eni.encheres.dao.CategorieDAO;
import eni.encheres.dao.impl.ArticleVenduDaoImpl;
import eni.encheres.dao.impl.CategorieDAOImpl;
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
//    BusinessException businessException = new BusinessException();

    @Autowired
    private ArticleVenduDaoImpl articleVenduDao;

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
        articleVenduDAO.creer(articleVendu);
    }

    @Override
    public List<Categorie> consulterCategories() {
        return categorieDAO.findAll();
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
