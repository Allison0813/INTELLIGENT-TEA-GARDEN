package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhs.IntelligenceTeaGarden.model.domain.Insect;
import com.hhs.IntelligenceTeaGarden.model.domain.Teagarden;
import com.hhs.IntelligenceTeaGarden.model.vo.InsectDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.InsectVO;
import com.hhs.IntelligenceTeaGarden.model.vo.OutputDataVO;
import com.hhs.IntelligenceTeaGarden.service.InsectService;
import com.hhs.IntelligenceTeaGarden.mapper.InsectMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author hhs
* @description 针对表【insect(害虫表)】的数据库操作Service实现
* @createDate 2024-10-19 14:59:11
*/
@Service
public class InsectServiceImpl extends ServiceImpl<InsectMapper, Insect>
    implements InsectService{

    @Resource
    private InsectMapper insectMapper;

    @Override
    public Long countAllinsect() {
        QueryWrapper<Insect> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("SUM(Quantity) as sumQuantity");
        return (long) getBaseMapper().selectObjs(queryWrapper).stream()
                .mapToInt(obj -> ((Number) obj).intValue()) // 将结果转换为整数
                .findFirst() // 获取第一个结果，因为只有一个值
                .orElse(0); // 如果没有结果，则返回0
    }

    @Override
    public List<InsectDataVO> getInsectData() {
        LambdaQueryWrapper<Insect> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(Insect::getInsectName,Insect::getQuantity);
        return insectMapper.selectList(queryWrapper).stream()
                .map(insect -> {
                    InsectDataVO insectDataVO=new InsectDataVO();
                    insectDataVO.setInsectName(insect.getInsectName());
                    insectDataVO.setQuantity(insect.getQuantity());
                    return insectDataVO;
                })
                .collect(Collectors.toList());
    }
    @Override
    public InsectVO searchInsectInfoById(Long InsectNo) {
        Insect insect=this.getById(InsectNo);
        if(insect==null){
            return null;
        }
        InsectVO insectVO=new InsectVO();
        insectVO.setInsectName(insect.getInsectName());
        insectVO.setQuantity(insect.getQuantity());
        return insectVO;
    }
}




