package eni.encheres.dao;

import eni.encheres.bo.ArticleVendu;

import java.util.List;

public interface ArticleVenduDao extends Dao<ArticleVendu> {
    @Override
    List<ArticleVendu> findAll();

}
