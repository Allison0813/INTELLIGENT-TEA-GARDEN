package com.hhs.IntelligenceTeaGarden.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.hhs.IntelligenceTeaGarden.model.domain.Iotdata;
import org.springframework.transaction.annotation.Transactional;

/**
* @author 86139
* @description 针对表【iotdata(土壤温湿度表)】的数据库操作Service
* @createDate 2024-10-23 11:03:54
*/
public interface IotdataService extends IService<Iotdata> {

    @Transactional
    void saveOrUpdateIotData(Iotdata iotdata);
}
