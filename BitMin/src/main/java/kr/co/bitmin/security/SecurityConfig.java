package kr.co.bitmin.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http, UserDetailsService userDetailsService) throws Exception{
		return http
				.authorizeHttpRequests(req -> req
						.requestMatchers("/", "/login", "/error", "/signup", "/css/**", "/js/**", "/images/**", "/resourcefile/**", "/upload/**", "/api/**", "/coins/**").permitAll()
						.anyRequest().authenticated())
				
				.formLogin(login -> login
						.loginPage("/login")
						.permitAll())
				.logout(logout -> logout
						.logoutSuccessUrl("/")
						.invalidateHttpSession(true))
				
				.userDetailsService(userDetailsService)
				.csrf(csrf-> csrf.disable())
				.build();
	}
	
}
