package eni.encheres.exception;

public class BusinessCode {

    public static final String VALIDATION_USER_PSEUDO_ALREADY_EXISTS = "Le pseudo existe déjà";

    public static final String VALIDATION_USER_EMAIL_ALREADY_EXISTS = "L'email existe déjà";

    public static final String VALIDATION_USER_INVALID_PSEUDO = "Le pseudo doit être constitué uniquement de lettres et de chiffres";

    public static final String VALIDATION_USER_INVALID_EMAIL = "Le format de l'email est incorrect (xxx@xxx.xx)";

    public static final String VALIDATION_USER_PASSWORD_NOT_MATCH = "Les mot de passes ne sont pas identiques";

    public static final String VALIDATION_USER_ACTUAL_PASSWORD_NOT_MATCH = "Le mot de passe actuel est incorrect";


    public static final String VALIDATION_ENCHERE_NOT_ENOUGH_CREDIT = "Vous n'avez pas assez de points pour réaliser cette enchère";

    public static final String VALIDATION_ENCHERE_UNDER_MINIMAL_PRICE = "Le prix renseigné est inférieur au prix de la plus haute enchère sur cet article";


}
