package com.hhs.IntelligenceTeaGarden.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hhs.IntelligenceTeaGarden.mapper.IrrigationHistoryMapper;
import com.hhs.IntelligenceTeaGarden.mapper.SoilHistoryMapper;
import com.hhs.IntelligenceTeaGarden.mapper.YieldHistoryMapper;
import com.hhs.IntelligenceTeaGarden.model.domain.IrrigationHistory;
import com.hhs.IntelligenceTeaGarden.model.domain.SoilHistory;
import com.hhs.IntelligenceTeaGarden.model.domain.YieldHistory;
import com.hhs.IntelligenceTeaGarden.model.vo.AnalysisStatsVO;
import com.hhs.IntelligenceTeaGarden.model.vo.DetailItemVO;
import com.hhs.IntelligenceTeaGarden.model.vo.TrendVO;
import com.hhs.IntelligenceTeaGarden.service.AnalysisService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalysisServiceImpl implements AnalysisService {

    @Resource
    private SoilHistoryMapper soilHistoryMapper;
    @Resource
    private IrrigationHistoryMapper irrigationHistoryMapper;
    @Resource
    private YieldHistoryMapper yieldHistoryMapper;

    private static final SimpleDateFormat DATE_FMT = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat LABEL_FMT = new SimpleDateFormat("M/d");

    /** 根据 timeMode 计算起止日期 */
    private Date[] resolveDateRange(String timeMode, String startDate, String endDate) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        Date end = cal.getTime();
        if ("custom".equals(timeMode)) {
            try {
                return new Date[]{DATE_FMT.parse(startDate), DATE_FMT.parse(endDate)};
            } catch (Exception e) {
                throw new RuntimeException("日期格式错误");
            }
        }
        int days = "month".equals(timeMode) ? 29 : 6;
        cal.add(Calendar.DAY_OF_YEAR, -days);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        return new Date[]{cal.getTime(), end};
    }

    /** 统一查询，返回 [date, value, isAbnormal] 列表 */
    private List<double[]> queryData(String garden, String metric, Date start, Date end) {
        switch (metric) {
            case "soil": {
                List<SoilHistory> list = soilHistoryMapper.selectList(
                        new LambdaQueryWrapper<SoilHistory>()
                                .eq(SoilHistory::getGardenId, garden)
                                .between(SoilHistory::getRecordedAt, start, end)
                                .orderByAsc(SoilHistory::getRecordedAt));
                return list.stream().map(r -> new double[]{
                        r.getRecordedAt().getTime(),
                        r.getMoisture() != null ? r.getMoisture().doubleValue() : 0,
                        r.getIsAbnormal() != null ? r.getIsAbnormal() : 0
                }).collect(Collectors.toList());
            }
            case "irrigation": {
                List<IrrigationHistory> list = irrigationHistoryMapper.selectList(
                        new LambdaQueryWrapper<IrrigationHistory>()
                                .eq(IrrigationHistory::getGardenId, garden)
                                .between(IrrigationHistory::getRecordedAt, start, end)
                                .orderByAsc(IrrigationHistory::getRecordedAt));
                return list.stream().map(r -> new double[]{
                        r.getRecordedAt().getTime(),
                        r.getFlowRate() != null ? r.getFlowRate().doubleValue() : 0,
                        r.getIsAbnormal() != null ? r.getIsAbnormal() : 0
                }).collect(Collectors.toList());
            }
            case "yield": {
                List<YieldHistory> list = yieldHistoryMapper.selectList(
                        new LambdaQueryWrapper<YieldHistory>()
                                .eq(YieldHistory::getGardenId, garden)
                                .between(YieldHistory::getRecordedAt, start, end)
                                .orderByAsc(YieldHistory::getRecordedAt));
                return list.stream().map(r -> new double[]{
                        r.getRecordedAt().getTime(),
                        r.getOutput() != null ? r.getOutput().doubleValue() : 0,
                        r.getIsAbnormal() != null ? r.getIsAbnormal() : 0
                }).collect(Collectors.toList());
            }
            default:
                return Collections.emptyList();
        }
    }

    @Override
    public AnalysisStatsVO getStats(String garden, String timeMode, String metric, String startDate, String endDate) {
        Date[] range = resolveDateRange(timeMode, startDate, endDate);
        List<double[]> data = queryData(garden, metric, range[0], range[1]);
        AnalysisStatsVO vo = new AnalysisStatsVO();
        if (data.isEmpty()) {
            vo.setAvg("0.0"); vo.setMax(0.0); vo.setMin(0.0); vo.setAbnormal(0);
            return vo;
        }
        double sum = 0, max = Double.MIN_VALUE, min = Double.MAX_VALUE;
        long abnormal = 0;
        for (double[] row : data) {
            sum += row[1];
            if (row[1] > max) max = row[1];
            if (row[1] < min) min = row[1];
            if (row[2] == 1) abnormal++;
        }
        vo.setAvg(BigDecimal.valueOf(sum / data.size()).setScale(1, RoundingMode.HALF_UP).toPlainString());
        vo.setMax(BigDecimal.valueOf(max).setScale(1, RoundingMode.HALF_UP).doubleValue());
        vo.setMin(BigDecimal.valueOf(min).setScale(1, RoundingMode.HALF_UP).doubleValue());
        vo.setAbnormal(abnormal);
        return vo;
    }

    @Override
    public TrendVO getTrend(String garden, String timeMode, String metric, String startDate, String endDate) {
        Date[] range = resolveDateRange(timeMode, startDate, endDate);
        List<double[]> data = queryData(garden, metric, range[0], range[1]);
        TrendVO vo = new TrendVO();
        vo.setXData(data.stream().map(r -> LABEL_FMT.format(new Date((long) r[0]))).collect(Collectors.toList()));
        vo.setYData(data.stream().map(r -> BigDecimal.valueOf(r[1]).setScale(1, RoundingMode.HALF_UP).doubleValue()).collect(Collectors.toList()));
        return vo;
    }

    @Override
    public List<DetailItemVO> getDetail(String garden, String timeMode, String metric, String startDate, String endDate) {
        Date[] range = resolveDateRange(timeMode, startDate, endDate);
        List<double[]> data = queryData(garden, metric, range[0], range[1]);
        List<DetailItemVO> result = data.stream().map(r -> {
            DetailItemVO item = new DetailItemVO();
            item.setDate(DATE_FMT.format(new Date((long) r[0])));
            item.setValue(BigDecimal.valueOf(r[1]).setScale(1, RoundingMode.HALF_UP).doubleValue());
            item.setStatus(r[2] == 1 ? "abnormal" : "normal");
            return item;
        }).collect(Collectors.toList());
        result.sort(Comparator.comparing(DetailItemVO::getDate).reversed());
        return result;
    }

    @Override
    public void exportCsv(String garden, String timeMode, String metric, String startDate, String endDate, HttpServletResponse response) {
        List<DetailItemVO> detail = getDetail(garden, timeMode, metric, startDate, endDate);
        response.setContentType("text/csv;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=analysis.csv");
        try (PrintWriter writer = response.getWriter()) {
            writer.write('\uFEFF');
            writer.println("日期,指标值,状态");
            for (DetailItemVO item : detail) {
                writer.printf("%s,%s,%s%n", item.getDate(), item.getValue(), item.getStatus());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
