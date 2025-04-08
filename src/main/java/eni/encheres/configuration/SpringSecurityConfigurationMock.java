package eni.encheres.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Profile("mock")
public class SpringSecurityConfigurationMock {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> {
            auth
                    .anyRequest().permitAll();
        });

        http.formLogin(form -> form.disable());

        return http.build();
    }
}
