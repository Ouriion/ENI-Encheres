package eni.encheres.dto;

import java.time.LocalDate;

public class EncherisseurDTO {

    private LocalDate dateEnchere;
    private long noUtilisateur;
    private String pseudo;
    private float montantEnchere;

    public EncherisseurDTO() {
    }

    public EncherisseurDTO(LocalDate dateEnchere, long noUtilisateur, String pseudo, float montantEnchere) {
        this.dateEnchere = dateEnchere;
        this.noUtilisateur = noUtilisateur;
        this.pseudo = pseudo;
        this.montantEnchere = montantEnchere;
    }

    public LocalDate getDateEnchere() {
        return dateEnchere;
    }

    public void setDateEnchere(LocalDate dateEnchere) {
        this.dateEnchere = dateEnchere;
    }

    public long getNoUtilisateur() {
        return noUtilisateur;
    }

    public void setNoUtilisateur(long noUtilisateur) {
        this.noUtilisateur = noUtilisateur;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public float getMontantEnchere() {
        return montantEnchere;
    }

    public void setMontantEnchere(float montantEnchere) {
        this.montantEnchere = montantEnchere;
    }

    @Override
    public String toString() {
        return "EncherisseurDTO{" +
                "dateEnchere=" + dateEnchere +
                ", noUtilisateur=" + noUtilisateur +
                ", pseudo='" + pseudo + '\'' +
                ", montantEnchere=" + montantEnchere +
                '}';
    }
}
