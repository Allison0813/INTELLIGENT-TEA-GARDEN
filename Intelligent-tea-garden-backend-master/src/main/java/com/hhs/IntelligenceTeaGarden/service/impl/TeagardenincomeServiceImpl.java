package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhs.IntelligenceTeaGarden.model.domain.Teagardenincome;
import com.hhs.IntelligenceTeaGarden.model.vo.ProfitVO;
import com.hhs.IntelligenceTeaGarden.service.TeagardenincomeService;
import com.hhs.IntelligenceTeaGarden.mapper.TeagardenincomeMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author hhs
* @description 针对表【teagardenincome(茶园收益表)】的数据库操作Service实现
* @createDate 2024-10-19 14:59:11
*/
@Service
public class TeagardenincomeServiceImpl extends ServiceImpl<TeagardenincomeMapper, Teagardenincome>
    implements TeagardenincomeService{

    @Resource
    TeagardenincomeMapper teagardenincomeMapper;

    @Override
    public List<ProfitVO> getIncomeByTno(Long Tno) {
        return teagardenincomeMapper.selectIncomeByTno(Tno);
    }
}




