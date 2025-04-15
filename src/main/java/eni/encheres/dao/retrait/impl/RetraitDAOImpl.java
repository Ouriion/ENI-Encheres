package eni.encheres.dao.retrait.impl;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Retrait;
import eni.encheres.dao.retrait.RetraitDAO;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class RetraitDAOImpl implements RetraitDAO {

    private static final String SELECT_ALL = "SELECT * FROM RETRAITS R INNER JOIN ARTICLES_VENDUS A ON R.no_article = A.no_article";
    private static final String FIND_BY_ARTICLE = "SELECT  no_article, rue, code_postal, ville FROM RETRAITS R INNER JOIN ARTICLES_VENDUS A ON R.no_article = A.no_article WHERE R.no_article = :noArticle";
    private static final String INSERT = "INSERT INTO RETRAITS(no_article, rue, code_postal, ville) VALUES (:noArticle, :rue, :codePostal, :ville)";
    private static final String DELETE_ENCOURS_BY_VENDEUR = "DELETE FROM RETRAITS WHERE no_article IN (SELECT no_article FROM ARTICLES_VENDUS WHERE no_utilisateur = :vendeur AND (date_fin_encheres > CAST(GETDATE() AS DATE) OR date_fin_encheres = CAST(GETDATE() AS DATE)))";
    private static final String DELETE_BY_NUM_ARTICLE = "DELETE FROM RETRAITS WHERE no_article = :no_article ";
    private static final String UPDATE_RETRAIT = "UPDATE RETRAITS SET rue = :rue, code_postal = :code_postal, ville = :ville WHERE no_article = :no_article";
    private static final String DELETE_BY_VENDEUR = "DELETE R FROM RETRAITS R INNER JOIN ARTICLES_VENDUS A ON R.no_article = A.no_article WHERE A.no_utilisateur = :no_utilisateur ";

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public RetraitDAOImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void create(Retrait retrait, long noArticleVendu) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("noArticle", noArticleVendu);
        namedParameters.addValue("rue", retrait.getRue());
        namedParameters.addValue("codePostal", retrait.getCodePostal());
        namedParameters.addValue("ville", retrait.getVille());

        jdbcTemplate.update(INSERT, namedParameters, keyHolder);
    }

    @Override
    public Retrait read(long noArticle) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("noArticle", noArticle);
        return jdbcTemplate.queryForObject(FIND_BY_ARTICLE, namedParameters, new RetraitRowMapper());
    }

    @Override
    public void deleteOngoingByVendeur(long userId) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("vendeur", userId);
        jdbcTemplate.update(DELETE_ENCOURS_BY_VENDEUR, namedParameters);
    }

    @Override
    public void deleteByNumArticle(long idArticleVendu) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("no_article", idArticleVendu);
        jdbcTemplate.update(DELETE_BY_NUM_ARTICLE, namedParameters);
    }

    @Override
    public void updateRetrait (Retrait retrait,long idArticle) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("rue", retrait.getRue());
        namedParameters.addValue("code_postal", retrait.getCodePostal());
        namedParameters.addValue("ville", retrait.getVille());
        namedParameters.addValue("no_article", idArticle);
        jdbcTemplate.update(UPDATE_RETRAIT, namedParameters);
    }

    @Override
    public void deleteAllByVendeur(long userId) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("no_utilisateur", userId);
        this.jdbcTemplate.update(DELETE_BY_VENDEUR, namedParameters);
    }

    @Override
    public List<Retrait> findAll () {
        return jdbcTemplate.query(SELECT_ALL, new RetraitRowMapper());
    }

    static class RetraitRowMapper implements RowMapper<Retrait> {
        @Override
        public Retrait mapRow(ResultSet rs, int rowNum) throws SQLException {
            Retrait r = new Retrait();
            r.setRue(rs.getString("rue"));
            r.setCodePostal(rs.getString("code_postal"));
            r.setVille(rs.getString("ville"));

            // Association vers le membre
            ArticleVendu article = new ArticleVendu();
            article.setNoArticle(rs.getLong("no_article"));
            r.setArticleVendu(article);
            return r;
        }
    }
}
