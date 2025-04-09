package eni.encheres.dao.articlevendu;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.dao.Dao;
import java.util.List;

public interface ArticleVenduDAO extends Dao<ArticleVendu> {
    List<ArticleVendu> findAll();
    ArticleVendu read(long id);
    void creer(ArticleVendu articleVendu);
    void updatePrixVente(ArticleVendu articleVendu);
}
