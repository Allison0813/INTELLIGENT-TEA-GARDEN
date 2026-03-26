package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.exception.BusinessException;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.vo.IrrigationDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.PlantAreaVO;
import com.hhs.IntelligenceTeaGarden.service.IrrigationdataService;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 灌溉数据接口
 *
 * @author hhs
 */
@RestController
@RequestMapping("/irrigation")
public class IrrigationdataController {

    @Resource
    private IrrigationdataService irrigationdataService;

    @Resource
    private UserService userService;

    /**
     * 根据种植区编号查询灌溉数据
     *
     * @param AreaNo  种植区编号
     * @param request 请求体
     * @return 当前灌溉状态,当前灌溉面积,当前流量,当前管道压力,灌溉时长
     */
    @ApiOperation(value = "", notes = "根据种植区编号查询灌溉数据")
    @GetMapping("/data")
    public ResponseResult<IrrigationDataVO> irrigationdata(@RequestParam long AreaNo) {
        if (AreaNo <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        IrrigationDataVO irrigationDataVO = irrigationdataService.getIrrigationDataByAreaNo(AreaNo);
        if (irrigationDataVO==null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "种植区不存在");
        }
        return ResultUtils.success(irrigationDataVO);
    }
}
