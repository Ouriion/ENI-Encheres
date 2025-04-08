package eni.encheres.dao.articlevendu.impl;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.articlevendu.ArticleVenduDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ArticleVenduDAOImpl implements ArticleVenduDAO {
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
    private static final String INSERT_FILM =
            "INSERT INTO FILM (titre, annee, duree, synopsis, id_realisateur, id_genre) " +
                "VALUES (:titre, :annee, :duree, :synopsis, :id_realisateur, :id_genre);";
    private static final String SELECT_TITRE_BY_ID =
            "SELECT titre FROM FILM WHERE id = ?";
    private static final String DELETE_FILM =
            "DELETE FROM FILM WHERE id = :id_articleVendu";

    @Autowired
    JdbcTemplate jdbcTemplate;
    @Autowired
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Override
    public ArticleVendu read(long id) {
        return null;
    }

    @Override
    public List<ArticleVendu> findAll() {
        return this.jdbcTemplate.query(SELECT_ALL, new ArticleVenduRowMapper());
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
            utilisateur.setVille(rs.getString("ville"));
            utilisateur.setAdministrateur(rs.getBoolean("administrateur"));
            utilisateur.setCredit(rs.getInt("credit"));

            articleVendu.setUtilisateur(utilisateur);

            Categorie categorie = new Categorie();
            categorie.setNoCategorie(rs.getInt("no_categorie"));
            categorie.setLibelle(rs.getString("libelle"));

            articleVendu.setCategorie(categorie);

            return articleVendu;
        }
    }
}



