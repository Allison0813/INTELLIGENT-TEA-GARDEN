package com.hhs.IntelligenceTeaGarden.mapper;

import com.hhs.IntelligenceTeaGarden.model.domain.Soilcondition;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hhs.IntelligenceTeaGarden.model.vo.SoilVO;

import java.util.List;

/**
* @author hhs
* @description 针对表【soilcondition(土壤情况表)】的数据库操作Mapper
* @createDate 2024-10-19 14:59:11
* @Entity generator.domain.Soilcondition
*/
public interface SoilconditionMapper extends BaseMapper<Soilcondition> {

    SoilVO selectSoilConditionByTno(Long Tno);

}




