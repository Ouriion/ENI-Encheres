package eni.encheres.bo.helper;

import org.thymeleaf.util.StringUtils;

public class RechercheHelper {
    private String typeArticleRadio = "achats";
    private String status = null;
    private String recherche = null;
    private String categorieSearchNo = null;


    public void setRechercheAvancee(String typeArticleRadio, String[] status){
        this.typeArticleRadio = typeArticleRadio;
        this.status = StringUtils.join(status, " ");
    }

    public String getRechercheAvanceeType(){
        return typeArticleRadio;
    }

    public String getRechercheAvanceeStatus(){
        return status;
    }

    public String getCategorieSearchNo() {
        return categorieSearchNo;
    }

    public void setCategorieSearchNo(String categorieSearchNo) {
        this.categorieSearchNo = categorieSearchNo;
    }

    public String getRecherche() {
        return recherche;
    }

    public void setRecherche(String recherche) {
        this.recherche = recherche;
    }
}
