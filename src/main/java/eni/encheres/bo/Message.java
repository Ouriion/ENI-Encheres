package eni.encheres.bo;

import java.time.LocalDateTime;

public class Message {
    private long id;
    private Utilisateur from_utilisateur;
    private Utilisateur to_utilisateur;
    private boolean lu;
    private LocalDateTime date_envoi;
    private String sujet;
    private String message;

    public Message(long id, Utilisateur from_utilisateur, Utilisateur to_utilisateur, boolean lu, LocalDateTime date_envoi, String sujet, String message) {
        this.id = id;
        this.from_utilisateur = from_utilisateur;
        this.to_utilisateur = to_utilisateur;
        this.lu = lu;
        this.date_envoi = date_envoi;
        this.sujet = sujet;
        this.message = message;
    }

    public Message() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Utilisateur getSender() {
        return from_utilisateur;
    }

    public void setSender(Utilisateur from_utilisateur) {
        this.from_utilisateur = from_utilisateur;
    }

    public Utilisateur getRecipient() {
        return to_utilisateur;
    }

    public void setRecipient(Utilisateur to_utilisateur) {
        this.to_utilisateur = to_utilisateur;
    }

    public boolean isLu() {
        return lu;
    }

    public void setLu(boolean lu) {
        this.lu = lu;
    }

    public LocalDateTime getDateEnvoi() {
        return date_envoi;
    }

    public void setDateEnvoi(LocalDateTime date_envoi) {
        this.date_envoi = date_envoi;
    }

    public String getSujet() {
        return sujet;
    }

    public void setSujet(String sujet) {
        this.sujet = sujet;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Message{" +
                "from_utilisateur=" + from_utilisateur +
                ", to_utilisateur=" + to_utilisateur +
                ", lu=" + lu +
                ", date_envoi=" + date_envoi +
                ", sujet='" + sujet + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
