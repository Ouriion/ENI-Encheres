package eni.encheres.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfiguration {

    @Bean
    void filterChain(HttpSecurity security) throws Exception {
        security.httpBasic().disable();
    }

//    @Bean
//    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.authorizeHttpRequests(auth -> {
//            auth
//                    .requestMatchers("").permitAll()
//                    .requestMatchers( "/css/*").permitAll()
//                    .requestMatchers( "/images/*").permitAll();
//            auth.anyRequest().authenticated();
//        });
//
//        http.formLogin(form -> {
//            form.loginPage("/login").permitAll();
//            form.defaultSuccessUrl("/loginSuccess");
//        });
//
//        http.logout(logout -> {
//            logout
//                    .invalidateHttpSession(true)
//                    .deleteCookies("JSESSIONID")
//                    .clearAuthentication(true)
//                    .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
//                    .logoutSuccessUrl("/filmotheque")
//                    .permitAll();
//        });
//
//        return http.build();
//    }
}
