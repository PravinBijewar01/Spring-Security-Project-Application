package com.bijewar.uk.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.bijewar.uk.service.customUserDetailService;

@Configuration
//@EnableWebSecurity
public class SecurityConfig {

  
    

  /*  private final AuthenticationProvider authenticationProvider;

    SecurityConfig(AuthenticationProvider authenticationProvider) {
        this.authenticationProvider = authenticationProvider;
    }*/

	@SuppressWarnings("removal")
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{
		
		http
			.csrf(csrf -> csrf.disable()) //Disable CSRF For Development
			.authorizeRequests(auth -> auth
					.requestMatchers("/","/register","/css/**","/js/**").permitAll()
					.requestMatchers("/login","/403").permitAll()
					
					.requestMatchers("/user/**").hasAuthority("ROLE_USER")
					.requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN")
					.anyRequest().authenticated()
					)
			
			.formLogin(form ->form
					.loginPage("/login")
					.successHandler((request,response,authentication) ->{
					String role=authentication.getAuthorities().iterator().next().getAuthority();
						
							if(role.equals("ROLE_ADMIN")) {
								response.sendRedirect("/admin/index");
							}else {
								response.sendRedirect("/user/index");
							}
					})
					
					.permitAll()
					)
			.logout(logout -> logout
					.logoutUrl("/logout")
					.logoutSuccessUrl("/login?logout")
					.permitAll()
					)
			
			.exceptionHandling(ex->ex
					.accessDeniedHandler((request,response,accessDeniedException)->{
						response.sendRedirect("/403");
					})
			      .authenticationEntryPoint((request,response,quthException)->{
				        response.sendRedirect("/login?unauthorized");
			})
					);
			
			
			
		
					
					
			return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
		
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
		
	}
	
	@Bean
	public UserDetailsService userDetailsService() {
		return new customUserDetailService();
		
	}
	
	@Bean
	public AuthenticationProvider authenticationProvider() {
		
		DaoAuthenticationProvider authProvider=new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDetailsService());
		authProvider.setPasswordEncoder(passwordEncoder());
		
		return authProvider;
		
	}
	
	
	
	
	
	
	
	
	
	/*  For Frshersh
	 * http
			.csrf(csrf -> csrf.disable()) //Disable CSRF For Development
			.authorizeRequests(auth -> auth
					.requestMatchers("/","/register","/css/**","/js/**").permitAll()
					.requestMatchers("/user/**").hasAuthority("ROLE_USER")
					.anyRequest().authenticated()
					)
			
			.formLogin(form ->form
					.loginPage("/login")
					.defaultSuccessUrl("/home",true)
					.permitAll()
					)
			.logout(logout -> logout
					.logoutUrl("/logout")
					.logoutSuccessUrl("/login?logout")
					.permitAll()
					);
					
					
			return http.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
		
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
		
	}
	
	@Bean
	public UserDetailsService userDetailsService() {
		return new customUserDetailService();
		
	}
	
	@Bean
	public AuthenticationProvider authenticationProvider() {
		
		DaoAuthenticationProvider authProvider=new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDetailsService());
		authProvider.setPasswordEncoder(passwordEncoder());
		
		return authProvider;
		
	}
	 * 
	 * **/
}
