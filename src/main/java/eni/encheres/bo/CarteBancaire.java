package eni.encheres.bo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import static eni.encheres.exception.BusinessCode.*;

public class CarteBancaire {

    @NotNull
    @Pattern(regexp = "^[A-Za-zÀ-ÖØ-öø-ÿ\\s-]+$", message = VALIDATION_CARTECREDIT_NOM_TITULAIRE)
    private String nomTitulaire;

    @NotNull
    @Pattern(regexp = "\\d{16}", message = VALIDATION_CARTECREDIT_NUMERO_CARTE)
    private String numeroCarte;
    private String dateExpiration;

    @NotNull
    @Pattern(regexp = "\\d{3}", message = VALIDATION_CARTECREDIT_CRYPTOGRAMME)
    private String cryptogramme;

    @NotNull(message = VALIDATION_CARTECREDIT_MONTANT_NOT_NULL)
    @Positive(message = VALIDATION_CARTECREDIT_MONTANT_POSITIVE)
    private float montant;
    private float pointsCredites;

    public CarteBancaire() {
    }

    public CarteBancaire(String nomTitulaire, String numeroCarte, String dateExpiration, String cryptogramme, float montant, float pointsCredites) {
        this.nomTitulaire = nomTitulaire;
        this.numeroCarte = numeroCarte;
        this.dateExpiration = dateExpiration;
        this.cryptogramme = cryptogramme;
        this.montant = montant;
        this.pointsCredites = pointsCredites;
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

        public float getMontant() {
        return montant;
    }

    public void setMontant(float montant) {
        this.montant = montant;
    }

    public float getPointsCredites() {
        return pointsCredites;
    }

    public void setPointsCredites(float pointsCredites) {
        this.pointsCredites = pointsCredites;
    }

    @Override
    public String toString() {
        return "CarteBancaire{" +
                "nomTitulaire='" + nomTitulaire + '\'' +
                ", numeroCarte='" + numeroCarte + '\'' +
                ", dateExpiration='" + dateExpiration + '\'' +
                ", cryptogramme='" + cryptogramme + '\'' +
                ", montant=" + montant +
                ", pointsCredites=" + pointsCredites +
                '}';
    }
}
