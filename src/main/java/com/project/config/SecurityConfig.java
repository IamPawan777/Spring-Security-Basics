package com.project.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.project.controller.UserController;

@Configuration
@EnableWebSecurity							// enable security
//@EnableMethodSecurity
public class SecurityConfig {

	@Autowired
	DataSource dataSource;
	
	
////     all are protected.......(HTTP Header)....	
// 	  @Bean
//    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//		http.httpBasic(Customizer.withDefaults());				// Basic authentication
//		return http.build();	
//	}
	
	
	
	
////   permit all api (everything is public)..........(login form)....
//	@Bean
//	SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
//		http
//			 .authorizeHttpRequests((request) -> request
//				.requestMatchers("/**").permitAll()
//				.anyRequest().authenticated())
//			.formLogin(Customizer.withDefaults());						// Form based authentication
//		
//		return http.build();
//	}
    
	
	
	
	
//	// 2...default security....all are protected.....(..H2 database..)
//    @Bean
//    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
//		http
//			.authorizeHttpRequests((request) -> request
//					.requestMatchers("/h2-console/**").permitAll()			// 1. for h2 DB...
//					.anyRequest().authenticated()				//  all are protected...
//					)			
//			.sessionManagement((session) -> session				//  By default, S.S. uses sessions to remember who is logged in (State-Full). No session is created → authentication is required on every request
//					.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//					)		
////		    .formLogin(Customizer.withDefaults())				
//			.httpBasic(Customizer.withDefaults())			 
//			.headers(headers -> headers.frameOptions(frameOptions -> frameOptions.sameOrigin()))				// 2. h2
//			.csrf(csrf -> csrf.disable());					// 3. h2  (only disbale for production)
//			
//		return http.build();	
//	}
    
	
	
	
	

	
	
	// 3....same are protected and same are public....//.ROLE and url based restriction/authentication
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
			.authorizeHttpRequests((request) -> request
					.requestMatchers("/api/**").authenticated()					// all are protected start with "api"
					.requestMatchers("/user/admin/**").hasRole("ADMIN")			// only for admin
					.requestMatchers("/public/**").permitAll()					// no security
					.anyRequest().authenticated()								// other all protected apart form above
			)
			.httpBasic(Customizer.withDefaults());
		
		return http.build();	
	}



    
    
    
    
    
    // Different user.... In-Memory Authentication -> Databases JDBC-Authentication
    @Bean
    UserDetailsService userService() {
		UserDetails user1 = User
				.withUsername("bisht")
				.password(passwordEncoder().encode("bisht123"))			// in memory simple password not store, 'noop' means  no encoding
				.roles("USER")
				.build();
		
		UserDetails user2 = User
				.withUsername("Harry")
				.password(passwordEncoder().encode("pass"))
				.roles("ADMIN")
				.build();
		
		JdbcUserDetailsManager manager = new JdbcUserDetailsManager(dataSource);			// now data store in db
		manager.createUser(user1);
		manager.createUser(user2);
		return manager;
		
//		return new InMemoryUserDetailsManager(user1, user2);
	}

    
    
    
    @Bean
    PasswordEncoder passwordEncoder() {				// Securely store password
    	return new BCryptPasswordEncoder();
    }
	
    
    

	
	
}
