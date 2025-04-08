package eni.encheres.dao.articleVendu;

import eni.encheres.bo.ArticleVendu;

import java.util.List;

public interface ArticleVenduDAO {
    List<ArticleVendu> findAll();
    ArticleVendu read(long id);
    void creer(ArticleVendu articleVendu);
}
