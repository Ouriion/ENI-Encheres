package eni.encheres.controller.converter;

import eni.encheres.bll.categorie.CategorieService;
import org.springframework.core.convert.converter.Converter;
import eni.encheres.bo.Categorie;
import org.springframework.stereotype.Component;

@Component
public class StringToCategorieConverter implements Converter<String, Categorie> {
    // Injection des services
    private final CategorieService service;

    public StringToCategorieConverter(CategorieService service) {
        this.service = service;
    }

    @Override
    public Categorie convert(String id) {
        int theId = Integer.parseInt(id);
        return service.consulterCategorieParId(theId);
    }
}


