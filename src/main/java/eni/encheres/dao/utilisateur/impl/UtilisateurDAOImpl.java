package eni.encheres.dao.utilisateur.impl;

import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.articlevendu.impl.ArticleVenduDAOImpl;
import eni.encheres.dao.utilisateur.UtilisateurDAO;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UtilisateurDAOImpl implements UtilisateurDAO {

    private final static String SELECT_ALL = "SELECT * FROM UTILISATEURS";
    private final static String SELECT_USER_BY_USERNAME = "SELECT * FROM UTILISATEURS WHERE pseudo=:pseudo";
    private final static String SELECT_USER_BY_ID = "SELECT * FROM UTILISATEURS WHERE no_utilisateur=:id";
    private final static String SELECT_ALL_USERNAMES = "SELECT pseudo FROM UTILISATEURS";
    private final static String SELECT_ALL_EMAILS = "SELECT email FROM UTILISATEURS";
    private final static String INSERT_USER = "INSERT INTO UTILISATEURS (pseudo, nom, prenom, email, telephone, rue, code_postal, ville, mot_de_passe, credit, administrateur) VALUES (:pseudo, :nom, :prenom, :email, :telephone, :rue, :code_postal, :ville, :mot_de_passe, :credit, :administrateur)";
    private final static String DELETE_USER_BY_ID = "DELETE FROM UTILISATEURS WHERE no_utilisateur=:idUtilisateur";
    private final static String UPDATE_USER_PROFILE = "UPDATE utilisateurs SET pseudo = :pseudo, nom = :nom, prenom = :prenom, email = :email, telephone = :telephone, rue = :rue, code_postal = :code_postal, ville = :ville, mot_de_passe = :mot_de_passe, administrateur = :administrateur WHERE no_utilisateur=:id";
    private final static String UPDATE_USER_DESACTIVE = "UPDATE UTILISATEURS SET actif = 0 WHERE no_utilisateur = :no_utilisateur";
    private final static String UPDATE_USER_REACTIVE = "UPDATE UTILISATEURS SET actif = 1 WHERE no_utilisateur = :no_utilisateur";
    private final static String UPDATE_USER = "UPDATE UTILISATEURS SET credit = :credit WHERE no_utilisateur = :no_utilisateur";
    private static final String SELECT_USER_BY_EMAIL = "SELECT * FROM UTILISATEURS WHERE email=:email";
    private static final String UPDATE_USER_PASSWORD = "UPDATE UTILISATEURS SET mot_de_passe = :mot_de_passe WHERE no_utilisateur=:id";

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public UtilisateurDAOImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Utilisateur findUserByPseudo(String pseudo) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("pseudo", pseudo);
        return jdbcTemplate.queryForObject(SELECT_USER_BY_USERNAME, params, new UtilisateurRowMapper());
    }

    @Override
    public Utilisateur findUserById(long noUtilisateur) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", noUtilisateur);
        return this.jdbcTemplate.queryForObject(SELECT_USER_BY_ID, params, new UtilisateurRowMapper());
    }

    @Override
    public Utilisateur findUserByEmail(String email) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("email", email);
        try {
            return this.jdbcTemplate.queryForObject(SELECT_USER_BY_EMAIL, params, new UtilisateurRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<String> getAllUsernames() {
        return jdbcTemplate.query(SELECT_ALL_USERNAMES, (rs, rowNum) -> rs.getString("pseudo"));
    }

    @Override
    public List<String> getAllEmails() {
        return jdbcTemplate.query(SELECT_ALL_EMAILS, (rs, rowNum) -> rs.getString("email"));
    }

    @Override
    public List<Utilisateur> findAll() {
        return this.jdbcTemplate.query(SELECT_ALL, new UtilisateurRowMapper());
    }

@Override
public void insertUser(Utilisateur utilisateur) {
    MapSqlParameterSource params = new MapSqlParameterSource();
    params.addValue("pseudo", utilisateur.getPseudo());
    params.addValue("nom", utilisateur.getNom());
    params.addValue("prenom", utilisateur.getPrenom());
    params.addValue("email", utilisateur.getEmail());
    params.addValue("telephone", utilisateur.getTelephone());
        params.addValue("rue", utilisateur.getRue());
        params.addValue("code_postal", utilisateur.getCodePostal());
        params.addValue("ville", utilisateur.getVille());
        params.addValue("mot_de_passe", utilisateur.getMotDePasse());
        params.addValue("credit", utilisateur.getCredit());
        params.addValue("administrateur", utilisateur.isAdministrateur());

        jdbcTemplate.update(INSERT_USER, params);
    }

    @Override
    public void updateUser(Utilisateur utilisateur) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("pseudo", utilisateur.getPseudo());
        params.addValue("nom", utilisateur.getNom());
        params.addValue("prenom", utilisateur.getPrenom());
        params.addValue("email", utilisateur.getEmail());
        params.addValue("telephone", utilisateur.getTelephone());
        params.addValue("rue", utilisateur.getRue());
        params.addValue("code_postal", utilisateur.getCodePostal());
        params.addValue("ville", utilisateur.getVille());
        params.addValue("mot_de_passe", utilisateur.getMotDePasse());
        params.addValue("administrateur", utilisateur.isAdministrateur());

        params.addValue("id", utilisateur.getNoUtilisateur());

        jdbcTemplate.update(UPDATE_USER_PROFILE, params);

    }

    @Override
    public void updateUserCredit(Utilisateur utilisateur) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", utilisateur.getNoUtilisateur());
        params.addValue("credit", utilisateur.getCredit());
        this.jdbcTemplate.update(UPDATE_USER, params);
    }

    @Override
    public void updateUserPassword(Utilisateur utilisateur){
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("mot_de_passe", utilisateur.getMotDePasse());
        params.addValue("id", utilisateur.getNoUtilisateur());
        this.jdbcTemplate.update(UPDATE_USER_PASSWORD, params);
    }

    @Override
    public void deleteUser(Long idUtilisateur) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("idUtilisateur", idUtilisateur);
        this.jdbcTemplate.update(DELETE_USER_BY_ID, params);
    }

    @Override
    public void desactivateUser(long userId) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", userId);
        this.jdbcTemplate.update(UPDATE_USER_DESACTIVE, params);
    }

    @Override
    public void reactivateUser(long userId) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("no_utilisateur", userId);
        this.jdbcTemplate.update(UPDATE_USER_REACTIVE, params);
    }

    @Override
    public void sendEmail(String email) {}

    static class UtilisateurRowMapper implements RowMapper<Utilisateur> {

        @Override
        public Utilisateur mapRow(ResultSet rs, int rowNum) throws SQLException {
            Utilisateur user = new Utilisateur();

            user.setNoUtilisateur(rs.getInt("no_utilisateur"));
            user.setPseudo(rs.getString("pseudo"));
            user.setNom(rs.getString("nom"));
            user.setPrenom(rs.getString("prenom"));
            user.setEmail(rs.getString("email"));
            user.setTelephone(rs.getString("telephone"));
            user.setRue(rs.getString("rue"));
            user.setCodePostal(rs.getString("code_postal"));
            user.setVille(rs.getString("ville"));
            user.setMotDePasse(rs.getString("mot_de_passe"));
            user.setCredit(rs.getInt("credit"));
            user.setAdministrateur(rs.getBoolean("administrateur"));
            user.setActif(rs.getBoolean("actif"));

            return user;
        }
    }
}
