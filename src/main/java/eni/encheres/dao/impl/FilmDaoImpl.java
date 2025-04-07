package eni.encheres.dao.impl;

import eni.encheres.bo.ArticleVendu;
import eni.encheres.dao.ArticleVenduDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ArticleVenduDaoImpl implements ArticleVenduDao {
    private static final String SELECT_ALL =
            "SELECT f.id, f.titre, f.annee,f.duree,f.synopsis, id_genre, id_realisateur, r.prenom, r.nom, g.titre as genre " +
            "FROM FILM F " +
            "INNER JOIN GENRE G ON F.ID_GENRE=G.ID " +
            "INNER JOIN PARTICIPANT R ON R.ID = F.ID_REALISATEUR";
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

}

