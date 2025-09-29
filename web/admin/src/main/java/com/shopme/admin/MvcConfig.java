package com.shopme.admin;

import com.shopme.admin.paging.PagingAndSortingArgumentResolver;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

   /* @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String directory = "user-photos";
        Path userPhotosDirectory = Paths.get(directory);
        String userPhotosPath = userPhotosDirectory.toFile().getAbsolutePath();
        registry.addResourceHandler("/" + directory + "/**")
                .addResourceLocations("file:/" + userPhotosPath + "/");

        WebMvcConfigurer.super.addResourceHandlers(registry);
    }*/

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/resources/**")
                .addResourceLocations("classpath:/static/");

        exposeDirectory("user-photos", registry);
        exposeDirectory("category-images", registry);
        //exposeDirectory("../brand-logos", registry);
        exposeDirectory("brand-logos", registry);
        exposeDirectory("product-images", registry);
        exposeDirectory("site-logo", registry);
    }

    private void exposeDirectory(String pathPattern, ResourceHandlerRegistry registry) {
        Path path = Paths.get(pathPattern);
        String absolutePath = path.toFile().getAbsolutePath();

        String logicalPath = pathPattern.replace("../", "") + "/**";

        registry.addResourceHandler(logicalPath)
                .addResourceLocations("file:/" + absolutePath + "/");
    }

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(new PagingAndSortingArgumentResolver());
    }

}
