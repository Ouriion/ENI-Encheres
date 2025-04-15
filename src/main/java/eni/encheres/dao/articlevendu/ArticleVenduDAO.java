package eni.encheres.dao.articlevendu;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.dao.Dao;
import java.util.List;

public interface ArticleVenduDAO extends Dao<ArticleVendu> {
    List<ArticleVendu> findAll();
    ArticleVendu read(long id);
    void updatePrixVente(ArticleVendu articleVendu);
    List<ArticleVendu> getArticleVenduByEnchereur(long enchereur);
    List<ArticleVendu> getArticleVenduRemporteByEnchereur(long enchereur);
    List<ArticleVendu> getArticleVenduByVendeurEnCours(long vendeur);
    List<ArticleVendu> getArticleVenduByVendeurNonDebutees(long vendeur);
    List<ArticleVendu> getArticleVenduByVendeurTerminees(long vendeur);
    void creer(ArticleVendu articleVendu);
    ArticleVendu getArticleVenduById(long id);
    void deleteArticlesEnCoursByVendeur(long userId);
    void deleteArticlesVenduByNum(long idArticleVendu);
    void updateArticleVendu(ArticleVendu articleVendu);
    void deleteAllArticlesByVendeur(long idVendeur);
    List<ArticleVendu> getAllArticlesByVendeur(long idVendeur);
}
