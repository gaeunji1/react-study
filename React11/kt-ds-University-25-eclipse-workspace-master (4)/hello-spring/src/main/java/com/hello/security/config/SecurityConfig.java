package com.hello.security.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import com.hello.member.dao.MemberDao;
import com.hello.security.SecurityAuthenticationProvider;
import com.hello.security.SecuritySHA;
import com.hello.security.SecurityUserDetailsService;
import com.hello.security.handler.LoginFailureHandler;
import com.hello.security.handler.LoginSuccessHandler;
import com.hello.security.jwt.JsonWebTokenProvider;

@Configuration
@EnableWebSecurity
// 권한 제어를 Annotation으로 처리할 수 있게 설정. (Service + Controller Method에 적용)
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

	@Autowired
	private MemberDao memberDao;
	
	@Value("${app.jwt.issuer}")
	private String jwtIssuer;
	
	@Value("${app.jwt.secret-key}")
	private String jwtSecretKey;
	
	@Bean
	JsonWebTokenProvider jwtProvider() {
		return new JsonWebTokenProvider(this.jwtIssuer, this.jwtSecretKey);
	}
	
	@Bean
	UserDetailsService userDetailsService() {
		SecurityUserDetailsService userDetailsService = new SecurityUserDetailsService();
		userDetailsService.setMemberDao(memberDao);
		
		return userDetailsService;
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new SecuritySHA();
	}
	
	@Bean
	AuthenticationProvider authenticationProvider() {
		return new SecurityAuthenticationProvider( this.userDetailsService(), this.passwordEncoder() );
	}
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		// Spring Security Form Login 정책 설정하기.
		http.formLogin( (formLogin) -> 
				formLogin//.defaultSuccessUrl("/board/list") // 인증에 성공할 때 이동할 페이지의 주소 작성. 
						 .failureHandler( new LoginFailureHandler(this.memberDao) ) // 로그인 실패 후처리.
						 .successHandler( new LoginSuccessHandler(this.memberDao) ) // 로그인 성공 후처리.
				         .loginPage("/member/login") // 로그인을 요청할 수 있는 페이지의 주소 작성.
				         							 // 인증이 필요할 경우 Spring Security에 의해서 /member/login 페이지로 자동으로 이동 시킨다.
				         .loginProcessingUrl("/member/do-login") // 인증을 수행시킬 URL
				         							 // Spring Security를 커스텀한 코드 중 AuthenticationProvider를 구현한 클래스를 실행시킬 URL
				         .usernameParameter("email")
				         .passwordParameter("password")
				);
		
		// CSRF 공격 방어 비활성화.
		http.csrf(csrf -> csrf.disable());
		
		// CORS 설정
		// 도메인(호스트)가 다른 서버 혹은 URL에서 오는 요청을 제한시킨다.
		http.cors(cors -> {
			CorsConfigurationSource source = exchage -> {
				CorsConfiguration config = new CorsConfiguration();
				// 1. 외부에서 요청가능한 URL 선별. 아래에 작성된 URL에서만 본 서버에 접근 가능.
				config.setAllowedOrigins(List.of("*")); // React 서버.
				// 2. 외부에서 요청가능한 METHOD 선별. 아래에 작성된 METHOD만 본 서버에 접근 가능.
				// OPTIONS?
				//  - CORS 정책에 위배되지 않는지 확인하기 위해서 실제 요청 전에 보내는 테스트 요청.
				//  - OPTIONS메소드의 응답이 정상이라면 CORS 정책에 위배되지 않는다. 판단.
				config.setAllowedMethods(List.of("*"));
				// 3. 외부에서 요청가능한 HEADER 선별. 아래에 작성된 HEADER만 본 서버에 접근 가능.
				//  - REQUEST HEADER - HTTP Request Header (Referer, Cookie, Content-Type, ...)
				config.setAllowedHeaders(List.of("*"));
				return config;
			};
			
			cors.configurationSource(source);
		});
		
		return http.build();
	}
}









