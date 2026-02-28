package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.defaulttenant.soundbridges.domain.structure.ReportResultsMainListStructure; 
import com.defaulttenant.soundbridges.repository.GetReportResultsMainCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetReportResultsMainCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetReportResultsMainCustomizeServiceMapper getReportResultsMainCustomizeServiceMapper;

    public ReportResultsMainListStructure getReportResultsMain(Long readingMaterialCategoryId) {
        List<ReportResultsMainEntity> ReportResultsMainList = new ArrayList<>();
        ReportResultsMainListStructure result = new ReportResultsMainListStructure();
        ReportResultsMainList = Buildins.function().listTransform(getReportResultsMainCustomizeServiceMapper.getAnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1(readingMaterialCategoryId, GlobalContext.getSessionVariable().currentUser), (item) -> item.reportResultsMain); 
        if (Buildins.function().hasValue(ReportResultsMainList)) {
        } else {
            result.code = "-1"; 
            result.msg = "查无报告信息！"; 

            return result;
        } 

        result.code = "-1"; 
        result.msg = "查无报告信息！"; 
        result.reportResultsMainList = ReportResultsMainList; 

        return result;
    } 

}
