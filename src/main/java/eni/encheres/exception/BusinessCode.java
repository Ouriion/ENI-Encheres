package eni.encheres.exception;

public class BusinessCode {

    public static final String VALIDATION_USER_PSEUDO_ALREADY_EXISTS = "Le pseudo existe déjà";
    public static final String VALIDATION_USER_EMAIL_ALREADY_EXISTS = "L'email existe déjà";
    public static final String VALIDATION_USER_INVALID_PSEUDO = "Le pseudo doit être constitué uniquement de lettres et de chiffres";
    public static final String VALIDATION_USER_INVALID_EMAIL = "Le format de l'email est incorrect (xxx@xxx.xx)";
    public static final String VALIDATION_USER_PASSWORD_NOT_MATCH = "Les mot de passes ne sont pas identiques";

    public static final String VALIDATION_USER_ACTUAL_PASSWORD_NOT_MATCH = "Le mot de passe actuel est incorrect";

    public static final String VALIDATION_EMAIL_NOT_FOUND = "Le mail renseigné est inconnu";

    public static final String VALIDATION_ENCHERE_NOT_ENOUGH_CREDIT = "Vous n'avez pas assez de points pour réaliser cette enchère";
    public static final String VALIDATION_ENCHERE_UNDER_MINIMAL_PRICE = "Le prix renseigné est inférieur au prix de la plus haute enchère sur cet article";

    public static final String VALIDATION_UTILISATEUR = "eni-encheres.form-vente.error.utilisateur";
    public static final String VALIDATION_ARTICLE_NULL = "eni-encheres.form-vente.error.article";
    public static final String VALIDATION_ARTICLE_NOM_NULL = "eni-encheres.form-vente.error.nom";
    public static final String VALIDATION_ARTICLE_DESCRIPTION_NULL = "eni-encheres.form-vente.error.description";
    public static final String VALIDATION_ARTICLE_CATEGORIE_NULL = "eni-encheres.form-vente.error.categorie";
    public static final String VALIDATION_ARTICLE_CATEGORIE_LIBELLE_NULL = "eni-encheres.administration.categorie-error-editer";
    public static final String VALIDATION_ARTICLE_CATEGORIE_ID_INCONNU = "eni-encheres.form-vente.error.categorie.id";
    public static final String VALIDATION_ARTICLE_DDENCH_NULL = "eni-encheres.form-vente.error.ddench";
    public static final String VALIDATION_ARTICLE_DDENCH_BEFORE_TODAY = "eni-encheres.form-vente.error.ddench.invalid";
    public static final String VALIDATION_ARTICLE_DFENCH_NULL = "eni-encheres.form-vente.error.dfench";
    public static final String VALIDATION_ARTICLE_DENCH_INVALIDE = "eni-encheres.form-vente.error.dench";
    public static final String VALIDATION_RETRAIT_RUE_NULL = "eni-encheres.form-vente.error.rue";
    public static final String VALIDATION_RETRAIT_CP_NULL = "eni-encheres.form-vente.error.cp";
    public static final String VALIDATION_RETRAIT_VILLE_NULL = "eni-encheres.form-vente.error.ville";
    public static final String VALIDATION_RETRAIT_NULL = "eni-encheres.form-vente.error.retrait";
    public static final String VALIDATION_ARTICLE_RETRAIT_ID_INCONNU = "eni-encheres.form-vente.error.retrait.id";
    public static final String VALIDATION_CATEGORIE_SUPPRESSION = "eni-encheres.administration.categorie-error-supprimer";

    public static final String VALIDATION_CARTECREDIT_NOM_TITULAIRE = "eni-encheres.form-vente.error.titulaire";
    public static final String VALIDATION_CARTECREDIT_NUMERO_CARTE = "eni-encheres.credit.error.numeroCarte";
    public static final String VALIDATION_CARTECREDIT_CRYPTOGRAMME = "eni-encheres.credit.error.cryptogramme";
    public static final String VALIDATION_CARTECREDIT_MONTANT_NOT_NULL = "eni-encheres.credit.error.montant";
    public static final String VALIDATION_CARTECREDIT_MONTANT_POSITIVE = "eni-encheres.credit.error.montant.positive";
    public static final String VALIDATION_CARTECREDIT_PAIEMENT_INFOS = "eni-encheres.erreur.paiement.infos";
}
