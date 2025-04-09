package eni.encheres.dao.categorie.impl;

import eni.encheres.bo.Categorie;
import eni.encheres.dao.categorie.CategorieDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategorieDaoImpl implements CategorieDAO {
    private static final String SELECT_ALL =
            "SELECT * FROM CATEGORIES";

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public Categorie read(long id) {
        return null;
    }

    @Override
    public List<Categorie> findAll() {
        return this.jdbcTemplate.query(SELECT_ALL, new BeanPropertyRowMapper<>(Categorie.class));
    }
}
