package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhs.IntelligenceTeaGarden.model.domain.Soilcondition;
import com.hhs.IntelligenceTeaGarden.model.vo.CurrentTeaGardenVO;
import com.hhs.IntelligenceTeaGarden.model.vo.SoilVO;
import com.hhs.IntelligenceTeaGarden.service.SoilconditionService;
import com.hhs.IntelligenceTeaGarden.mapper.SoilconditionMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* @author hhs
* @description 针对表【soilcondition(土壤情况表)】的数据库操作Service实现
* @createDate 2024-10-19 14:59:11
*/
@Service
public class SoilconditionServiceImpl extends ServiceImpl<SoilconditionMapper, Soilcondition>
    implements SoilconditionService{

    @Resource
    private SoilconditionMapper soilconditionMapper;

    public SoilVO getSoilConditionByTno(Long Tno) {
        return soilconditionMapper.selectSoilConditionByTno(Tno);
    }
}




