package eni.encheres.bll;

import eni.encheres.bo.ArticleVendu;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface ArticleVenduService {

    List<ArticleVendu> consulterArticles();

    ArticleVendu consulterArticleVenduParId(long id);

    void creerArticleVendu(ArticleVendu articleVendu);
}
