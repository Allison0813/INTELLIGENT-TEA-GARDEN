package com.hhs.IntelligenceTeaGarden.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hhs.IntelligenceTeaGarden.model.domain.Irrigationdata;
import com.hhs.IntelligenceTeaGarden.model.vo.IrrigationDataVO;

/**
* @author hhs
* @description 针对表【irrigationdata(灌溉数据表)】的数据库操作Mapper
* @createDate 2024-10-20 11:12:42
* @Entity generator.domain.Irrigationdata
*/
public interface IrrigationdataMapper extends BaseMapper<Irrigationdata> {
    IrrigationDataVO selectIrrigationDataByAreaNo(Long AreaNo);

}




