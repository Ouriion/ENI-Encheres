package eni.encheres.dao;

import eni.encheres.bo.ArticleVendu;

import java.util.List;

public interface ArticleVenduDao {
    List<ArticleVendu> findAll();
    ArticleVendu read(long id);
}
