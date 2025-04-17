package eni.encheres.dao.categorie.impl;

import eni.encheres.bo.Categorie;
import eni.encheres.dao.categorie.CategorieDAO;
import eni.encheres.exception.BusinessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategorieDAOImpl implements CategorieDAO {

    private static final String FIND_BY_ID = "SELECT no_categorie, libelle FROM CATEGORIES WHERE no_categorie = :no_categorie";
    private static final String FIND_ALL = "SELECT no_categorie, libelle FROM CATEGORIES";
    private static final String COUNT_BY_ID_ARTICLES = "SELECT COUNT(*) FROM ARTICLES_VENDUS WHERE no_categorie = :noCategorie";
    private static final String UPDATE_CATEGORIE = "UPDATE CATEGORIES SET libelle = :libelle WHERE no_categorie = :noCategorie";
    private static final String DELETE_BY_NUM = "IF NOT EXISTS(SELECT 1 FROM ARTICLES_VENDUS WHERE no_categorie = :noCategorie)   " +
            "DELETE FROM CATEGORIES WHERE no_categorie = :noCategorie";
    private static final String INSERT = "INSERT INTO CATEGORIES(libelle) VALUES (:libelle)";


    private final NamedParameterJdbcTemplate jdbcTemplate;

    public CategorieDAOImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Categorie read(long no_categorie) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("no_categorie", no_categorie);
        return jdbcTemplate.queryForObject(FIND_BY_ID, namedParameters,
                new BeanPropertyRowMapper<>(Categorie.class));
    }

    @Override
    public List<Categorie> findAll() {
        return jdbcTemplate.query(FIND_ALL, new BeanPropertyRowMapper<>(Categorie.class));
    }

    @Override
    public void updateCategory(int noCategorie, String libelle) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("noCategorie", noCategorie);
        params.addValue("libelle", libelle);
        this.jdbcTemplate.update(UPDATE_CATEGORIE, params);
    }

    @Override
    public void deleteCategory(int noCategorie) throws BusinessException {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("noCategorie", noCategorie);
        this.jdbcTemplate.update(DELETE_BY_NUM, params);
    }

    @Override
    public void createCategory(Categorie categorie) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("libelle", categorie.getLibelle());
        this.jdbcTemplate.update(INSERT, params, keyHolder);

        if (keyHolder.getKey() != null) {
            categorie.setNoCategorie(keyHolder.getKey().intValue());
        }
    }

    @Override
    public int isCategorieExistsInArticle(int noCategorie) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("noCategorie", noCategorie);
        return jdbcTemplate.queryForObject(COUNT_BY_ID_ARTICLES, namedParameters, Integer.class);
    }
}