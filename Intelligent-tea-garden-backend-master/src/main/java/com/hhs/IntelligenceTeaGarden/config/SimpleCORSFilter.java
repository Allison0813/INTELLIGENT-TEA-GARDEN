//package com.hhs.IntelligenceTeaGarden.config;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Component;
//
//import javax.servlet.*;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
///**
// * 线上跨域配置
// */
//@Component
//@Slf4j
//public class SimpleCORSFilter implements Filter {
//
//    @Override
//    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
//          HttpServletResponse response = (HttpServletResponse) res;
//          response.setHeader("Access-Control-Allow-Origin", "http://localhost:3000");
//          response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE, HEAD,PUT");
//          response.setHeader("Access-Control-Max-Age", "3600");
//          response.setHeader("Access-Control-Allow-Headers", "access-control- allow-origin, authority, content-type, version-info,X-Requested-With");
//          response.setHeader("Access-Control-Allow-Credentials", "true");
//          HttpServletRequest request = (HttpServletRequest) req;
//        if ("OPTIONS".equals(request.getMethod())) {
//         response.setStatus(HttpServletResponse.SC_OK);
//         return;}
//         chain.doFilter(req, res);
//   }
//   @Override
//   public void init(FilterConfig filterConfig){}
//   @Override
//   public void destroy(){}
//}