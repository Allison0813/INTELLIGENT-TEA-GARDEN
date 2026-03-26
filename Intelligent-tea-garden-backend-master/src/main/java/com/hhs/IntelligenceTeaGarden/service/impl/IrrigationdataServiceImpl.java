package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhs.IntelligenceTeaGarden.mapper.IrrigationdataMapper;
import com.hhs.IntelligenceTeaGarden.model.domain.Irrigationdata;
import com.hhs.IntelligenceTeaGarden.model.vo.IrrigationDataVO;
import com.hhs.IntelligenceTeaGarden.service.IrrigationdataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author 86139
 * @description 针对表【irrigationdata(灌溉数据表)】的数据库操作Service实现
 * @createDate 2024-10-20 11:19:07
 */
@Service
public class IrrigationdataServiceImpl extends ServiceImpl<IrrigationdataMapper, Irrigationdata>
        implements IrrigationdataService {

    @Resource
    private IrrigationdataMapper irrigationdataMapper;

    public IrrigationDataVO getIrrigationDataByAreaNo(Long areaNo) {
        return irrigationdataMapper.selectIrrigationDataByAreaNo(areaNo);
    }

}




