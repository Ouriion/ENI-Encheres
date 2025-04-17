package eni.encheres.bo;

public enum EtatVente {
    ONGOING("en cours"),
    ENDED("terminée");

    private final String libelle;

    EtatVente(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
