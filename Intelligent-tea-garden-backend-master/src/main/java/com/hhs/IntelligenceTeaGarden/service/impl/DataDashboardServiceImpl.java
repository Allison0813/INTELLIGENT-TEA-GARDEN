package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hhs.IntelligenceTeaGarden.mapper.IrrigationHistoryMapper;
import com.hhs.IntelligenceTeaGarden.mapper.SoilHistoryMapper;
import com.hhs.IntelligenceTeaGarden.mapper.YieldHistoryMapper;
import com.hhs.IntelligenceTeaGarden.model.domain.IrrigationHistory;
import com.hhs.IntelligenceTeaGarden.model.domain.Irrigationdata;
import com.hhs.IntelligenceTeaGarden.model.domain.SoilHistory;
import com.hhs.IntelligenceTeaGarden.model.domain.Teagarden;
import com.hhs.IntelligenceTeaGarden.model.vo.CurrentTeaGardenVO;
import com.hhs.IntelligenceTeaGarden.model.vo.DataDashboardVO;
import com.hhs.IntelligenceTeaGarden.model.vo.InsectDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.IrrigationDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.OutputDataVO;
import com.hhs.IntelligenceTeaGarden.model.vo.PlantAreaVO;
import com.hhs.IntelligenceTeaGarden.model.vo.ProfitVO;
import com.hhs.IntelligenceTeaGarden.model.vo.SoilVO;
import com.hhs.IntelligenceTeaGarden.service.DataDashboardService;
import com.hhs.IntelligenceTeaGarden.service.InsectService;
import com.hhs.IntelligenceTeaGarden.service.IrrigationdataService;
import com.hhs.IntelligenceTeaGarden.service.PlantingareaService;
import com.hhs.IntelligenceTeaGarden.service.SoilconditionService;
import com.hhs.IntelligenceTeaGarden.service.TeagardenService;
import com.hhs.IntelligenceTeaGarden.service.TeagardenincomeService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DataDashboardServiceImpl implements DataDashboardService {

    private static final SimpleDateFormat TREND_LABEL_FMT = new SimpleDateFormat("yyyy-MM-dd");

    @Resource
    private TeagardenService teagardenService;
    @Resource
    private SoilconditionService soilconditionService;
    @Resource
    private TeagardenincomeService teagardenincomeService;
    @Resource
    private InsectService insectService;
    @Resource
    private IrrigationdataService irrigationdataService;
    @Resource
    private PlantingareaService plantingareaService;
    @Resource
    private SoilHistoryMapper soilHistoryMapper;
    @Resource
    private IrrigationHistoryMapper irrigationHistoryMapper;
    @Resource
    private YieldHistoryMapper yieldHistoryMapper;

    @Override
    public DataDashboardVO getDashboard(Long teagardenNo, Long areaNo) {
        DataDashboardVO vo = new DataDashboardVO();

        SoilVO soil = soilconditionService.getSoilConditionByTno(teagardenNo);
        List<ProfitVO> incomeList = teagardenincomeService.getIncomeByTno(teagardenNo);
        List<InsectDataVO> insectList = insectService.getInsectData();
        IrrigationDataVO irrigation = irrigationdataService.getIrrigationDataByAreaNo(areaNo);
        Irrigationdata irrigationEntity = irrigationdataService.getById(areaNo);
        PlantAreaVO plantArea = plantingareaService.getPlantArea(areaNo);
        List<OutputDataVO> outputList = teagardenService.getOutputData();
        CurrentTeaGardenVO currentTeaGarden = teagardenService.currentTeaGardenInfo(teagardenNo);
        Integer waterLevel = teagardenService.searchWaterLevel(teagardenNo);
        Long teagardenCount = teagardenService.countAll();
        Long insectTotal = insectService.countAllinsect();
        Teagarden teagarden = teagardenService.getById(teagardenNo);

        vo.setTeagardenNo(teagardenNo);
        vo.setTeagardenName(teagarden != null ? teagarden.getTname() : String.valueOf(teagardenNo));
        vo.setTeagardenCount(teagardenCount);
        vo.setDeviceCount(currentTeaGarden != null ? currentTeaGarden.getDevicecount() : 0L);
        vo.setWaterLevel(waterLevel);
        vo.setSoil(soil);
        vo.setIncomeList(incomeList);
        vo.setInsectList(insectList);
        vo.setInsectTotal(insectTotal);
        vo.setIrrigation(irrigation);
        vo.setPlantArea(plantArea);
        vo.setTeagardenOutput(outputList);

        SoilHistory latestSoil = soilHistoryMapper.selectOne(
                new LambdaQueryWrapper<SoilHistory>()
                        .eq(SoilHistory::getGardenId, mapGardenId(teagardenNo))
                        .orderByDesc(SoilHistory::getRecordedAt)
                        .last("limit 1"));
        vo.setSoilMoisture(latestSoil != null ? latestSoil.getMoisture() : null);
        vo.setSoilTemperature(latestSoil != null ? latestSoil.getTemperature() : null);

        vo.setTeaVariety(teagarden != null ? teagarden.getTname() : "未知品种");
        vo.setIrrigationDurationText(formatDuration(irrigationEntity != null ? irrigationEntity.getIrrigationDuration() : null));
        fillTrendData(vo, teagardenNo);
        fillRadarData(vo, teagardenNo);
        return vo;
    }

    private void fillTrendData(DataDashboardVO vo, Long teagardenNo) {
        String gardenId = mapGardenId(teagardenNo);
        List<IrrigationHistory> history = irrigationHistoryMapper.selectList(
                new LambdaQueryWrapper<IrrigationHistory>()
                        .eq(IrrigationHistory::getGardenId, gardenId)
                        .orderByAsc(IrrigationHistory::getRecordedAt)
                        .last("limit 7"));
        List<String> labels = new ArrayList<>();
        List<Number> bar = new ArrayList<>();
        List<Number> line = new ArrayList<>();
        for (IrrigationHistory item : history) {
            labels.add(TREND_LABEL_FMT.format(item.getRecordedAt()));
            bar.add(item.getFlowRate());
            line.add(item.getPipePressure());
        }
        vo.setTrendLabels(labels);
        vo.setTrendBarData(bar);
        vo.setTrendLineData(line);
    }

    private void fillRadarData(DataDashboardVO vo, Long teagardenNo) {
        String gardenId = mapGardenId(teagardenNo);
        SoilHistory latestSoil = soilHistoryMapper.selectOne(
                new LambdaQueryWrapper<SoilHistory>()
                        .eq(SoilHistory::getGardenId, gardenId)
                        .orderByDesc(SoilHistory::getRecordedAt)
                        .last("limit 1"));
        BigDecimal latestYield = yieldHistoryMapper.selectList(
                new LambdaQueryWrapper<com.hhs.IntelligenceTeaGarden.model.domain.YieldHistory>()
                        .eq(com.hhs.IntelligenceTeaGarden.model.domain.YieldHistory::getGardenId, gardenId)
                        .orderByDesc(com.hhs.IntelligenceTeaGarden.model.domain.YieldHistory::getRecordedAt)
                        .last("limit 1"))
                .stream()
                .findFirst()
                .map(com.hhs.IntelligenceTeaGarden.model.domain.YieldHistory::getOutput)
                .orElse(BigDecimal.ZERO);

        List<DataDashboardVO.RadarItem> radar = Arrays.asList(
                radarItem("存活率", normalize(latestYield.doubleValue(), 2000)),
                radarItem("土壤", latestSoil != null ? normalize(latestSoil.getTemperature().doubleValue(), 40) : 0),
                radarItem("生产率", normalize(latestYield.doubleValue(), 2000)),
                radarItem("养分", latestSoil != null ? normalize(latestSoil.getNutrient().doubleValue(), 100) : 0),
                radarItem("水分", latestSoil != null ? normalize(latestSoil.getMoisture().doubleValue(), 100) : 0)
        );
        vo.setRadar(radar);
    }

    private DataDashboardVO.RadarItem radarItem(String name, Number value) {
        DataDashboardVO.RadarItem item = new DataDashboardVO.RadarItem();
        item.setName(name);
        item.setValue(value);
        return item;
    }

    private int normalize(double value, double max) {
        if (max <= 0) {
            return 0;
        }
        return (int) Math.max(0, Math.min(100, Math.round(value / max * 100)));
    }

    private String mapGardenId(Long teagardenNo) {
        if (teagardenNo == null) {
            return null;
        }
        return String.valueOf(teagardenNo);
    }

    private String formatDuration(Integer minutes) {
        if (minutes == null || minutes <= 0) {
            return "暂无数据";
        }
        int hours = minutes / 60;
        int remainMinutes = minutes % 60;
        if (hours <= 0) {
            return remainMinutes + "分钟";
        }
        if (remainMinutes == 0) {
            return hours + "小时";
        }
        return hours + "小时" + remainMinutes + "分钟";
    }
}
