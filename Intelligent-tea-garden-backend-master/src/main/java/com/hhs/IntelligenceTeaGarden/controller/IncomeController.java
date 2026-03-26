package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.exception.BusinessException;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.vo.ProfitVO;
import com.hhs.IntelligenceTeaGarden.service.TeagardenincomeService;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 茶园收益接口
 *
 * @author hhs
 */
@RestController
@RequestMapping("/income")
public class IncomeController {

    @Resource
    private TeagardenincomeService teagardenincomeService;

    @Resource
    private UserService userService;

    /**
     * 根据茶园编号查询收益
     * @param Tno 茶园编号
     * @param request 请求体
     * @return 该茶园各部分的收益名称和对应利润数值
     */
    @ApiOperation(value = "", notes = "根据茶园编号查询其各部分的收益名称和对应利润数值")
    @GetMapping("/list")
    public ResponseResult<List<ProfitVO>> getIncomeByTno(@RequestParam Long Tno) {
        if (Tno <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        List<ProfitVO> IncomeInformation=teagardenincomeService.getIncomeByTno(Tno);
        if (IncomeInformation==null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "茶园不存在");
        }
        return ResultUtils.success(IncomeInformation);
    }
}
