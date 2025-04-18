package eni.encheres.dao.encheres.impl;

import eni.encheres.bo.Enchere;
import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.encheres.EnchereDAO;
import eni.encheres.dto.EncherisseurDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class EnchereDAOImpl implements EnchereDAO {

    private static final String INSERT_ENCHERE = "INSERT INTO ENCHERES (no_utilisateur, no_article, date_enchere, montant_enchere) VALUES (:no_utilisateur, :no_article, :date_enchere, :montant_enchere);";
    private static final String GET_HIGHER_MONTANT_ENCHERE_BY_NO_ARTICLE = "SELECT TOP 1 MAX(montant_enchere), E.no_utilisateur FROM ENCHERES AS E INNER JOIN UTILISATEURS AS U ON E.no_utilisateur = U.no_utilisateur WHERE no_article = :no_article GROUP BY E.no_utilisateur ORDER BY MAX(montant_enchere) DESC";
    private static final String DELETE_EN_COURS_BY_ENCHEREUR = "DELETE E FROM ENCHERES E INNER JOIN ARTICLES_VENDUS A ON A.no_article = E.no_article WHERE E.no_utilisateur = :no_utilisateur AND (date_fin_encheres > CAST(GETDATE() AS DATE) OR date_fin_encheres = CAST(GETDATE() AS DATE))";
    private static final String DELETE_BY_ENCHEREUR = "DELETE E FROM ENCHERES E WHERE E.no_utilisateur = :no_utilisateur";
    private static final String DELETE_BY_VENDEUR = "DELETE E FROM ENCHERES E INNER JOIN ARTICLES_VENDUS A ON E.no_article = A.no_article WHERE A.no_utilisateur = :no_utilisateur";
    private static final String SELECT_ENCHERES_BY_NoARTICLE = "SELECT date_enchere, U.no_utilisateur, montant_enchere, U.pseudo FROM ENCHERES E INNER JOIN UTILISATEURS U ON E.no_utilisateur = U.no_utilisateur WHERE E.no_article = :no_article;";

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public EnchereDAOImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public void insertEnchere(Enchere enchere) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", enchere.getUtilisateur().getNoUtilisateur());
        params.addValue("no_article", enchere.getArticleVendu().getNoArticle());
        params.addValue("date_enchere", enchere.getDateEnchere());
        params.addValue("montant_enchere", enchere.getMontantEnchere());
        this.namedParameterJdbcTemplate.update(INSERT_ENCHERE, params);
    }

    @Override
    public Enchere getHigherPriceByNoArticle(Long noArticle) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_article", noArticle);
        try {
            return this.namedParameterJdbcTemplate.queryForObject(GET_HIGHER_MONTANT_ENCHERE_BY_NO_ARTICLE, params, new MontantEtUtilisateurRowMapper());
        } catch (DataAccessException e) {
            return null;
        }
    }

    @Override
    public void deleteOngoingEncheresByEnchereur(long idUser) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", idUser);
        this.namedParameterJdbcTemplate.update(DELETE_EN_COURS_BY_ENCHEREUR, params);
    }

    @Override
    public void deleteAllEncheresByEnchereur(long idUser) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", idUser);
        this.namedParameterJdbcTemplate.update(DELETE_BY_ENCHEREUR, params);
    }

    @Override
    public void deleteAllEncheresByVendeur(long idUser) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", idUser);
        this.namedParameterJdbcTemplate.update(DELETE_BY_VENDEUR, params);
    }

    @Override
    public List<EncherisseurDTO> selectEncherisseurDTO(long idArticle) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_article", idArticle);
        return this.namedParameterJdbcTemplate.query(SELECT_ENCHERES_BY_NoARTICLE, params, new EncherisseurDTORowMapper());
    }

    static class MontantEtUtilisateurRowMapper implements RowMapper<Enchere> {
            @Override
            public Enchere mapRow(ResultSet rs, int rowNum) throws SQLException {
                Enchere enchere = new Enchere();
                Utilisateur utilisateur = new Utilisateur();
                utilisateur.setNoUtilisateur(rs.getLong(2));
                enchere.setMontantEnchere(rs.getFloat(1));
                enchere.setUtilisateur(utilisateur);
                return enchere;
            }
    }

    static class EncherisseurDTORowMapper implements RowMapper<EncherisseurDTO> {
        @Override
        public EncherisseurDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
            EncherisseurDTO encherisseurDTO = new EncherisseurDTO();
            encherisseurDTO.setNoUtilisateur(rs.getLong("no_utilisateur"));
            encherisseurDTO.setDateEnchere(rs.getDate("date_enchere").toLocalDate());
            encherisseurDTO.setMontantEnchere(rs.getFloat("montant_enchere"));
            encherisseurDTO.setPseudo(rs.getString("pseudo"));
            return encherisseurDTO;
        }
    }

}



