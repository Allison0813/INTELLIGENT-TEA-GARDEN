package com.hhs.IntelligenceTeaGarden.aop;

import com.hhs.IntelligenceTeaGarden.annotation.AuthorizationCheck;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

//@Aspect
//@Component
//public class AuthInterceptor {
//
//    @Resource
//    private UserService userService;
//
//    /**
//     * 执行拦截
//     * @param joinPoint
//     * @param authorizationCheck
//     * @return
//     */
//    public Object doInterceptor(ProceedingJoinPoint joinPoint, AuthorizationCheck authorizationCheck) {
//
//    }
//
//}
