package com.hhs.IntelligenceTeaGarden.AI;


import baidumodel.constant.ChatRoleConstant;
import baidumodel.entity.chat.BaiduChatMessage;
import baidumodel.entity.chat.ErnieBotTurboParam;
import baidumodel.entity.chat.ErnieBotTurboResponse;
import baidumodel.service.BaiduService;
import baidumodel.util.TokenUtil;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collections;


@Service
@Slf4j
public class AiManager {

    @Value("${ai.wenxin.apiKey}")
    private String apiKey;

    @Value("${ai.wenxin.secretKey}")
    private String secretKey;

    public String ChatToAi(String Input) {
        BaiduService baiduService = new BaiduService(apiKey, secretKey);
        ErnieBotTurboParam param = ErnieBotTurboParam.builder()
                .messages(Collections.singletonList(BaiduChatMessage.builder()
                        .role(ChatRoleConstant.USER)
                        .content(Input)
                        .build()))
                .temperature(0.95F)
                .penalty_score(1.0F)
                .top_p(0.8F)
                .system("你是一个解答用户问题的小助手")
                .build();
        String token = TokenUtil.getToken(apiKey, secretKey);
        ErnieBotTurboResponse ernieBotTurboResponse = baiduService.ernieBotTurbo(param, token);
        log.info("AI 回答的结果 {}", ernieBotTurboResponse);
        return JSONUtil.toJsonStr(ernieBotTurboResponse.getResult());
    }
}
