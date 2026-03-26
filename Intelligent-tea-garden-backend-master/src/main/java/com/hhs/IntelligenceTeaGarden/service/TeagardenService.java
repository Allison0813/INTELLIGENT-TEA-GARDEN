package com.hhs.IntelligenceTeaGarden.service;

import com.hhs.IntelligenceTeaGarden.model.domain.Teagarden;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.model.vo.CurrentTeaGardenVO;
import com.hhs.IntelligenceTeaGarden.model.vo.OutputDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.TeaGardenVO;

import java.util.List;

/**
* @author hhs
* @description 针对表【teagarden(茶园表)】的数据库操作Service
* @createDate 2024-10-19 14:59:11
*/
public interface TeagardenService extends IService<Teagarden> {

    Long countAll();

    TeaGardenVO searchTeaGardenInfoById(long Tno);

    List<OutputDataVO> getOutputData();

    CurrentTeaGardenVO currentTeaGardenInfo(long Tno);

    Integer searchWaterLevel(long Tno);
}
