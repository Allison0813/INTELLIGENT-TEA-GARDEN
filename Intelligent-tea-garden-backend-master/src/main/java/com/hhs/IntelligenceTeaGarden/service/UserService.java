package com.hhs.IntelligenceTeaGarden.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.model.domain.User;

import javax.servlet.http.HttpServletRequest;

/**
* @author hhs
* @description 针对表【user(用户表)】的数据库操作Service
* @createDate 2024-10-19 14:59:11
*/
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param username   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @return 新用户 id
     */
    long userRegister(String username, String userPassword, String checkPassword);

    /**
     * 用户登录
     *
     * @param username  用户账户
     * @param userPassword 用户密码
     * @param request
     * @return 脱敏后的用户信息
     */
    User userLogin(String username, String userPassword, HttpServletRequest request);

    /**
     * 用户脱敏
     *
     * @param originUser
     * @return
     */
    User getSafetyUser(User originUser);

    /**
     * 用户注销
     *
     * @param request
     * @return
     */
    int userLogout(HttpServletRequest request);

    /**
     * 获取当前用户信息
     *
     * @param request
     * @return
     */
    User getCurrentUser(HttpServletRequest request);

    /**
     * 是否是管理员
     *
     * @param user
     * @return
     */
    boolean isAdmin(User user);

    /**
     * 是否是管理员
     *
     * @param request
     * @return
     */
    boolean isAdmin(HttpServletRequest request);
    /**
     * 获取当前登录信息
     *
     * @param request
     * @return
     */
    User getLoginUser(HttpServletRequest request);
}
