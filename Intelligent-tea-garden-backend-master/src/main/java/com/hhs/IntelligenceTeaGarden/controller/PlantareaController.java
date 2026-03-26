package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.exception.BusinessException;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.vo.PlantAreaVO;
import com.hhs.IntelligenceTeaGarden.service.PlantingareaService;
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
 * 种植区接口
 *
 * @author hhs
 */
@RestController
@RequestMapping("/plantarea")
public class PlantareaController {

    @Resource
    private PlantingareaService plantingareaService;

    @Resource
    private UserService userService;

    /**
     * 根据种植区编号查询对应信息
     *
     * @param AreaNo 种植区编号
     * @param request 请求体
     * @return 编号,面积,状态,距离采摘天数
     */
    @ApiOperation(value = "", notes = "根据种植区编号查询编号,面积,状态和距离采摘天数")
    @GetMapping("/information")
    public ResponseResult<PlantAreaVO> plantareaInfo(@RequestParam long AreaNo) {
        if (AreaNo <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        PlantAreaVO plantAreaVO = plantingareaService.getPlantArea(AreaNo);
        if (plantAreaVO==null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "种植区不存在");
        }
        return ResultUtils.success(plantAreaVO);
    }

    /**
     * 查询所有种植区列表
     *
     * @return 种植区列表
     */
    @ApiOperation(value = "查询所有种植区", notes = "返回所有种植区的编号、面积、状态和距离采摘天数")
    @GetMapping("/list")
    public ResponseResult<List<PlantAreaVO>> listPlantareas() {
        List<PlantAreaVO> list = plantingareaService.listAllPlantAreas();
        return ResultUtils.success(list);
    }
}
