package eni.encheres.bll.articlevendu.impl;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bll.retrait.RetraitService;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.EtatVente;
import eni.encheres.bo.Retrait;
import eni.encheres.dao.articlevendu.ArticleVenduDAO;
import eni.encheres.exception.BusinessCode;
import eni.encheres.exception.BusinessException;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import eni.encheres.bo.Categorie;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ArticleVenduServiceImpl implements ArticleVenduService {
    
    private List<ArticleVendu> articlesVenduList;

    private  final RetraitService retraitService;
    private final ArticleVenduDAO articleVenduDAO;
    private final CategorieService categorieService;
    
    public ArticleVenduServiceImpl(
            RetraitService retraitService, 
            ArticleVenduDAO articleVenduDAO,
            CategorieService categorieService) {
        this.retraitService = retraitService;
        this.articleVenduDAO = articleVenduDAO;
        this.categorieService = categorieService;
    }
    
    public List<ArticleVendu> getArticlesVendu() {
        if(articlesVenduList == null) {
            initializeArticlesVenduList();
        }
        return articlesVenduList;
    }

    public void setArticlesVenduList(List<ArticleVendu> articlesVenduList) {
        this.articlesVenduList = articlesVenduList;
    }

    public void initializeArticlesVenduList() {
        LocalDate TODAY = LocalDate.now();
        articlesVenduList = consulterArticles()
                .stream().filter(articleVendu -> articleVendu.getDateFinEncheres().isAfter(TODAY) || articleVendu.getDateFinEncheres().isEqual(TODAY)).toList();
    }

    @Override
    public List<ArticleVendu> consulterArticles() {
        return articleVenduDAO.findAll();
    }

    @Override
    public List<ArticleVendu> consulterArticlesEnCoursParEnchereur(long enchereurId) {
        return articleVenduDAO.getArticleVenduByEnchereur(enchereurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParEnchereurRemportee(long enchereurId) {
        return articleVenduDAO.getArticleVenduRemporteByEnchereur(enchereurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParVendeurEnCours(long vendeurId) {
        return articleVenduDAO.getArticleVenduByVendeurEnCours(vendeurId);
    }

    public void updatePrixVente(ArticleVendu articleVendu) {
        articleVenduDAO.updatePrixVente(articleVendu);
    }

    @Override
    public void supprimerArticlesEnCoursParVendeur(long userId) {
        articleVenduDAO.deleteArticlesEnCoursByVendeur(userId);
    }

    @Override
    public void supprimerArticleParNoArticle(long idArticleVendu) {
        articleVenduDAO.deleteArticlesVenduByNum(idArticleVendu);
    }

    public List<ArticleVendu> consulterArticlesParVendeurNonDebutees(long vendeurId) {
        return articleVenduDAO.getArticleVenduByVendeurNonDebutees(vendeurId);
    }

    @Override
    public List<ArticleVendu> consulterArticlesParVendeurTerminee(long vendeurId) {
        return articleVenduDAO.getArticleVenduByVendeurTerminees(vendeurId);
    }

    @Override
    public ArticleVendu consulterArticleVenduParId(long id) {
        return articleVenduDAO.getArticleVenduById(id);
    }

    @Override
    @Transactional
    public void creerArticleVendu(ArticleVendu articleVendu) throws BusinessException {
        verifierArticleVendu(articleVendu);

        articleVendu.setPrixVente(0);
        articleVendu.setEtatVente(EtatVente.ONGOING.getLibelle());
        articleVenduDAO.creer(articleVendu);

        long noArticle = articleVendu.getNoArticle();
        Retrait retrait = articleVendu.getRetrait();
        retraitService.creerRetrait(retrait, noArticle);
    }

    @Override
    @Transactional
    public void modifierArticleVendu(ArticleVendu articleVendu) throws BusinessException {
        articleVendu.getRetrait().setArticleVendu(consulterArticleVenduParId(articleVendu.getNoArticle()));
        verifierArticleVendu(articleVendu);
        articleVendu.setPrixVente(0);
        articleVenduDAO.updateArticleVendu(articleVendu);
        retraitService.updateRetrait(articleVendu.getRetrait(), articleVendu.getNoArticle());
    }

    @Override
    public void supprimerTousArticlesParVendeur(long userId) {
        articleVenduDAO.deleteAllArticlesByVendeur(userId);
    }

    @Override
    public void updateEtatVente(ArticleVendu articleVendu) {
        this.articleVenduDAO.updateStateVente(articleVendu);
    }

    /**
     * Méthode qui vérifie tous les paramètres de l'article enregistré et renvoie une exception si l'un des paramètres n'est pas validé
     * @param articleVendu l'article à vérifier
     * @throws BusinessException jetée si l'un des paramètres n'est pas valide
     */
    private void verifierArticleVendu(ArticleVendu articleVendu) throws BusinessException {
        BusinessException be = new BusinessException();
        boolean isValid = true;
        isValid &= validerArticleVendu(articleVendu, be);
        isValid &= validerNomArticle(articleVendu.getNomArticle(), be);
        isValid &= validerDescriptionArticle(articleVendu.getDescription(), be);
        isValid &= validerCategorie(articleVendu.getCategorie(), be);
        isValid &= validerdDateDebutEncheres(articleVendu.getDateDebutEncheres(), be);
        isValid &= validerDateFinEncheres(articleVendu.getDateFinEncheres(), articleVendu.getDateDebutEncheres(),be);

        try {
            isValid &= retraitService.validerRetrait(articleVendu.getRetrait(), articleVendu.getNoArticle());
        } catch (BusinessException e) {
            List<String> exceptions = e.getKeys();
            be.getKeys().addAll(exceptions);
        }

        if (!isValid) {
            throw be;
        }
    }

    /**
     * Validation d'un article vendu
     */
    private boolean validerArticleVendu(ArticleVendu a, BusinessException be) {
        if (a == null) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_NULL);
            return false;
        }
        return true;
    }

    // Nom doit tree non nul
    private boolean validerNomArticle(String nomArticle, BusinessException be) {
        if (nomArticle == null || nomArticle.isBlank()) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_NOM_NULL);
            return false;
        }
        return true;
    }

    // Description doit être non nulle
    private boolean validerDescriptionArticle(String description, BusinessException be) {
        if (description == null || description.isBlank()) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_DESCRIPTION_NULL);
            return false;
        }
        return true;
    }

    private boolean validerCategorie(Categorie categorie, BusinessException be) {
        if (categorie == null) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_CATEGORIE_NULL);
            return false;
        }

        // Valider que l'identifiant de la categorie est valide
        if (categorie.getNoCategorie() <= 0) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_CATEGORIE_ID_INCONNU);
            return false;
        }

        // Valider que l'identifiant de la catégorie existe en base
        // L'id doit exister - s'il n'existe pas il y aura levée de l'exception
        // DataAccessException
        // Il faut gérer les 2 cas
        try {
            Categorie categorieEnBase = categorieService.consulterCategorieParId(categorie.getNoCategorie());
            if (categorieEnBase == null) {
                be.addKey(BusinessCode.VALIDATION_ARTICLE_CATEGORIE_ID_INCONNU);
                return false;
            }
        } catch (DataAccessException e) {
            // Impossible de trouver le genre
            be.addKey(BusinessCode.VALIDATION_ARTICLE_CATEGORIE_ID_INCONNU);
            return false;
        }

        return true;
    }

    // DateDebutEncheres doit être non nulle
    private boolean validerdDateDebutEncheres(LocalDate dateDebutEncheres, BusinessException be) {
        if (dateDebutEncheres == null) {
            be.addKey(BusinessCode.VALIDATION_ARTICLE_DDENCH_NULL);
            return false;
        }
        return true;
    }

    // dateFinEncheres doit être non nulle
    private boolean validerDateFinEncheres(LocalDate dateFinEncheres, LocalDate dateDebutEncheres, BusinessException be) {
        if (dateFinEncheres == null) {
            be.addKey(
                    BusinessCode.VALIDATION_ARTICLE_DFENCH_NULL);
            return false;
        }

        if (dateFinEncheres.isBefore(dateDebutEncheres)) {
            be.addKey(
                    BusinessCode.VALIDATION_ARTICLE_DENCH_INVALIDE);
            return false;
        }

        return true;
    }

}

