package eni.encheres.bo;

import java.time.LocalDate;

public class Enchere {
    private LocalDate dateEnchere;
    private float montant_enchere;
    private Utilisateur utilisateur;
    private ArticleVendu articleVendu;

    public Enchere(LocalDate dateEnchere, float montant_enchere, Utilisateur utilisateur, ArticleVendu articleVendu) {
        this.dateEnchere = dateEnchere;
        this.montant_enchere = montant_enchere;
        this.utilisateur = utilisateur;
        this.articleVendu = articleVendu;
    }

    public Enchere() {
    }

    public Enchere() {

    }

    public LocalDate getDateEnchere() {
        return dateEnchere;
    }

    public void setDateEnchere(LocalDate dateEnchere) {
        this.dateEnchere = dateEnchere;
    }

    public float getMontant_enchere() {
        return montant_enchere;
    }

    public void setMontant_enchere(float montant_enchere) {
        this.montant_enchere = montant_enchere;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public ArticleVendu getArticleVendu() {
        return articleVendu;
    }

    public void setArticleVendu(ArticleVendu articleVendu) {
        this.articleVendu = articleVendu;
    }
}
