package eni.encheres.controller.converter;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bo.ArticleVendu;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToArticleConverter implements Converter<String, ArticleVendu> {

    private ArticleVenduService articleVenduService;

    public StringToArticleConverter(ArticleVenduService articleVenduService) {
        this.articleVenduService = articleVenduService;
    }

    @Override
    public ArticleVendu convert(String id) {
        System.out.println("Convert - " + id);
        return articleVenduService.consulterArticleVenduParId(Long.parseLong(id));
    }
}
