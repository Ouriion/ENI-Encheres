package eni.encheres.dao.articlevendu.impl;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Retrait;
import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.articlevendu.ArticleVenduDAO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ArticleVenduDAOImpl implements ArticleVenduDAO {

    private static final String SELECTED = "A.no_article, nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, etat_vente, prix_vente, C.no_categorie, C.libelle, U.no_utilisateur, pseudo, nom, prenom, email, telephone, rue, code_postal, ville, U.credit, administrateur";
    private static final String SELECT_ALL = "SELECT " + SELECTED + " FROM ARTICLES_VENDUS A INNER JOIN UTILISATEURS U ON A.no_utilisateur = U.no_utilisateur INNER JOIN CATEGORIES C ON A.no_categorie = C.no_categorie ORDER BY date_fin_encheres;";
    private static final String SELECT_BY_ID = "SELECT * FROM ARTICLES_VENDUS A INNER JOIN UTILISATEURS U ON A.no_utilisateur = U.no_utilisateur INNER JOIN CATEGORIES C ON A.no_categorie = C.no_categorie INNER JOIN RETRAITS R ON A.no_article = R.no_article WHERE A.no_article = :id";
    private static final String SELECT_ONGOING_BY_ENCHEREUR = "SELECT DISTINCT " + SELECTED + " FROM ENCHERES E INNER JOIN ARTICLES_VENDUS A ON A.no_article = E.no_article INNER JOIN UTILISATEURS U ON A.no_utilisateur = U.no_utilisateur INNER JOIN CATEGORIES C ON A.no_categorie = C.no_categorie WHERE E.no_utilisateur = :enchereur AND (date_fin_encheres > CAST(GETDATE() AS DATE) OR date_fin_encheres = CAST(GETDATE() AS DATE));";
    private static final String SELECT_BY_ENCHEREUR_GAGNANT = "SELECT "+ SELECTED + " FROM ENCHERES E INNER JOIN ARTICLES_VENDUS A ON A.no_article = E.no_article AND prix_vente = montant_enchere INNER JOIN UTILISATEURS U ON A.no_utilisateur = U.no_utilisateur INNER JOIN CATEGORIES C ON A.no_categorie = C.no_categorie WHERE E.no_utilisateur = :enchereur AND date_fin_encheres < CAST(GETDATE() AS DATE);";
    private static final String SELECT_BY_VENDEUR_TERMINE = "SELECT "+ SELECTED + " FROM ARTICLES_VENDUS A INNER JOIN UTILISATEURS U ON A.no_utilisateur = U.no_utilisateur INNER JOIN CATEGORIES C ON A.no_categorie = C.no_categorie WHERE A.no_utilisateur = :vendeur AND date_fin_encheres < CAST(GETDATE() AS DATE);";
    private static final String SELECT_BY_VENDEUR_ENCOURS = "SELECT " + SELECTED + " FROM ARTICLES_VENDUS A INNER JOIN UTILISATEURS U ON A.no_utilisateur = U.no_utilisateur INNER JOIN CATEGORIES C ON A.no_categorie = C.no_categorie WHERE A.no_utilisateur = :vendeur AND (date_fin_encheres > CAST(GETDATE() AS DATE) OR date_fin_encheres = CAST(GETDATE() AS DATE));";
    private static final String SELECT_BY_VENDEUR_NONDEBUTE = "SELECT "+ SELECTED + " FROM ARTICLES_VENDUS A INNER JOIN UTILISATEURS U ON A.no_utilisateur = U.no_utilisateur INNER JOIN CATEGORIES C ON A.no_categorie = C.no_categorie WHERE A.no_utilisateur = :vendeur AND date_debut_encheres > CAST(GETDATE() AS DATE);";
    private static final String INSERT = "INSERT INTO ARTICLES_VENDUS(nom_article, description, date_debut_encheres, date_fin_encheres, prix_initial, prix_vente, etat_vente, no_utilisateur, no_categorie) VALUES (:nomArticle, :description, :dateDebutEncheres, :dateFinEncheres, :miseAPrix, :prixVente, :etatVente , :noUtilisateur,:noCategorie)";
    private static final String UPDATE_PRICE = "UPDATE ARTICLES_VENDUS SET prix_vente = :prix_vente WHERE no_article = :no_article";
    private static final String UPDATE_ARTICLE = "UPDATE ARTICLES_VENDUS SET nom_article = :nomArticle, description = :description, date_debut_encheres = :dateDebutEncheres, date_fin_encheres = :dateFinEncheres, prix_initial = :miseAPrix, prix_vente = :prixVente, no_utilisateur = :noUtilisateur, no_categorie = :noCategorie WHERE no_article = :idArticle";
    private static final String DELETE_ENCOURS_BY_VENDEUR = "DELETE FROM ARTICLES_VENDUS WHERE no_utilisateur = :no_utilisateur AND (date_fin_encheres > CAST(GETDATE() AS DATE) OR date_fin_encheres = CAST(GETDATE() AS DATE))";
    private static final String DELETE_BY_NUM = "DELETE FROM ARTICLES_VENDUS WHERE no_article = :no_article";
    private static final String DELETE_BY_VENDEUR = "DELETE FROM ARTICLES_VENDUS WHERE no_utilisateur = :no_utilisateur";
    private static final String UPDATE_ETAT_VENTE = "UPDATE ARTICLES_VENDUS SET etat_vente = :etatVente WHERE no_article = :idArticle";

    private final JdbcTemplate jdbcTemplate;

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public ArticleVenduDAOImpl(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public ArticleVendu read(long noArticle) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("noArticle", noArticle);
        return namedParameterJdbcTemplate.queryForObject(SELECT_BY_ID, namedParameters, new ArticleVenduRowMapper());
    }

    @Override
    public List<ArticleVendu> findAll() {
        return this.jdbcTemplate.query(SELECT_ALL, new ArticleVenduRowMapper());
    }

    @Override
    public List<ArticleVendu> getArticleVenduByEnchereur(long enchereur) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("enchereur", enchereur);
        return namedParameterJdbcTemplate.query(SELECT_ONGOING_BY_ENCHEREUR, namedParameters, new ArticleVenduRowMapper());
    }

    @Override
    public List<ArticleVendu> getArticleVenduRemporteByEnchereur(long enchereur) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("enchereur", enchereur);
        return namedParameterJdbcTemplate.query(SELECT_BY_ENCHEREUR_GAGNANT, namedParameters, new ArticleVenduRowMapper());
    }

    @Override
    public List<ArticleVendu> getArticleVenduByVendeurEnCours(long vendeur) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("vendeur", vendeur);
        return this.namedParameterJdbcTemplate.query(SELECT_BY_VENDEUR_ENCOURS, namedParameters, new ArticleVenduRowMapper());
    }

    @Override
    public List<ArticleVendu> getArticleVenduByVendeurNonDebutees(long vendeur) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("vendeur", vendeur);
        return this.namedParameterJdbcTemplate.query(SELECT_BY_VENDEUR_NONDEBUTE, namedParameters, new ArticleVenduRowMapper());
    }

    @Override
    public List<ArticleVendu> getArticleVenduByVendeurTerminees(long vendeur) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("vendeur", vendeur);
        return this.namedParameterJdbcTemplate.query(SELECT_BY_VENDEUR_TERMINE, namedParameters, new ArticleVenduRowMapper());
    }

    @Override
    public void creer(ArticleVendu articleVendu) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        MapSqlParameterSource namedParameters = getMapSqlParameterSource(articleVendu);
        namedParameterJdbcTemplate.update(INSERT, namedParameters, keyHolder);
        if (keyHolder.getKey() != null) {
            // Mise à jour de l'identifiant du film auto-généré par la base
            articleVendu.setNoArticle(keyHolder.getKey().longValue());
        }
    }

    @Override
    public ArticleVendu getArticleVenduById(long id) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", id);
        return this.namedParameterJdbcTemplate.queryForObject(SELECT_BY_ID, params, new ArticleVenduRowMapper());
    }

    @Override
    public void deleteArticlesEnCoursByVendeur(long userId) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", userId);
        this.namedParameterJdbcTemplate.update(DELETE_ENCOURS_BY_VENDEUR, params);
    }

    @Override
    public void deleteArticlesVenduByNum(long idArticleVendu) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_article", idArticleVendu);
        this.namedParameterJdbcTemplate.update(DELETE_BY_NUM, params);
    }

    public void updateArticleVendu(ArticleVendu articleVendu) {
        MapSqlParameterSource params = getMapSqlParameterSource(articleVendu);
        params.addValue("idArticle", articleVendu.getNoArticle());
        this.namedParameterJdbcTemplate.update(UPDATE_ARTICLE, params);
    }

    @Override
    public void deleteAllArticlesByVendeur(long idVendeur) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", idVendeur);
        this.namedParameterJdbcTemplate.update(DELETE_BY_VENDEUR, params);
    }

    @Override
    public void updateStateVente(ArticleVendu articleVendu) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("idArticle", articleVendu.getNoArticle());
        params.addValue("etatVente", articleVendu.getEtatVente());
        this.namedParameterJdbcTemplate.update(UPDATE_ETAT_VENTE, params);
    }

    @Override
   public void updatePrixVente(ArticleVendu articleVendu) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("prix_vente", articleVendu.getPrixVente());
        params.addValue("no_article", articleVendu.getNoArticle());
        this.namedParameterJdbcTemplate.update(UPDATE_PRICE, params);
    }

  static class ArticleVenduRowMapper implements RowMapper<ArticleVendu> {
        @Override
        public ArticleVendu mapRow(ResultSet rs, int rowNum) throws SQLException {
            ArticleVendu articleVendu = new ArticleVendu();
            articleVendu.setNoArticle(rs.getInt("no_article"));
            articleVendu.setNomArticle(rs.getString("nom_article"));
            articleVendu.setDescription(rs.getString("description"));
            articleVendu.setDateDebutEncheres(rs.getDate(4).toLocalDate());
            articleVendu.setDateFinEncheres(rs.getDate(5).toLocalDate());
            articleVendu.setMiseAPrix(rs.getInt("prix_initial"));
            articleVendu.setPrixVente(rs.getInt("prix_vente"));
            articleVendu.setEtatVente(rs.getString("etat_vente"));

            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setNoUtilisateur(rs.getInt("no_utilisateur"));
            utilisateur.setNom(rs.getString("nom"));
            utilisateur.setPrenom(rs.getString("prenom"));
            utilisateur.setPseudo(rs.getString("pseudo"));
            utilisateur.setEmail(rs.getString("email"));
            utilisateur.setTelephone(rs.getString("telephone"));
            utilisateur.setRue(rs.getString("rue"));
            utilisateur.setCodePostal(rs.getString("code_postal"));
            utilisateur.setVille(rs.getString("ville"));
            utilisateur.setAdministrateur(rs.getBoolean("administrateur"));
            utilisateur.setCredit(rs.getInt("credit"));

            articleVendu.setUtilisateur(utilisateur);

            Categorie categorie = new Categorie();
            categorie.setNoCategorie(rs.getInt("no_categorie"));
            categorie.setLibelle(rs.getString("libelle"));

            articleVendu.setCategorie(categorie);

            Retrait retrait = new Retrait();
            retrait.setRue(rs.getString("rue"));
            retrait.setCodePostal(rs.getString("code_postal"));
            retrait.setVille(rs.getString("ville"));

            articleVendu.setRetrait(retrait);

            return articleVendu;
        }
    }

    static class ArticleVenduCourtRowMapper implements RowMapper<ArticleVendu> {
        @Override
        public ArticleVendu mapRow(ResultSet rs, int rowNum) throws SQLException {
            ArticleVendu articleVendu = new ArticleVendu();
            articleVendu.setNoArticle(rs.getInt("no_article"));
            return articleVendu;
        }
    }

    private MapSqlParameterSource getMapSqlParameterSource(ArticleVendu articleVendu) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("nomArticle", articleVendu.getNomArticle());
        params.addValue("description", articleVendu.getDescription());
        params.addValue("dateDebutEncheres", articleVendu.getDateDebutEncheres());
        params.addValue("dateFinEncheres", articleVendu.getDateFinEncheres());
        params.addValue("miseAPrix", articleVendu.getMiseAPrix());
        params.addValue("prixVente", articleVendu.getPrixVente());
        params.addValue("etatVente", articleVendu.getEtatVente());
        params.addValue("noUtilisateur", articleVendu.getUtilisateur().getNoUtilisateur());
        params.addValue("noCategorie", articleVendu.getCategorie().getNoCategorie());
        return params;
    }
}
