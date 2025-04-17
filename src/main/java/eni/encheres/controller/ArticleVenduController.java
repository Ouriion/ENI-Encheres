package eni.encheres.controller;

import eni.encheres.bll.articlevendu.ArticleVenduService;
import eni.encheres.bll.retrait.RetraitService;
import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.helper.PaginationHelper;
import eni.encheres.bo.helper.RechercheHelper;
import eni.encheres.bo.utils.NameUtils;
import eni.encheres.dto.EncherisseurDTO;
import eni.encheres.bo.ArticleVendu;
import eni.encheres.bo.Categorie;
import eni.encheres.bo.Retrait;
import eni.encheres.bo.Utilisateur;
import eni.encheres.exception.BusinessCode;
import eni.encheres.exception.BusinessException;
import eni.encheres.bll.categorie.CategorieService;
import eni.encheres.bll.enchere.EnchereService;
import eni.encheres.bo.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.thymeleaf.util.StringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.*;

@Controller
@SessionAttributes({  "articlesSession" })
public class ArticleVenduController {

    private final ArticleVenduService articleVenduService;
    private final EnchereService enchereService;
    private final CategorieService categorieService;
    private final RetraitService retraitService;
    private final UtilisateurService utilisateurService;
    private RechercheHelper rechercheHelper = new RechercheHelper();

    @Value("${file.uploadDir}")
    private String uploadDir;

    public ArticleVenduController(
            ArticleVenduService articleVenduService,
            EnchereService enchereService,
            CategorieService categorieService,
            RetraitService retraitService,
            UtilisateurService utilisateurService) {
        this.articleVenduService = articleVenduService;
        this.enchereService = enchereService;
        this.categorieService = categorieService;
        this.retraitService = retraitService;
        this.utilisateurService = utilisateurService;
    }

    @GetMapping()
    public String getListArticleVendu(
            Model model,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            @RequestParam(value = "page", required = false, defaultValue = "-1") String page
    ) {
        int pageNum = Integer.parseInt(page);
        if (pageNum == -1) {
            rechercheHelper = new RechercheHelper();
            articleVenduService.initializeArticlesVenduList();
            pageNum = 1;
        }
        List<ArticleVendu> todayArticles = articleVenduService.getArticlesVendu();
        int pagination = todayArticles.size() / 6;
        if (todayArticles.size() % 6 != 0) {
            pagination++;
        }

        if (pageNum > pagination || pageNum < 1) {
            return "redirect:/";
        }

        List<ArticleVendu> articles = todayArticles.subList((pageNum - 1) * 6, Math.min(todayArticles.size(), pageNum * 6));

        model.addAttribute("pagination", new PaginationHelper(pagination, pageNum));

        model.addAttribute("articles", articles);

        model.addAttribute("categorieSearch", rechercheHelper.getCategorieSearchNo());
        model.addAttribute("recherche", rechercheHelper.getRecherche());

        String type = "achats";
        String status = null;
        if (utilisateurConnecte != null && utilisateurConnecte.getPseudo() != null) {
            type = rechercheHelper.getRechercheAvanceeType();
            status = rechercheHelper.getRechercheAvanceeStatus();
        }
        model.addAttribute("typeArticleRadio", type);
        model.addAttribute("status", status);

        model.addAttribute("today", LocalDate.now());
        model.addAttribute("uploadPath", "ImageUpload/");

        return "index";
    }

    @PostMapping()
    public String searchArticleVendu(
            Model model,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            @RequestParam("categorieSearchNo") String categorieSearchNo,
            @RequestParam("recherche") String recherche,
            @RequestParam(value = "typeArticleRadio", required = false) String typeArticleRadio,
            @RequestParam(value = "status", required = false) String[] status
    ) {
        articleVenduService.initializeArticlesVenduList();
        List<ArticleVendu> todayArticles = articleVenduService.getArticlesVendu();

        model.addAttribute("typeArticleRadio", typeArticleRadio);
        model.addAttribute("status", StringUtils.join(status, " "));

        List<ArticleVendu> articles = new ArrayList<>();
        if (utilisateurConnecte != null && utilisateurConnecte.getPseudo() != null) {
            rechercheHelper.setRechercheAvancee(typeArticleRadio, status);
            switch (typeArticleRadio) {
                case "achats":
                    if (status != null) {
                        //encheresOuvertes, encheresEnCours, encheresRemportees
                        if (Arrays.stream(status).toList().contains("encheresOuvertes")) {
                            //RAS, statut de base de la liste
                            articles.addAll(todayArticles);
                        }
                        if (Arrays.stream(status).toList().contains("encheresEnCours")) {
                            articles.addAll(articleVenduService.consulterArticlesEnCoursParEnchereur(utilisateurConnecte.getNoUtilisateur()));
                        }
                        if (Arrays.stream(status).toList().contains("encheresRemportees")) {
                            articles.addAll(articleVenduService.consulterArticlesParEnchereurRemportee(utilisateurConnecte.getNoUtilisateur()));
                        }
                    }
                    break;
                case "ventes":
                    if (status != null) {
                        //mesVentesEnCours, mesVentesNonDebutees, mesVentesTerminees
                        if (Arrays.stream(status).toList().contains("mesVentesEnCours")) {
                            articles.addAll(articleVenduService.consulterArticlesParVendeurEnCours(utilisateurConnecte.getNoUtilisateur()));
                        }
                        if (Arrays.stream(status).toList().contains("mesVentesNonDebutees")) {
                            articles.addAll(articleVenduService.consulterArticlesParVendeurNonDebutees(utilisateurConnecte.getNoUtilisateur()));
                        }
                        if (Arrays.stream(status).toList().contains("mesVentesTerminees")) {
                            articles.addAll(articleVenduService.consulterArticlesParVendeurTerminee(utilisateurConnecte.getNoUtilisateur()));
                        }
                    }
                    break;
                default:
                    articles = todayArticles;
                    break;
            }
            articles = new ArrayList<>(new LinkedHashSet<>(articles));
        } else {
            articles = todayArticles;
        }

        rechercheHelper.setRecherche(recherche);
        model.addAttribute("recherche", recherche);
        if (recherche != null && !recherche.isEmpty()) {
            String rechercheTraite = NameUtils.stripDiacritics(recherche).toLowerCase().trim();
            articles = articles.stream().filter(articleVendu -> {
                String nomTraite = NameUtils.stripDiacritics(articleVendu.getNomArticle()).toLowerCase();
                return nomTraite.contains(rechercheTraite);
            }).toList();
        }

        rechercheHelper.setCategorieSearchNo(categorieSearchNo);
        model.addAttribute("categorieSearch", categorieSearchNo);
        if (categorieSearchNo != null) {
            int numeroCategorie = Integer.parseInt(categorieSearchNo);
            if (numeroCategorie != 0) {
                articles = articles.stream().filter(articleVendu -> articleVendu.getCategorie().getNoCategorie() == numeroCategorie).toList();
            }
        }

        int pagination = articles.size() / 6;
        if (articles.size() % 6 != 0) {
            pagination++;
        }
        model.addAttribute("pagination", new PaginationHelper(pagination, 1));

        articleVenduService.setArticlesVenduList(articles);
        model.addAttribute("articles", articles.subList(0, Math.min(articles.size(), 6)));
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("uploadPath", "ImageUpload/");

        return "index";
    }

    @GetMapping("/creer-vente")
    public String displayCreateArticle(
            Model model,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte
    ) {
        if(utilisateurConnecte != null && utilisateurConnecte.getNoUtilisateur() >= 1) {
            List<Categorie> categories = categorieService.consulterCategories();
            ArticleVendu article = new ArticleVendu();
            Retrait retrait = new Retrait(utilisateurConnecte.getRue(),
                    utilisateurConnecte.getCodePostal(),
                    utilisateurConnecte.getVille());
            article.setRetrait(retrait);
            model.addAttribute("articleVendu", article);
            model.addAttribute("categories", categories);
            return "vente/view-creer-vente";
        }
        return "redirect:/login";
    }

    @PostMapping("/creer-vente")
    public String createArticle(
            Model model,
            @ModelAttribute("articleVendu") ArticleVendu articleVendu,
            BindingResult bindingResult,
            @RequestParam("photo") MultipartFile photo,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            RedirectAttributes redirectAttributes
    ) {
        if (utilisateurConnecte != null && utilisateurConnecte.getNoUtilisateur() >= 1) {
            System.out.println("Utilisateur connecté");

            if (!bindingResult.hasErrors()) {
                try {
                    articleVendu.setUtilisateur(utilisateurConnecte);
                    articleVenduService.creerArticleVendu(articleVendu);
                    redirectAttributes.addFlashAttribute("success", true);
                    redirectAttributes.addFlashAttribute("messageModal", "eni-encheres.modal.article");
                    if (photo != null && !photo.isEmpty()) {
                        try {
                            System.out.println("creation de l'image");
                            saveImage(photo, articleVendu.getNoArticle());
                            articleVendu.setPhoto(photo);
                        } catch (IOException e) {
                            throw new BusinessException("Erreur lors de l'enregistrement de l'image");
                        }
                    }
                    return "redirect:/";
                } catch (BusinessException e) {
                    System.err.println(e.getKeys());
                    e.getKeys().forEach(key -> {
                        ObjectError error = new ObjectError("globalError", key);
                        bindingResult.addError(error);
                    });
                }
            } else {
                System.out.println("Aucun utilisateur en session");
                ObjectError error = new ObjectError("globalError", BusinessCode.VALIDATION_UTILISATEUR);
                bindingResult.addError(error);
            }
        }

        List<Categorie> categories = categorieService.consulterCategories();
        model.addAttribute("categories", categories);

      return "vente/view-creer-vente";
    }

    private void saveImage(MultipartFile photo, Long noArticle) throws IOException {
        String fileName = noArticle.toString();
        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        try (InputStream inputStream = photo.getInputStream()) {
            Path filePath = uploadPath.resolve(fileName);
            if (Files.exists(filePath)) {
                Files.delete(filePath);
            }
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("FIN DE LA COPIE DE L'IMAGE");
            System.out.println(fileName + " " + filePath);
        }
    }

    @GetMapping("/annuler-vente")
    public String confirmAnnulerVente(
            RedirectAttributes redirectAttributes,
            @RequestParam("id") Long idArticleVendu
    ) {
        redirectAttributes.addFlashAttribute("question", true);
        redirectAttributes.addFlashAttribute("action", "/annuler-vente?id=" + idArticleVendu);
        redirectAttributes.addFlashAttribute("messageModal", "eni-encheres.modal.confirmer-annuler-vente");
        redirectAttributes.addFlashAttribute("msgBtnAnnuler", "eni-encheres.modal.confirmer-annuler-vente.btn.annuler");
        redirectAttributes.addFlashAttribute("msgBtnConfirmer", "eni-encheres.modal.confirmer-annuler-vente.btn.confirmer");
        return "redirect:/details-vente?id=" + idArticleVendu;
    }

    @PostMapping("/annuler-vente")
    public String annulerVente(
            RedirectAttributes redirectAttributes,
            @RequestParam("id") Long idArticleVendu
    ) {
        ArticleVendu articleVendu = articleVenduService.consulterArticleVenduParId(idArticleVendu);

        if (articleVendu != null && articleVendu.getDateDebutEncheres().isBefore(LocalDate.now())) {
            retraitService.supprimerRetraitParNoArticle(idArticleVendu);
            articleVenduService.supprimerArticleParNoArticle(idArticleVendu);
            redirectAttributes.addFlashAttribute("success", true);
            redirectAttributes.addFlashAttribute("messageModal", "eni-encheres.modal.vente-annulee");
        }

        return "redirect:/";
    }

    @GetMapping("/details-vente")
    public String displayDetailVente(
            @RequestParam("id") Long idArticleVendu,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            @ModelAttribute("success") String success,
            Model model
    ) {
        ArticleVendu articleVendu = articleVenduService.consulterArticleVenduParId(idArticleVendu);
        // A garder pour les tests
//        articleVendu.setDateFinEncheres(LocalDate.now().minusDays(1));
//        articleVendu.setDateDebutEncheres(LocalDate.now().plusDays(1));
        Enchere derniereEnchere = enchereService.getHighestPriceByNoArticle(idArticleVendu);

        List<EncherisseurDTO> encherisseurDTOList = enchereService.consulterTousEncherisseursParIdArticle(idArticleVendu);

        float minValue;
        if (derniereEnchere != null) {
            minValue = derniereEnchere.getMontantEnchere();
        } else {
            minValue = articleVendu.getMiseAPrix();
        }
        addAttributesToModelForDetailsVente(model, encherisseurDTOList, utilisateurConnecte, minValue, articleVendu, derniereEnchere);

        return "vente/view-details-vente";
    }

    @GetMapping("/modifier-vente")
    String displayModifyVente(
            @RequestParam("id") Long idArticleVendu,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            Model model
    ) {
        String fileName = idArticleVendu.toString();
        Path uploadPath = Paths.get(uploadDir);
        Path filePath = uploadPath.resolve(fileName);
        ArticleVendu articleVendu = articleVenduService.consulterArticleVenduParId(idArticleVendu);
        try {
            MultipartFile photo = createMultipartFile(filePath);
            articleVendu.setPhoto(photo);
        } catch (IOException e) {
            articleVendu.setPhoto(null);
        }
        model.addAttribute("utilisateur", utilisateurConnecte);
        model.addAttribute("dateDuJour", LocalDate.now());
        model.addAttribute("articleVendu", articleVendu);
        model.addAttribute("uploadPath", "ImageUpload/");

        return "vente/view-modifier-vente";
    }

    @PostMapping("/modifier-vente")
    String updateVente(
            @ModelAttribute("articleVendu") ArticleVendu articleVendu,
            @RequestParam("id") long idArticleVendu,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            @RequestParam("photo") MultipartFile photo,
            BindingResult bindingResult,
            Model model
    ) {
        articleVendu.setUtilisateur(utilisateurConnecte);
        articleVendu.setNoArticle(idArticleVendu);

        if (photo != null && !photo.isEmpty()) {
            try {
                saveImage(photo, articleVendu.getNoArticle());
                articleVendu.setPhoto(photo);
            } catch (IOException e) {
                throw new BusinessException("Erreur lors de la mise à jour de l'image");
            }
        }

        if (!bindingResult.hasErrors()) {
            try {
                articleVenduService.modifierArticleVendu(articleVendu);
            } catch (BusinessException e) {
                System.err.println(e.getKeys());
                List<String> listErrors = e.getKeys();
                model.addAttribute("listErrors", listErrors);
                return "vente/view-modifier-vente";
            }
        }
        return "redirect:/details-vente";
    }

    private MultipartFile createMultipartFile(Path filePath) throws IOException {
        String filename = filePath.getFileName().toString();
        String contentType = Files.probeContentType(filePath); // par exemple "image/jpeg"
        byte[] content = Files.readAllBytes(filePath);

        return new MockMultipartFile(filename, filename, contentType, content);
    }

    @GetMapping("/finaliser-vente")
    String endVente(
            @RequestParam("id") long idArticle,
            @ModelAttribute("utilisateurConnecte") Utilisateur utilisateurConnecte,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        System.out.println("FINALISER-VENTE");

        // Mise à jour de l'état de l'article
        ArticleVendu articleVendu = articleVenduService.consulterArticleVenduParId(idArticle);
        articleVendu.setEtatVente(EtatVente.ENDED.getLibelle());
        articleVenduService.updateEtatVente(articleVendu);

        // Récupère la dernière enchère
        Enchere derniereEnchere = enchereService.getHighestPriceByNoArticle(idArticle);

        // Liste des enchérisseurs
        List<EncherisseurDTO> encherisseurDTOList = enchereService.consulterTousEncherisseursParIdArticle(idArticle);

        float minValue;

        // S'il y a eu une enchère
        if (derniereEnchere != null) {

            // Recupère le vendeur
            Utilisateur vendeur = utilisateurService.getUserById(articleVendu.getUtilisateur().getNoUtilisateur());

            // Update de son crédit
            float nouveauCredit = vendeur.getCredit() + derniereEnchere.getMontantEnchere();
            utilisateurService.updateUserCredit(vendeur, nouveauCredit);

            minValue = derniereEnchere.getMontantEnchere();
        } else {
            minValue = articleVendu.getMiseAPrix();
        }

        addAttributesToModelForDetailsVente(model, encherisseurDTOList, utilisateurConnecte, minValue, articleVendu, derniereEnchere);

        redirectAttributes.addFlashAttribute("messageModal", "eni-encheres.modal.vente-finalisee");
        redirectAttributes.addFlashAttribute("success", true);
        return "redirect:/details-vente?id=" + idArticle;
    }

    private void addAttributesToModelForDetailsVente(Model model, List<EncherisseurDTO> encherisseurDTOList, Utilisateur utilisateurConnecte, float minValue, ArticleVendu articleVendu, Enchere derniereEnchere) {
        model.addAttribute("encherisseurs", encherisseurDTOList);
        model.addAttribute("minValue", minValue);
        model.addAttribute("articleVendu", articleVendu);
        model.addAttribute("derniereEnchere", derniereEnchere);
        model.addAttribute("utilisateur", utilisateurConnecte);
        model.addAttribute("dateDuJour", LocalDate.now());
        model.addAttribute("enchere", new Enchere());
        model.addAttribute("errorMessage", "");
        model.addAttribute("uploadPath", "ImageUpload/");
    }
}
