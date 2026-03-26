package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhs.IntelligenceTeaGarden.model.domain.Insect;
import com.hhs.IntelligenceTeaGarden.model.domain.Plantingarea;
import com.hhs.IntelligenceTeaGarden.model.vo.InsectVO;
import com.hhs.IntelligenceTeaGarden.model.vo.PlantAreaVO;
import com.hhs.IntelligenceTeaGarden.service.PlantingareaService;
import com.hhs.IntelligenceTeaGarden.mapper.PlantingareaMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
* @author hhs
* @description 针对表【plantingarea(种植区信息表)】的数据库操作Service实现
* @createDate 2024-10-19 14:59:11
*/
@Service
public class PlantingareaServiceImpl extends ServiceImpl<PlantingareaMapper, Plantingarea>
    implements PlantingareaService{

    @Override
    public PlantAreaVO getPlantArea(Long AreaNo) {
        Plantingarea plantingarea=this.getById(AreaNo);
        if(plantingarea==null){
            return null;
        }
        PlantAreaVO plantAreaVO=new PlantAreaVO();
        plantAreaVO.setAreaNo(plantingarea.getAreaNo());
        plantAreaVO.setStatus(plantingarea.getStatus());
        plantAreaVO.setDaysToPick(plantingarea.getDaysToPick());
        plantAreaVO.setAreaSize(plantingarea.getAreaSize());
        return plantAreaVO;
    }

    @Override
    public List<PlantAreaVO> listAllPlantAreas() {
        List<Plantingarea> list = this.list();
        return list.stream().map(p -> {
            PlantAreaVO vo = new PlantAreaVO();
            vo.setAreaNo(p.getAreaNo());
            vo.setAreaSize(p.getAreaSize());
            vo.setStatus(p.getStatus());
            vo.setDaysToPick(p.getDaysToPick());
            return vo;
        }).collect(Collectors.toList());
    }
}




