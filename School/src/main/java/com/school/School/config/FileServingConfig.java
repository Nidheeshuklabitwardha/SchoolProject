package com.school.School.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class FileServingConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String folderPath = System.getProperty("user.dir") + "/schoolImages/";
        registry
            .addResourceHandler("/schoolImages/**") // ✅ Wildcard pattern added
            .addResourceLocations("file:" + folderPath);
    }
}
