package eni.encheres.bll.articlevendu;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;

import java.util.List;

public interface ArticleVenduService {

    List<ArticleVendu> consulterArticles();
    List<ArticleVendu> consulterArticlesParEnchereur(long enchereurId);
    List<ArticleVendu> consulterArticlesParEnchereurRemportee(long enchereurId);
    List<ArticleVendu> consulterArticlesParVendeurEnCours(long vendeurId);
    List<ArticleVendu> consulterArticlesParVendeurNonDebutees(long vendeurId);
    List<ArticleVendu> consulterArticlesParVendeurTerminee(long vendeurId);
    ArticleVendu consulterArticleVenduParId(long id);
    void creerArticleVendu(ArticleVendu articleVendu);
    void updatePrixVente(ArticleVendu articleVendu);
    void supprimerArticlesParVendeur(long userId);
    void supprimerArticleParNoArticle(long idArticleVendu);
    void modifierArticleVendu(ArticleVendu articleVendu, long idArticle);
}
