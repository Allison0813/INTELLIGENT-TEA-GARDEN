package com.hhs.IntelligenceTeaGarden.controller;

import com.hhs.IntelligenceTeaGarden.AI.AiManager;
import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.common.ResponseResult;
import com.hhs.IntelligenceTeaGarden.common.ResultUtils;
import com.hhs.IntelligenceTeaGarden.exception.BusinessException;
import com.hhs.IntelligenceTeaGarden.model.domain.AiAssistant;
import com.hhs.IntelligenceTeaGarden.model.domain.User;
import com.hhs.IntelligenceTeaGarden.model.request.ChatToAiRequest;
import com.hhs.IntelligenceTeaGarden.model.vo.AiResponseVO;
import com.hhs.IntelligenceTeaGarden.service.AiAssistantService;
import com.hhs.IntelligenceTeaGarden.service.UserService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/aiAssistant")
@Slf4j
public class AiController {

    @Resource
    private AiManager aiManager;

    @Resource
    private AiAssistantService aiAssistantService;

    @Resource
    private UserService userService;

    /**
     * 根据用户传入的问题进行Ai回答
     * @param chatToAiRequest 传入用户的问题
     * @param request 请求体
     * @return 回答结果
     */
    @ApiOperation(value = "", notes = "根据用户传入的问题进行Ai回答(回答结果全部生成完再返回)")
    @PostMapping("/aichat")
    public ResponseResult<AiResponseVO> chat(@RequestBody ChatToAiRequest chatToAiRequest, HttpServletRequest request) {
         User loginUser = userService.getLoginUser(request);

//        User loginUser = userService.getCurrentUser(request);
//        if (loginUser == null) {
//            throw new BusinessException(ErrorCode.NOT_LOGIN);
//        }

        String question = chatToAiRequest.getQuestion();

        if (StringUtils.isBlank(question)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "问题名称为空");
        }
        String result=aiManager.ChatToAi(question);

        AiAssistant aiAssistant = new AiAssistant();
        aiAssistant.setQuestionName(question);
        aiAssistant.setUserId(loginUser.getId());
        aiAssistant.setQuestionResult(result);
        aiAssistant.setExecMessage("succeed");
        boolean saveResult = aiAssistantService.save(aiAssistant);
        if (!saveResult){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "回答结果保存失败");
        }
        AiResponseVO aiResponseVO=new AiResponseVO();
        aiResponseVO.setAnswerResult(result);
        return ResultUtils.success(aiResponseVO);
    }
}
