package eni.encheres.configuration;

import eni.encheres.security.CustomAuthenticationSuccessHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
@Profile("dev")
public class SpringSecurityConfiguration {

    private final CustomAuthenticationSuccessHandler successHandler;

    public SpringSecurityConfiguration(CustomAuthenticationSuccessHandler successHandler) {
        this.successHandler = successHandler;
    }

    @Bean
    UserDetailsManager userDetailsManager(DataSource dataSource) {
        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        jdbcUserDetailsManager.setUsersByUsernameQuery("SELECT pseudo, mot_de_passe, 1 FROM UTILISATEURS WHERE pseudo = ?");
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("SELECT * FROM (SELECT pseudo, (CASE administrateur WHEN 1 THEN 'ROLE_ADMIN' ELSE 'ROLE_MEMBRE' END) as role FROM UTILISATEURS UNION SELECT pseudo, 'ROLE_MEMBRE' as role FROM UTILISATEURS WHERE administrateur = 1) as all_roles WHERE pseudo = ?");

        return jdbcUserDetailsManager;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/my-profile").authenticated()
                .requestMatchers("/messagerie", "/messagerie/*").authenticated()
                .requestMatchers("/administration", "/administration/*").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/details-vente").hasRole("MEMBRE")
                .anyRequest().permitAll()
        );

        http.formLogin(form -> form
                .loginPage("/login").permitAll()
                .successHandler(successHandler)
        );

        http.logout(logout -> logout
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .clearAuthentication(true)
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/")
                .permitAll()
        );

        return http.build();
    }
}
