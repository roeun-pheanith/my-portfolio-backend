package com.nith.flex.portfolio.config;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@EnableWebMvc
@Configuration
public class WebConfig {
	
	@Value("${file.upload-dir}")
	private String uploadDir;
	@Bean
	public WebMvcConfigurer webMvcConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("api/**").allowedOrigins("http://localhost:4200") // http://localhost:4200
						.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS").allowedHeaders("*")
						.allowCredentials(true);
			}
			
			@Override
			public void addResourceHandlers(ResourceHandlerRegistry registry) {
				Path uploadPath = Paths.get(uploadDir).toAbsolutePath();
				String resourcePath = uploadPath.toUri().toString();
				registry.addResourceHandler("/uploads/**")
						.addResourceLocations(resourcePath);
			}
		};
	}
}
