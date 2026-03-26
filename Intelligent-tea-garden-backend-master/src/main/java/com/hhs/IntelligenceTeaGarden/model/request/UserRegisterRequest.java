package com.hhs.IntelligenceTeaGarden.model.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户注册请求体
 *
 * @author hhs
 */
@Data
public class UserRegisterRequest implements Serializable {

    private static final long serialVersionUID = 3191241716373120793L;

    private String username;

    private String password;
    //接收再次输入密码
    private String checkPassword;

}
