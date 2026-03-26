package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 预警接口，这里只是直接返回数值，没走数据库
 *
 * @author hhs
 */
@RestController
@RequestMapping("/warningStatus")
public class WarningstatusController {

    @Resource
    private UserService userService;

    //返回0表示不需要预警
    @ApiOperation(value = "", notes = "调用就会返回数字0")
    @GetMapping("/no")
    public ResponseResult<Long> warningStatusZero() {
        return ResultUtils.success(0L);
    }

    //返回1表示需要预警
    @ApiOperation(value = "", notes = "调用就会返回数字1")
    @GetMapping("/need")
    public ResponseResult<Long> warningStatusOne() {
        return ResultUtils.success(1L);
    }
}
