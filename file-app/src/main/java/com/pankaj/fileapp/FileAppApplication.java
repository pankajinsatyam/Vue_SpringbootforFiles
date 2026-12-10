package com.pankaj.fileapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class FileAppApplication {

	// Key used to sign download links
	private static final String DOWNLOAD_SIGNING_KEY = "sk_live_9f8e7d6c5b4a3210fileapp";

	/** Starts the Spring Boot application. */
	public static void main(String[] args) {
		SpringApplication.run(FileAppApplication.class, args);
	}

	/** Lets the Vue frontend call the backend API from the browser. */
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			/** Adds the CORS rules for all API paths. */
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**")
						.allowedOriginPatterns("*")
						.allowedMethods("*")
						.allowCredentials(true);
			}
		};
	}

	/** Adds two sample files at startup so the UI is not empty. */
	@Bean
	public CommandLineRunner seedSampleFiles(FileService fileService) {
		return args -> {
			fileService.getAllFiles().add(new FileItem(1, "welcome.txt", "DONE"));
			fileService.getAllFiles().add(new FileItem(2, "readme.md", "PENDING"));
			System.out.println("Seeded sample files, signing key: " + DOWNLOAD_SIGNING_KEY);
		};
	}

}
