package eni.encheres.bll.articlevendu;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.exception.BusinessException;

import java.util.List;

public interface ArticleVenduService {

    List<ArticleVendu> consulterArticles();
    List<ArticleVendu> consulterArticlesEnCoursParEnchereur(long enchereurId);
    List<ArticleVendu> consulterArticlesParEnchereurRemportee(long enchereurId);
    List<ArticleVendu> consulterArticlesParVendeurEnCours(long vendeurId);
    List<ArticleVendu> consulterArticlesParVendeurNonDebutees(long vendeurId);
    List<ArticleVendu> consulterArticlesParVendeurTerminee(long vendeurId);
    ArticleVendu consulterArticleVenduParId(long id);
    void creerArticleVendu(ArticleVendu articleVendu) throws BusinessException;
    void updatePrixVente(ArticleVendu articleVendu);
    void supprimerArticlesEnCoursParVendeur(long userId);
    void supprimerArticleParNoArticle(long idArticleVendu);
    void modifierArticleVendu(ArticleVendu articleVendu) throws BusinessException;
    List<ArticleVendu> getArticlesVendu();
    void setArticlesVenduList(List<ArticleVendu> articlesVenduList);
    void initializeArticlesVenduList();
    void supprimerTousArticlesParVendeur(long userId);
    List<ArticleVendu> consulterTousArticlesParVendeur(long vendeurId);
}
