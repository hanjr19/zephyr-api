package kr.co.zephyr.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.co.zephyr.filter.JwtAuthenticationFilter;

@Configurable
@EnableWebSecurity
public class WebSecurityConfig {
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	
	public WebSecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
		this.jwtAuthenticationFilter= jwtAuthenticationFilter;
	}
	
	@Bean
	protected SecurityFilterChain configure(HttpSecurity httpSecurity) throws Exception{
		httpSecurity
			.cors().and()
			.csfr().disable()
			.httpBasic().disable()
			.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
			.authorizeRequests()
			.antMatchers("/","/api/vi/auth/**","/api/v1/search/**","/file/**").permitAll()
			.antMatchers(HttpMethod.GET,"/api/vi/board/**","/api/vi/user/*").permitAll()
			.anyRequest().authenticated().and()
			.exceptionHandling().authenticationEntryPoint(new FailedAuthenticationEntryPoint());
		
		httpSecurity.addFilterBefore(jwtAuthenticationFilter,UsernamePasswordAuthenticationFilter.class);
		
		return httpSecurity.build();
	}
}

class FailedAuthenticationEntryPoint implements AuthenticationEntryPoint{
	@Override
	public void commence(HttpServletRequest request,HttpServletResponse response, AuthenticationException authException) throws IOException,ServletException{
		
		response.setContentType("application/json");
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.getWriter().write("{ \"code\": \"AF\",\"message\":\"Authorization failed.\" }");
	}
}