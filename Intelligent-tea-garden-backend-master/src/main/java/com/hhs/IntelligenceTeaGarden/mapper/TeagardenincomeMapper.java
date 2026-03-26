package com.hhs.IntelligenceTeaGarden.mapper;

import com.hhs.IntelligenceTeaGarden.model.domain.Teagardenincome;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hhs.IntelligenceTeaGarden.model.vo.ProfitVO;

import java.util.List;

/**
* @author hhs
* @description 针对表【teagardenincome(茶园收益表)】的数据库操作Mapper
* @createDate 2024-10-19 14:59:11
* @Entity generator.domain.Teagardenincome
*/
public interface TeagardenincomeMapper extends BaseMapper<Teagardenincome> {

    List<ProfitVO> selectIncomeByTno(Long Tno);

}




