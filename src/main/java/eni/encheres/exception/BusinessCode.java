package eni.encheres.exception;

public class BusinessCode {

    public static final String PSEUDO_ALREADY_EXISTS = "Le pseudo existe déjà";

    public static final String EMAIL_ALREADY_EXISTS = "L'email existe déjà";

    public static final String INVALID_PSEUDO = "Le pseudo doit être constitué uniquement de lettres et de chiffres";

    public static final String INVALID_EMAIL = "Le format de l'email est incorrect (xxx@xxx.xx)";

    public static final String PASSWORD_NOT_MATCH = "Les mot de passes ne sont pas identiques";

    public static final String VALIDATION_UTILISATEUR = "Aucun membre connecté.";
    public static final String VALIDATION_ARTICLE_NULL = "L'article ne peut pas être nul.";
    public static final String VALIDATION_ARTICLE_NOM_NULL = "Le nom de l'article ne peut pas être nul.";
    public static final String VALIDATION_ARTICLE_DESCRIPTION_NULL = "La description de l'article ne peut pas être nulle.";
    public static final String VALIDATION_ARTICLE_CATEGORIE_NULL = "La catégorie de l'article ne peut pas être nulle.";
    public static final String VALIDATION_ARTICLE_CATEGORIE_ID_INCONNU = "La catégorie de l'article est inconnue.";
    public static final String VALIDATION_ARTICLE_DDENCH_NULL = "La date de début d'enchère ne peut pas être nulle.";
    public static final String VALIDATION_ARTICLE_DFENCH_NULL = "La date de fin d'enchère ne peut pas être nulle.";
    public static final String VALIDATION_RETRAIT_RUE_NULL = "La rue de l'adresse ne peut être nulle.";
    public static final String VALIDATION_RETRAIT_CP_NULL = "Le CP de l'adresse ne peut être nul.";
    public static final String VALIDATION_RETRAIT_VILLE_NULL = "La ville de l'adresse ne peut être nulle.";
    public static final String VALIDATION_RETRAIT_NULL = "Le retrait ne peut pas être nul.";
    public static final String VALIDATION_ARTICLE_RETRAIT_ID_INCONNU = "Le retrait correspondant à l'article n'a pu être créé.";
}
