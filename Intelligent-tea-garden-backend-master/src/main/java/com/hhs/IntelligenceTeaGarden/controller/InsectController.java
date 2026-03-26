package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.exception.BusinessException;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.vo.InsectDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.InsectVO;
import com.hhs.IntelligenceTeaGarden.model.vo.OutputDataVO;
import com.hhs.IntelligenceTeaGarden.service.InsectService;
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
 * 害虫接口
 *
 * @author hhs
 */
@RestController
@RequestMapping("/insect")
public class InsectController {

    @Resource
    private InsectService insectService;

    @Resource
    private UserService userService;

    /**
     * 查询害虫总数
     *
     * @param request 请求体
     * @return 害虫总数
     */
    @ApiOperation(value = "", notes = "查询害虫总数")
    @GetMapping("/sum")
    public ResponseResult<Long> sumInsect() {
        return ResultUtils.success(insectService.countAllinsect());
    }

    /**
     * 查询所有害虫的名称和对应数量
     *
     * @param request 请求体
     * @return 害虫名称和对应数量
     */
    @ApiOperation(value = "", notes = "查询所有害虫的名称和对应数量")
    @GetMapping("/information")
    public ResponseResult<List<InsectDataVO>> getInsectInfo() {
        List<InsectDataVO> insectDataVO=insectService.getInsectData();
        return ResultUtils.success(insectDataVO);
    }


//    /**
//     * 根据害虫编号查询害害虫名称和对应数量
//     *
//     * @param InsectNo 害虫编号
//     * @param request 请求体
//     * @return 害虫名称和对应数量
//     */
//    @ApiOperation(value = "", notes = "根据害虫编号查询害害虫名称和对应数量")
//    @GetMapping("/information")
//    public ResponseResult<InsectVO> getInsectInfo(@RequestParam long InsectNo, HttpServletRequest request) {
//        User loginUser = userService.getCurrentUser(request);
//        if (loginUser == null) {
//            throw new BusinessException(ErrorCode.NOT_LOGIN);
//        }
//        if (InsectNo <= 0) {
//            throw new BusinessException(ErrorCode.PARAMS_ERROR);
//        }
//        InsectVO InsectInformation=insectService.searchInsectInfoById(InsectNo);
//        if (InsectInformation==null) {
//            throw new BusinessException(ErrorCode.PARAMS_ERROR, "害虫不存在");
//        }
//        return ResultUtils.success(InsectInformation);
//    }
}
