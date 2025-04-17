package eni.encheres.security;

import eni.encheres.bll.utilisateur.UtilisateurService;
import eni.encheres.bo.Utilisateur;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Classe qui gère la connexion de l'utilisateur + création d'un cookie qui stocke le username lorsqu'il coche "se souvenir de moi"
 */
@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final UtilisateurService utilisateurService;

    public CustomAuthenticationSuccessHandler(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        // Récupération du nom d'utilisateur
        String username = authentication.getName();

        // Appel le service pour créer l'utilisateur connecté à partir de la BDD
        Utilisateur utilisateur = utilisateurService.getUserByPseudo(username);

        // Stockage en session (nécessaire pour ModelAttribute @SessionAttributes)
        HttpSession session = request.getSession();
        session.setAttribute("utilisateurConnecte", utilisateur);
        session.setMaxInactiveInterval(300);

        // Gestion du remember-me
        String remember = request.getParameter("remember-me");
        Cookie cookie;
        if ("on".equals(remember)) {
            cookie = new Cookie("rememberedUsername", utilisateur.getPseudo());
            cookie.setMaxAge(7 * 24 * 60 * 60); // 7 jours
        } else {
            cookie = new Cookie("rememberedUsername", null);
            cookie.setMaxAge(0);
        }
        cookie.setPath("/");
        response.addCookie(cookie);
        // Redirection vers l'accueil (ou autre)
        response.sendRedirect("/");
    }
}
