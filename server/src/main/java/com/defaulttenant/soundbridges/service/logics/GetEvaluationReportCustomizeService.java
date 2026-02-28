package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity; 
import com.defaulttenant.soundbridges.domain.structure.ReportResultsMainObjStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5C2769E57B56CD97D18193E2F437588D; 
import com.defaulttenant.soundbridges.repository.GetEvaluationReportCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetEvaluationReportCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetEvaluationReportCustomizeServiceMapper getEvaluationReportCustomizeServiceMapper;

    public ReportResultsMainObjStructure getEvaluationReport(Long readingMaterialCategoryId) {
        ReportResultsMainEntity ReportResultsMain = new ReportResultsMainEntity();
        List<ReportResultsMainWorstCasesEntity> ReportResultsMainWorstCases = new ArrayList<>();
        List<ReportResultsMainDimensionsEntity> ReportResultsMainDimensionsList = new ArrayList<>();
        List<AnonymousStructure_5C2769E57B56CD97D18193E2F437588D> queryData = new ArrayList<>();
        AnonymousStructure_5C2769E57B56CD97D18193E2F437588D data = new AnonymousStructure_5C2769E57B56CD97D18193E2F437588D();
        ReportResultsMainObjStructure result = new ReportResultsMainObjStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getEvaluationReport--userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",ReadingMaterialCategoryId:")).append(Buildins.function().toString(readingMaterialCategoryId)).toString()));
        if (Buildins.function().hasValue(readingMaterialCategoryId)) {
            queryData = getEvaluationReportCustomizeServiceMapper.getAnonymousStructure_5C2769E57B56CD97D18193E2F437588D(readingMaterialCategoryId, GlobalContext.getSessionVariable().currentUser); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getEvaluationReport--userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",queryData:")).append(Buildins.function().toString(queryData)).toString()));
            if (Buildins.function().hasValue(queryData)) {
                data = Buildins.function().get(queryData, 0L); 
                ReportResultsMain.id = data.reportResultsMain.id; 
                ReportResultsMain.createdTime = data.reportResultsMain.createdTime; 
                ReportResultsMain.status = data.reportResultsMain.status; 
                ReportResultsMain.total_chars = data.reportResultsMain.total_chars; 
                ReportResultsMain.type = data.reportResultsMain.type; 
                ReportResultsMain.readingMaterialCategoryId = data.reportResultsMain.readingMaterialCategoryId; 
                ReportResultsMain.name = data.reportResultsMain.name; 
                ReportResultsMain.reportScore = data.reportResultsMain.reportScore; 

                ReportResultsMainDimensionsList = Buildins.function().listTransform(getEvaluationReportCustomizeServiceMapper.getAnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E(ReportResultsMain), (item) -> item.reportResultsMainDimensions); 
                ReportResultsMainWorstCases = Buildins.function().listTransform(getEvaluationReportCustomizeServiceMapper.getAnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5(ReportResultsMain), (item) -> item.reportResultsMainWorstCases); 
                result.reportResultsMain = ReportResultsMain; 
                result.reportResultsMainDimensionsList = ReportResultsMainDimensionsList; 
                result.reportResultsMainWorstCasesList = ReportResultsMainWorstCases; 
                result.code = "1"; 
                result.msg = "成功"; 

            } else {
                result.code = "-2"; 
                result.msg = "查无报告记录！"; 

            } 

        } else {
            result.code = "-1"; 
            result.msg = "参数不能为空！"; 

            return result;
        } 

        return result;
    } 

}
