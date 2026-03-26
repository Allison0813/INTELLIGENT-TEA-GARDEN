package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhs.IntelligenceTeaGarden.common.ErrorCode;
import com.hhs.IntelligenceTeaGarden.mapper.AiAssistantMapper;
import com.hhs.IntelligenceTeaGarden.model.domain.AiAssistant;
import com.hhs.IntelligenceTeaGarden.service.AiAssistantService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
* @author hhs
* @description 针对表【ai_assistant(AI 问答助手信息表)】的数据库操作Service实现
* @createDate 2024-10-20 17:41:53
*/
@Service
public class AiAssistantServiceImpl extends ServiceImpl<AiAssistantMapper, AiAssistant>
    implements AiAssistantService {

}




