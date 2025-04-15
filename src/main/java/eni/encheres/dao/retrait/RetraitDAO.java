package eni.encheres.dao.retrait;

import eni.encheres.bo.Retrait;
import eni.encheres.dao.Dao;

import java.util.List;

public interface RetraitDAO extends Dao<Retrait> {
    void create(Retrait retrait, long noArticleVendu);
    List<Retrait> findAll();
    Retrait read(long noArticle);
    void deleteOngoingByVendeur(long userId);
    void deleteByNumArticle(long idArticleVendu);
    void updateRetrait(Retrait retrait, long idArticle);
    void deleteAllByVendeur(long userId);
}
