package com.hhs.IntelligenceTeaGarden.model.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class InsectDataVO  implements Serializable {

    private static final long serialVersionUID = 936881929391379090L;

    private String InsectName;

    private Long Quantity;

}
