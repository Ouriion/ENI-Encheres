package eni.encheres.dao;

import eni.encheres.bo.Categorie;
import eni.encheres.bo.Retrait;

import java.util.List;

public interface RetraitDAO {
    List<Retrait> findAll();
}
