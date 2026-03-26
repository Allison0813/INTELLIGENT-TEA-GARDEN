package com.hhs.IntelligenceTeaGarden.service;

import com.hhs.IntelligenceTeaGarden.model.domain.Soilcondition;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.model.vo.CurrentTeaGardenVO;
import com.hhs.IntelligenceTeaGarden.model.vo.SoilVO;

import java.util.List;

/**
* @author hhs
* @description 针对表【soilcondition(土壤情况表)】的数据库操作Service
* @createDate 2024-10-19 14:59:11
*/
public interface SoilconditionService extends IService<Soilcondition> {

    SoilVO getSoilConditionByTno(Long Tno);
}
