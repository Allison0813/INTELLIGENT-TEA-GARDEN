package com.hhs.IntelligenceTeaGarden.service;

import com.hhs.IntelligenceTeaGarden.model.domain.Teagardenincome;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.model.vo.ProfitVO;

import java.util.List;

/**
* @author hhs
* @description 针对表【teagardenincome(茶园收益表)】的数据库操作Service
* @createDate 2024-10-19 14:59:11
*/
public interface TeagardenincomeService extends IService<Teagardenincome> {

    List<ProfitVO> getIncomeByTno(Long tno);
}
