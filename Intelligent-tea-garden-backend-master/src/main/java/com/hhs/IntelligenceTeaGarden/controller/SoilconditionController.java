package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.exception.BusinessException;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.vo.SoilVO;
import com.hhs.IntelligenceTeaGarden.service.SoilconditionService;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 土壤状况接口
 *
 * @author hhs
 */
@RestController
@RequestMapping("/soil")
public class SoilconditionController {

    @Resource
    private SoilconditionService soilconditionService;

    @Resource
    private UserService userService;

    /**
     * 根据茶园编号查询水分和养分
     *
     * @param Tno 茶园编号
     * @param request 请求体
     * @return 水分和养分
     */
    @ApiOperation(value = "", notes = "根据茶园编号查询水分和养分")
    @GetMapping("/information")
    public ResponseResult<SoilVO> soilInfo(@RequestParam long Tno) {
        if (Tno <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        SoilVO soilInfo= soilconditionService.getSoilConditionByTno(Tno);
        if (soilInfo==null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "茶园不存在");
        }
        return ResultUtils.success(soilInfo);
    }
}
