package eni.encheres.controller.converter;


import eni.encheres.bll.articlevendu.ArticleVenduService;
import org.springframework.core.convert.converter.Converter;
import eni.encheres.bo.Categorie;
import org.springframework.stereotype.Component;

@Component
public class StringToCategorieConverter implements Converter<String, Categorie> {
    // Injection des services
    private ArticleVenduService service;

    public StringToCategorieConverter(ArticleVenduService service) {
        System.out.println("StringToCoursConverter - setCoursService");
        this.service = service;
    }

    @Override
    public Categorie convert(String id) {
        System.out.println("Convert - " + id);
        Integer theId = Integer.parseInt(id);
        return service.consulterCategorieParId(theId);
    }
}


