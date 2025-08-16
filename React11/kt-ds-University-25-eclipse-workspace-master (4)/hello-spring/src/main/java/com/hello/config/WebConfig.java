package com.hello.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

///@Configurable // --> Bean을 매번 생성하는 역할. (Prototype scope)
@Configuration // --> Bean을 한번만 생성하는 역할. (Singleton scope)
@EnableWebMvc // Spring Validator를 사용할 준비를 한다.
public class WebConfig implements WebMvcConfigurer {

	/**
	 * View Resolver 설정
	 */
	@Override
	public void configureViewResolvers(ViewResolverRegistry registry) {
		registry.jsp("/WEB-INF/views/", ".jsp");
	}
	
	/**
	 * Static Resource 설정.
	 */
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/js/**")
				.addResourceLocations("classpath:/static/");
		registry.addResourceHandler("/css/**")
				.addResourceLocations("classpath:/static/");
	}
	
	/**
	 * Interceptor들을 추가한다.
	 */
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		
	}
	
}











