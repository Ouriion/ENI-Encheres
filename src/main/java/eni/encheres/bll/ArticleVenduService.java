package eni.encheres.bll;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import java.util.List;


public interface ArticleVenduService {
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface ArticleVenduService {
    List<ArticleVendu> consulterArticles();
    ArticleVendu consulterArticleVenduParId(long id);
    void creerArticleVendu(ArticleVendu articleVendu);
    List<Categorie> consulterCategories();
}
