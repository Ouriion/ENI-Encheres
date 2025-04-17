package eni.encheres.bo;

public enum EtatVente {
    ONGOING("en cours"),
    ENDED("terminée");

    private String libelle;

    EtatVente(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
