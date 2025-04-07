package eni.encheres.bo;

import java.time.LocalDate;

public class Enchere {
    private LocalDate dateEnchere;
    private int montant_enchere;
    private int noUtilisateur;
    private int noArticle;

    public Enchere(LocalDate dateEnchere, int montant_enchere, int noUtilisateur, int noArticle) {
        this.dateEnchere = dateEnchere;
        this.montant_enchere = montant_enchere;
        this.noUtilisateur = noUtilisateur;
        this.noArticle = noArticle;
    }

    public Enchere() {

    }

    public LocalDate getDateEnchere() {
        return dateEnchere;
    }

    public void setDateEnchere(LocalDate dateEnchere) {
        this.dateEnchere = dateEnchere;
    }

    public int getMontant_enchere() {
        return montant_enchere;
    }

    public void setMontant_enchere(int montant_enchere) {
        this.montant_enchere = montant_enchere;
    }

    public int getNoUtilisateur() {
        return noUtilisateur;
    }

    public void setNoUtilisateur(int noUtilisateur) {
        this.noUtilisateur = noUtilisateur;
    }

    public int getNoArticle() {
        return noArticle;
    }

    public void setNoArticle(int noArticle) {
        this.noArticle = noArticle;
    }
}
