package eni.encheres.dao.messages.impl;

import eni.encheres.bo.Message;
import eni.encheres.bo.Utilisateur;
import eni.encheres.dao.messages.MessageDAO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class MessageDAOImpl implements MessageDAO {
    private static final String SELECTED = "id, from_no_utilisateur, to_no_utilisateur, lu, date_envoi, message, sujet, " +
            "T.no_utilisateur as recipient_no_utilisateur, T.pseudo as recipient_pseudo, T.nom as recipient_nom, T.prenom as recipient_prenom, T.email as recipient_email, T.telephone as recipient_telephone, T.rue as recipient_rue, T.code_postal as recipient_code_postal, T.ville as recipient_ville, T.credit as recipient_credit, T.administrateur as recipient_administrateur, " +
            "F.no_utilisateur as sender_no_utilisateur, F.pseudo as sender_pseudo, F.nom as sender_nom, F.prenom as sender_prenom, F.email as sender_email, F.telephone as sender_telephone, F.rue as sender_rue, F.code_postal as sender_code_postal, F.ville as sender_ville, F.credit as sender_credit, F.administrateur as sender_administrateur";
    private static final String FIND_ALL = "SELECT "+ SELECTED +" FROM UTILISATEURS_MESSAGES INNER JOIN UTILISATEURS AS F ON from_no_utilisateur = F.no_utilisateur INNER JOIN UTILISATEURS AS T ON to_no_utilisateur = T.no_utilisateur ORDER BY date_envoi DESC;";
    private static final String SELECT_BY_ID = "SELECT "+ SELECTED +" FROM UTILISATEURS_MESSAGES INNER JOIN UTILISATEURS AS F ON from_no_utilisateur = F.no_utilisateur INNER JOIN UTILISATEURS AS T ON to_no_utilisateur = T.no_utilisateur WHERE ID = ? ORDER BY date_envoi DESC;";
    private static final String SELECT_BY_SENDER = "SELECT "+ SELECTED +" FROM UTILISATEURS_MESSAGES INNER JOIN UTILISATEURS AS F ON from_no_utilisateur = F.no_utilisateur INNER JOIN UTILISATEURS AS T ON to_no_utilisateur = T.no_utilisateur WHERE from_no_utilisateur = ? ORDER BY date_envoi DESC;";
    private static final String SELECT_BY_RECIPIENT = "SELECT "+ SELECTED +" FROM UTILISATEURS_MESSAGES INNER JOIN UTILISATEURS AS F ON from_no_utilisateur = F.no_utilisateur INNER JOIN UTILISATEURS AS T ON to_no_utilisateur = T.no_utilisateur WHERE to_no_utilisateur = ? ORDER BY date_envoi DESC;";
    private static final String SELECT_TO_READ_BY_RECIPIENT = "SELECT COUNT(*) FROM UTILISATEURS_MESSAGES WHERE to_no_utilisateur = ? AND lu = '0';";
    private static final String UPDATE_MESSAGE_LU = "UPDATE UTILISATEURS_MESSAGES SET lu = 1 WHERE id = ?";
    private static final String INSERT_NEW_MESSAGE = "INSERT INTO UTILISATEURS_MESSAGES (from_no_utilisateur, to_no_utilisateur, date_envoi, message, sujet) VALUES (:sender, :recipient, GETDATE(), :message, :sujet)";

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public MessageDAOImpl(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public Message read(long id) {
        return jdbcTemplate.queryForObject(SELECT_BY_ID, new MessageRowMapper(), id);
    }

    @Override
    public List<Message> findAll() {
        return jdbcTemplate.query(FIND_ALL, new MessageRowMapper());

    }

    @Override
    public List<Message> findAllByRecipient(long recipientId) {
        return jdbcTemplate.query(SELECT_BY_RECIPIENT, new MessageRowMapper(), recipientId);
    }

    @Override
    public List<Message> findAllBySender(long senderId) {
        return jdbcTemplate.query(SELECT_BY_SENDER, new MessageRowMapper(), senderId);
    }

    @Override
    public int findMessageToReadByRecipient(long recipientId) {
        Integer count = jdbcTemplate.queryForObject(SELECT_TO_READ_BY_RECIPIENT, Integer.class, recipientId);
        return count == null ? 0 : count;
    }

    @Override
    public void updateMessageLu(long idMessage) {
        jdbcTemplate.update(UPDATE_MESSAGE_LU, idMessage);
    }

    @Override
    public void insertMessage(Message message) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("sender", message.getSender().getNoUtilisateur());
        params.addValue("recipient", message.getRecipient().getNoUtilisateur());
        params.addValue("message", message.getMessage());
        params.addValue("sujet", message.getSujet());

        namedParameterJdbcTemplate.update(INSERT_NEW_MESSAGE, params);
    }

    static class MessageRowMapper implements RowMapper<Message> {

        @Override
        public Message mapRow(ResultSet rs, int rowNum) throws SQLException {
            Message message = new Message();
            message.setId(rs.getLong("id"));
            message.setDateEnvoi(rs.getTimestamp("date_envoi").toLocalDateTime());
            message.setMessage(rs.getString("message"));
            message.setSujet(rs.getString("sujet"));
            message.setLu(rs.getBoolean("lu"));

            Utilisateur sender = new Utilisateur();
            sender.setNoUtilisateur(rs.getInt("sender_no_utilisateur"));
            sender.setPseudo(rs.getString("sender_pseudo"));
            sender.setNom(rs.getString("sender_nom"));
            sender.setPrenom(rs.getString("sender_prenom"));
            sender.setEmail(rs.getString("sender_email"));
            sender.setTelephone(rs.getString("sender_telephone"));
            sender.setRue(rs.getString("sender_rue"));
            sender.setCodePostal(rs.getString("sender_code_postal"));
            sender.setVille(rs.getString("sender_ville"));
            sender.setCredit(rs.getInt("sender_credit"));
            sender.setAdministrateur(rs.getBoolean("sender_administrateur"));

            message.setSender(sender);

            Utilisateur recipient = new Utilisateur();
            recipient.setNoUtilisateur(rs.getInt("recipient_no_utilisateur"));
            recipient.setPseudo(rs.getString("recipient_pseudo"));
            recipient.setNom(rs.getString("recipient_nom"));
            recipient.setPrenom(rs.getString("recipient_prenom"));
            recipient.setEmail(rs.getString("recipient_email"));
            recipient.setTelephone(rs.getString("recipient_telephone"));
            recipient.setRue(rs.getString("recipient_rue"));
            recipient.setCodePostal(rs.getString("recipient_code_postal"));
            recipient.setVille(rs.getString("recipient_ville"));
            recipient.setCredit(rs.getInt("recipient_credit"));
            recipient.setAdministrateur(rs.getBoolean("recipient_administrateur"));

            message.setRecipient(recipient);

            return message;
        }
    }
}
