package com.hhs.IntelligenceTeaGarden.model.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@TableName("device")
@Data
public class Device implements Serializable {
    private String id;
    private String gardenId;
    private String name;
    private String icon;
    private String type;
    private String typeLabel;
    private String viewType;
    private Integer posX;
    private Integer posY;
    private String status;
    private String currentValue;
    private Date updateTime;
    private Date createdAt;
}
