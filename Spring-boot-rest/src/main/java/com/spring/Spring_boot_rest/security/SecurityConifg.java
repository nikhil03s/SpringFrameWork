package com.spring.Spring_boot_rest.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//For securtiy configration first need to add dependenic of spring security


@Configuration
@EnableWebSecurity
public class SecurityConifg {
	
	@Autowired
	private UserDetailsService service;
	
	@Autowired
	private JWTFilter jwtfilter;
 	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder(12);
	}
	
	
	@Bean
	public AuthenticationProvider provider()
	{
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider(service);
		provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
		return provider;
	}
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity security)
	{
		security.csrf(customizer->customizer.disable())
		.authorizeHttpRequests(request->request.requestMatchers("/register","/login").permitAll().anyRequest().authenticated())
		.httpBasic(Customizer.withDefaults())
		.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(jwtfilter,UsernamePasswordAuthenticationFilter.class);
		return security.build();
	}
	
	@Bean
	public AuthenticationManager manager(AuthenticationConfiguration configuration)
	{
		return configuration.getAuthenticationManager();
	}
	
}
