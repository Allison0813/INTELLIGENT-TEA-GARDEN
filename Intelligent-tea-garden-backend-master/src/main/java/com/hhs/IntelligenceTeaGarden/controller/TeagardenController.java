package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.exception.BusinessException;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.domain.Teagarden;
import com.hhs.IntelligenceTeaGarden.model.vo.CurrentTeaGardenVO;
import com.hhs.IntelligenceTeaGarden.model.vo.OutputDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.TeaGardenVO;
import com.hhs.IntelligenceTeaGarden.service.TeagardenService;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 茶园接口
 *
 * @author hhs
 */
@RestController
@RequestMapping("/teagarden")
@Slf4j
public class TeagardenController {

    @Resource
    private TeagardenService teagardenService;

    @Resource
    private UserService userService;

    /**
     * 查询所有茶园列表（编号和名称）
     *
     * @return 茶园列表
     */
    @ApiOperation(value = "", notes = "查询所有茶园列表")
    @GetMapping("/list")
    public ResponseResult<List<Teagarden>> listTeagardens() {
        List<Teagarden> list = teagardenService.list();
        return ResultUtils.success(list);
    }

    /**
     * 查询茶园总数
     *
     * @param request 请求体
     * @return 茶园总数
     */
    @ApiOperation(value = "", notes = "查询茶园总数")
    @GetMapping("/sum")
    public ResponseResult<Long> sumTeagarden() {
        return ResultUtils.success(teagardenService.countAll());
    }
    /**
     * 查询所有茶园的产量
     *
     * @param request 请求体
     * @return 茶园编号和对应产量
     */
    @ApiOperation(value = "", notes = "查询所有茶园的产量")
    @GetMapping("/output")
    public ResponseResult<List<OutputDataVO>> getTeagardenOutput() {
        List<OutputDataVO> outputData = teagardenService.getOutputData();
        return ResultUtils.success(outputData);
    }
//    /**
//     * 根据茶园编号查询茶园对应产量
//     *
//     * @param Tno 茶园编号
//     * @param request 请求体
//     * @return 茶园编号和对应产量
//     */
//    @ApiOperation(value = "", notes = "根据茶园编号返回茶园编号和茶园对应产量")
//    @GetMapping("/output")
//    public ResponseResult<TeaGardenVO> getTeagardenOutput(@RequestParam long Tno, HttpServletRequest request) {
//        User loginUser = userService.getLoginUser(request);
//        if (Tno <= 0) {
//            throw new BusinessException(ErrorCode.PARAMS_ERROR);
//        }
//        TeaGardenVO teaGardenInformation= teagardenService.searchTeaGardenInfoById(Tno);
//        if (teaGardenInformation==null) {
//            throw new BusinessException(ErrorCode.PARAMS_ERROR, "茶园不存在");
//        }
//        return ResultUtils.success(teaGardenInformation);
//    }

    /**
     * 根据茶园编号查询茶园监测设备数量
     *
     * @param Tno 茶园编号
     * @param request 请求体
     * @return 当前茶园编号、茶园监测设备数量
     */
    @ApiOperation(value = "", notes = "根据茶园编号返回茶园编号和茶园监测设备数量")
    @GetMapping("/devicecount")
    public ResponseResult<CurrentTeaGardenVO> currentTeagardenDevice(@RequestParam long Tno) {
        if (Tno <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        CurrentTeaGardenVO teaGardenInformation= teagardenService.currentTeaGardenInfo(Tno);
        if (teaGardenInformation==null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "茶园不存在");
        }
        return ResultUtils.success(teaGardenInformation);
    }

    /**
     * 根据茶园编号查询茶园水位
     *
     * @param Tno 茶园编号
     * @param request 请求体
     * @return 茶园水位
     */
    @ApiOperation(value = "", notes = "根据茶园编号查询茶园水位")
    @GetMapping("/waterlevel")
    public ResponseResult<Integer> getWaterLevel(@RequestParam long Tno) {
        return ResultUtils.success(teagardenService.searchWaterLevel(Tno));
    }
}
