package eni.encheres.bll.articlevendu;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import java.util.List;


public interface ArticleVenduService {
    List<ArticleVendu> consulterArticles();
    ArticleVendu consulterArticleVenduParId(long id);
    void creerArticleVendu(ArticleVendu articleVendu);
    List<Categorie> consulterCategories();
    void updatePrixVente(ArticleVendu articleVendu);
    Categorie consulterCategorieParId(int id);
}
