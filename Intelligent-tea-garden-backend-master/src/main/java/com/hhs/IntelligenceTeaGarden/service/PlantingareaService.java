package com.hhs.IntelligenceTeaGarden.service;

import com.hhs.IntelligenceTeaGarden.model.domain.Plantingarea;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.model.vo.PlantAreaVO;

/**
* @author hhs
* @description 针对表【plantingarea(种植区信息表)】的数据库操作Service
* @createDate 2024-10-19 14:59:11
*/
public interface PlantingareaService extends IService<Plantingarea> {

    PlantAreaVO getPlantArea(Long AreaNo);

    java.util.List<PlantAreaVO> listAllPlantAreas();

}
