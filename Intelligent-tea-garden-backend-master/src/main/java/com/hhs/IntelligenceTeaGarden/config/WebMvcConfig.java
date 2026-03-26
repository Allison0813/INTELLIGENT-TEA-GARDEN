package com.hhs.IntelligenceTeaGarden.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 本地跨域配置
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 支持 localhost、127.0.0.1 和局域网 IP 的前端开发访问
        registry.addMapping("/**")
                .allowCredentials(true)
                .allowedOriginPatterns(
                        "http://localhost:5173",
                        "http://127.0.0.1:5173",
                        "http://192.168.*:5173",
                        "http://10.*:5173",
                        "http://172.16.*:5173",
                        "http://172.17.*:5173",
                        "http://172.18.*:5173",
                        "http://172.19.*:5173",
                        "http://172.2*:5173",
                        "http://172.30.*:5173",
                        "http://172.31.*:5173"
                )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .exposedHeaders("*")
                .maxAge(3600);
    }
}
