package com.hhs.IntelligenceTeaGarden.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.mapper.IrrigationdataMapper;
import com.hhs.IntelligenceTeaGarden.model.domain.Irrigationdata;
import com.hhs.IntelligenceTeaGarden.model.vo.IrrigationDataVO;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.Resource;

/**
* @author hhs
* @description 针对表【irrigationdata(灌溉数据表)】的数据库操作Service
* @createDate 2024-10-20 11:12:42
*/
public interface IrrigationdataService extends IService<Irrigationdata> {

    IrrigationDataVO getIrrigationDataByAreaNo(Long AreaNo);
}
