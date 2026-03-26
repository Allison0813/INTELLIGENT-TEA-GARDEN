package com.hhs.IntelligenceTeaGarden.model.request;

import lombok.Data;

import java.io.Serializable;

/**
 * Ai问答请求
 *
 * @author hhs
 */
@Data
public class ChatToAiRequest implements Serializable {

    /**
     * 问题名称
     */
    private String question;

    private static final long serialVersionUID = 1L;
}