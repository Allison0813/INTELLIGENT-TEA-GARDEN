package com.hhs.IntelligenceTeaGarden.service;

import com.hhs.IntelligenceTeaGarden.model.domain.Insect;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.model.vo.InsectDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.InsectVO;
import com.hhs.IntelligenceTeaGarden.model.vo.OutputDataVO;

import java.util.List;

/**
* @author hhs
* @description 针对表【insect(害虫表)】的数据库操作Service
* @createDate 2024-10-19 14:59:11
*/
public interface InsectService extends IService<Insect> {

    Long countAllinsect();

   List<InsectDataVO> getInsectData();
    InsectVO searchInsectInfoById(Long InsectNo);
}
