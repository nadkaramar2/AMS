package ams.cms.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;

import ams.cms.jwt.JwtAuthenticationFilter;
import ams.cms.security.CustomUserDetailsService;
import ams.cms.security.EntryPointUnauthorizedHandler;



@SuppressWarnings("deprecation")
@Configuration
@EnableWebSecurity

public class MySecurityConfig extends WebSecurityConfigurerAdapter
{
	@Autowired
	private EntryPointUnauthorizedHandler unauthorizedHandler;
	
	@Autowired
	JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService; 
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Override
	protected void configure(HttpSecurity http) throws Exception
	{
		try
		{
			http.csrf().disable()
			.cors().and()
			.exceptionHandling().authenticationEntryPoint(this.unauthorizedHandler).and()
			.authorizeRequests()
			.antMatchers(HttpMethod.OPTIONS, "/**").permitAll() //Handling CORS Error
			.antMatchers("/LogIn/**").permitAll()	
			.antMatchers("/signnOut").permitAll()
			.antMatchers("/LogoutController/signOut").permitAll()
			.antMatchers("/test/ping").permitAll()
			.antMatchers("/participant_master/getAllParticipantList").permitAll()
			.antMatchers("/encrypt/getEncryptedString").permitAll()
			.antMatchers("/decrypt/getDecryptedString").permitAll()
//			.antMatchers("/token/refresh/**").permitAll()
//			.antMatchers("/v3/api-docs/**","/swagger-ui.html","/swagger-ui/**","/swagger-resources/**","/webjars/**").permitAll() 
			.anyRequest().authenticated()
			.and()
			.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
			
			http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception 
	{
		auth.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder);
	}
	
	
	@Bean
	public AuthenticationManager authenticationManager() throws Exception {
		return super.authenticationManager();
	}
	
}
