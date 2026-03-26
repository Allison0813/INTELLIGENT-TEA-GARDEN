package com.hhs.IntelligenceTeaGarden.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hhs.IntelligenceTeaGarden.mapper.IotdataMapper;
import com.hhs.IntelligenceTeaGarden.model.domain.Iotdata;
import com.hhs.IntelligenceTeaGarden.service.IotdataService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
* @author 86139
* @description 针对表【iotdata(土壤温湿度表)】的数据库操作Service实现
* @createDate 2024-10-23 11:03:54
*/
@Service
public class IotdataServiceImpl extends ServiceImpl<IotdataMapper, Iotdata>
    implements IotdataService {
    @Resource
    private IotdataMapper iotdataMapper;

    @Transactional
    @Override
    public void saveOrUpdateIotData(Iotdata iotdata) {
        // 这里可以根据实际情况选择是保存还是更新
        // 例如，如果teaGardenNo是唯一的，可以检查是否存在，然后选择更新或插入

            iotdataMapper.insert(iotdata);
        }

}




