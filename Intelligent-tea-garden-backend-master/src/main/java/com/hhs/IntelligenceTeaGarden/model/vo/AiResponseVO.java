package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户查询视图类
 *
 * @author hhs
 * @date 2024/10/20 15:16
 */
@Data
public class AiResponseVO  implements Serializable {

    private static final long serialVersionUID = -3930208187610812L;

    private String AnswerResult;

}
