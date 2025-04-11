package eni.encheres.bll.retrait;

import eni.encheres.bo.Retrait;
import eni.encheres.exception.BusinessException;

import java.util.List;

public interface RetraitService {
    boolean validerRetrait(Retrait retrait, long noArticle) throws BusinessException;
    String consulterRetraitParNoArticle(long noArticle);
    List<Retrait> consulterRetraits();
}
