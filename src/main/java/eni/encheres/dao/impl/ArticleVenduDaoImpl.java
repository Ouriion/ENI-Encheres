package eni.encheres.dao.impl;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Enchere;
import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.ArticleVenduDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import eni.encheres.dao.ArticleVenduDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ArticleVenduDaoImpl implements ArticleVenduDao {
    private static final String SELECT_ALL =
            "SELECT * " +
                    "FROM ARTICLES_VENDUS A " +
                    "INNER JOIN UTILISATEURS U ON A.no_utilisateur = U.no_utilisateur " +
                    "INNER JOIN CATEGORIES C ON A.no_categorie = C.no_categorie";
  
    private static final String SELECT_BY_ID =
            "SELECT f.id, f.titre, f.annee,f.duree,f.synopsis, id_genre, id_realisateur, r.prenom, r.nom, g.titre as genre " +
            "FROM FILM F " +
                "INNER JOIN GENRE G ON F.ID_GENRE=G.ID " +
                "INNER JOIN PARTICIPANT R ON R.ID = F.ID_REALISATEUR " +
            "WHERE F.ID = ?";

    private final String INSERT = "INSERT INTO ARTICLES_VENDUS(nom_article, description, " +
            "date_debut_encheres, date_fin_encheres, prix_initial, prix_vente,  no_utilisateur, no_categorie) "
            + " VALUES (:nomArticle, :description, :dateDebutEncheres, :dateFinEncheres, :miseAPrix, " +
            ":prixVente, :noUtilisateur,:noCategorie)";


    @Autowired
    NamedParameterJdbcTemplate jdbcTemplate;

    @Override
    public ArticleVendu read(long id) {
        return null;
    }

    @Override
    public void creer(ArticleVendu articleVendu) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("nomArticle", articleVendu.getNomArticle());
        namedParameters.addValue("description", articleVendu.getDescription());
        namedParameters.addValue("dateDebutEncheres", articleVendu.getDateDebutEncheres());
        namedParameters.addValue("dateFinEncheres", articleVendu.getDateFinEncheres());
        namedParameters.addValue("miseAPrix", articleVendu.getMiseAPrix());
        namedParameters.addValue("prixVente", articleVendu.getPrixVente());
        namedParameters.addValue("noUtilisateur", articleVendu.getUtilisateur());
        namedParameters.addValue("noCategorie", articleVendu.getCategorie());

        jdbcTemplate.update(INSERT, namedParameters, keyHolder);

        if (keyHolder != null && keyHolder.getKey() != null) {
            // Mise à jour de l'identifiant du film auto-généré par la base
            articleVendu.setNoArticle(keyHolder.getKey().longValue());
        }
    }

    @Override
    public List<ArticleVendu> findAll() {
        return this.jdbcTemplate.query(SELECT_ALL, new ArticleVenduRowMapper());
    }

}

class ArticleVenduRowMapper implements RowMapper<ArticleVendu> {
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

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNoUtilisateur(rs.getInt("no_utilisateur"));
        utilisateur.setNom(rs.getString("nom"));
        utilisateur.setPrenom(rs.getString("prenom"));
        utilisateur.setPseudo(rs.getString("pseudo"));
        utilisateur.setEmail(rs.getString("email"));
        utilisateur.setTelephone(rs.getString("telephone"));
        utilisateur.setRue(rs.getString("rue"));
        utilisateur.setCodePostal(rs.getString("code_postal"));
        utilisateur.setCodePostal(rs.getInt("code_postal"));
        utilisateur.setVille(rs.getString("ville"));
        utilisateur.setAdministrateur(rs.getBoolean("administrateur"));
        utilisateur.setCredit(rs.getInt("credit"));

        articleVendu.setUtilisateur(utilisateur);

        articleVendu.setVendeur(utilisateur);

        Categorie categorie = new Categorie();
        categorie.setNoCategorie(rs.getInt("no_categorie"));
        categorie.setLibelle(rs.getString("libelle"));

        articleVendu.setCategorie(categorie);

        return articleVendu;
    }
}

