package eni.encheres.bo;

public class CarteBancaire {
    private String nomTitulaire;
    private String numeroCarte;
    private String dateExpiration;
    private String cryptogramme;
    private Utilisateur utilisateur;
    private float montant;

    public CarteBancaire() {
    }

    public CarteBancaire(String nomTitulaire, String numeroCarte, String dateExpiration, String cryptogramme, Utilisateur utilisateur, float montant) {
        this.nomTitulaire = nomTitulaire;
        this.numeroCarte = numeroCarte;
        this.dateExpiration = dateExpiration;
        this.cryptogramme = cryptogramme;
    }

    public String getNomTitulaire() {
        return nomTitulaire;
    }

    public void setNomTitulaire(String nomTitulaire) {
        this.nomTitulaire = nomTitulaire;
    }

    public String getNumeroCarte() {
        return numeroCarte;
    }

    public void setNumeroCarte(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }

    public String getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(String dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public String getCryptogramme() {
        return cryptogramme;
    }

    public void setCryptogramme(String cryptogramme) {
        this.cryptogramme = cryptogramme;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public float getMontant() {
        return montant;
    }

    public void setMontant(float montant) {
        this.montant = montant;
    }
}
