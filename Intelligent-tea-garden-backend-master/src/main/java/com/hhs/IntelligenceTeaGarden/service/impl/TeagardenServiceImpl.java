package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhs.IntelligenceTeaGarden.model.domain.Teagarden;
import com.hhs.IntelligenceTeaGarden.model.vo.CurrentTeaGardenVO;
import com.hhs.IntelligenceTeaGarden.model.vo.OutputDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.TeaGardenVO;
import com.hhs.IntelligenceTeaGarden.service.TeagardenService;
import com.hhs.IntelligenceTeaGarden.mapper.TeagardenMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author hhs
* @description 针对表【teagarden(茶园表)】的数据库操作Service实现
* @createDate 2024-10-19 14:59:11
*/
@Service
public class TeagardenServiceImpl extends ServiceImpl<TeagardenMapper, Teagarden>
    implements TeagardenService{

    @Resource
    private TeagardenMapper teagardenMapper;
    /**
     * 查询茶园的数量
     *
     * @param
     * @return
     */
    @Override
    public Long countAll() {
        QueryWrapper<Teagarden> queryWrapper = new QueryWrapper<>();
        return this.count(queryWrapper);
    }

    /**
     * 查询所有茶园的产量
     *
     * @return
     */
    public List<OutputDataVO> getOutputData() {
        LambdaQueryWrapper<Teagarden> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(Teagarden::getTname,Teagarden::getToutput); // 选择第7列
        return teagardenMapper.selectList(queryWrapper).stream()
                .map(teagarden -> {
                    OutputDataVO outputDataVO = new OutputDataVO();
                    outputDataVO.setTname(teagarden.getTname());
                    outputDataVO.setOutput(teagarden.getToutput());
                    return outputDataVO;
                })
                .collect(Collectors.toList()); // 转换为List<OutputDataVO>
    }

    /**
     * 查询具体某一个茶园的产量
     * @param Tno
     * @return
     */
    @Override
    public TeaGardenVO searchTeaGardenInfoById(long Tno) {
        Teagarden teagarden=this.getById(Tno);
        if(teagarden==null){
            return null;
        }
        TeaGardenVO teaGardenVO=new TeaGardenVO();
        teaGardenVO.setTname(teagarden.getTname());
        teaGardenVO.setToutput(teagarden.getToutput());
        return teaGardenVO;
    }

    @Override
    public CurrentTeaGardenVO currentTeaGardenInfo(long Tno) {
        Teagarden teagarden=this.getById(Tno);
        if(teagarden==null){
            return null;
        }
        CurrentTeaGardenVO currentTeaGardenVO=new CurrentTeaGardenVO();
        currentTeaGardenVO.setTno(teagarden.getTno());
        currentTeaGardenVO.setDevicecount(teagarden.getDevicecount());
        return currentTeaGardenVO;
    }

    @Override
    public Integer searchWaterLevel(long Tno) {
        Teagarden teagarden=this.getById(Tno);
        if(teagarden==null){
            return null;
        }
        return teagarden.getTwaterlevel();
    }

}




