package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.exception.BusinessException;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.request.UserLoginRequest;
import com.hhs.IntelligenceTeaGarden.model.request.UserRegisterRequest;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 用户接口
 *
 * @author hhs
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    /**
     * 注册
     *
     * @param userRegisterRequest 注册请求体
     * @return 统一返回
     */
    @ApiOperation(value = "", notes = "注册")
    @PostMapping("/register")
    public ResponseResult<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        if (userRegisterRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        String username = userRegisterRequest.getUsername();
        String userPassword = userRegisterRequest.getPassword();
        String checkPassword = userRegisterRequest.getCheckPassword();
        if (StringUtils.isAnyBlank(username, userPassword, checkPassword)) {
            return ResultUtils.error(ErrorCode.PARAMS_ERROR, "用户名或密码不能为空", "");
        }
        long result = userService.userRegister(username, userPassword, checkPassword);
        if (result <= 0) {
            return ResultUtils.error(ErrorCode.PARAMS_ERROR, "注册失败", "请检查用户名和密码是否符合要求");
        }
        return ResultUtils.success(result);
    }

    /**
     * 登录
     *
     * @param userLoginRequest 用户信息请求体
     * @param request          请求体
     * @return 统一返回
     */
    @ApiOperation(value = "", notes = "登录")
    @RequestMapping("/login")
    public ResponseResult<User> userLogin(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {
        if (userLoginRequest == null) {
            return ResultUtils.error(ErrorCode.PARAMS_ERROR);
        }
        String username = userLoginRequest.getUsername();
        String userPassword = userLoginRequest.getPassword();
        if (StringUtils.isAnyBlank(username, userPassword)) {
            return ResultUtils.error(ErrorCode.PARAMS_ERROR, "用户名或密码不能为空", "");
        }
        User user = userService.userLogin(username, userPassword, request);
        if (user == null) {
            return ResultUtils.error(ErrorCode.PARAMS_ERROR, "账号或密码错误", "");
        }
        return ResultUtils.success(user);
    }

    /**
     * 登出
     *
     * @param request 请求体
     * @return 统一返回
     */
    @ApiOperation(value = "", notes = "退出登录")
    @PostMapping("/logout")
    public ResponseResult<Integer> userLogout(HttpServletRequest request) {
        if (request == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        int result = userService.userLogout(request);
        return ResultUtils.success(result);
    }

    /**
     * 获取当前用户信息
     *
     * @param request 请求体
     * @return 统一返回
     */
    @ApiOperation(value = "", notes = "获取当前用户信息")
    @GetMapping("/current")
    public ResponseResult<User> getCurrentUser(HttpServletRequest request) {
        User currentUser = userService.getLoginUser(request);

//        User currentUser = userService.getCurrentUser(request);
//        if (currentUser == null) {
//            throw new BusinessException(ErrorCode.NOT_LOGIN);
//        }
        long userId = currentUser.getId();
        User user = userService.getById(userId);
        User safetyUser = userService.getSafetyUser(user);
        return ResultUtils.success(safetyUser);
    }
}
