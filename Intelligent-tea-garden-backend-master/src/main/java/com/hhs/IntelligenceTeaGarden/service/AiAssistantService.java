package com.hhs.IntelligenceTeaGarden.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.model.domain.AiAssistant;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
* @author hhs
* @description 针对表【ai_assistant(AI 问答助手信息表)】的数据库操作Service
* @createDate 2024-10-20 17:41:53
*/
public interface AiAssistantService extends IService<AiAssistant> {


}
