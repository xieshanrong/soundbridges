package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity; 
import com.defaulttenant.soundbridges.domain.structure.ReportResultsMainObjStructure; 
import com.defaulttenant.soundbridges.repository.GetReportResultsMainDetailsCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ReportResultsMainEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetReportResultsMainDetailsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ReportResultsMainEntityService reportResultsMainEntityService;

    @Autowired
    private GetReportResultsMainDetailsCustomizeServiceMapper getReportResultsMainDetailsCustomizeServiceMapper;

    public ReportResultsMainObjStructure getReportResultsMainDetails(Long reportResultsMainId) {
        ReportResultsMainEntity ReportResultsMainList = new ReportResultsMainEntity();
        List<ReportResultsMainDimensionsEntity> ReportResultsMainDimensionsList = new ArrayList<>();
        List<ReportResultsMainWorstCasesEntity> ReportResultsMainWorstCasesList = new ArrayList<>();
        ReportResultsMainObjStructure result = new ReportResultsMainObjStructure();
        ReportResultsMainList = reportResultsMainEntityService.get(reportResultsMainId); 
        if (Buildins.function().hasValue(ReportResultsMainList)) {
        } else {
            result.code = "-2"; 
            result.msg = "查无报告信息！"; 

            return result;
        } 

        if ((Buildins.function().equals(ReportResultsMainList.user_id, GlobalContext.getSessionVariable().currentUser.userId))) {
            ReportResultsMainDimensionsList = Buildins.function().listTransform(getReportResultsMainDetailsCustomizeServiceMapper.getAnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E(reportResultsMainId), (item) -> item.reportResultsMainDimensions); 
            ReportResultsMainWorstCasesList = Buildins.function().listTransform(getReportResultsMainDetailsCustomizeServiceMapper.getAnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5(reportResultsMainId), (item) -> item.reportResultsMainWorstCases); 
            result.reportResultsMainDimensionsList = ReportResultsMainDimensionsList; 
            result.reportResultsMainWorstCasesList = ReportResultsMainWorstCasesList; 
            result.code = "1"; 
            result.msg = "success"; 
            result.reportResultsMain = ReportResultsMainList; 

        } else {
            result.code = "-1"; 
            result.msg = "非当前用户报告，无法查询！"; 

        } 

        return result;
    } 

}
