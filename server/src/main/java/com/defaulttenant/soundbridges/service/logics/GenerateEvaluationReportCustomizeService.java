package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReadingMaterialCategoryEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0903F75181834EA738590D5E27725CA6; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioReport.AnalysisReportBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioReport.ApiReturnOfAnalysisReportStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioReport.Report_char_detailsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioReport.Report_dataStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioReport.Report_dimensionsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioReport.Report_resultsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioReport.Report_worst_casesStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.repository.GenerateEvaluationReportCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ReportResultsMainDimensionsEntityService; 
import com.defaulttenant.soundbridges.service.entities.ReportResultsMainEntityService; 
import com.defaulttenant.soundbridges.service.entities.ReportResultsMainWorstCasesEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.math.MathContext; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class GenerateEvaluationReportCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GenerateEvaluationReportCustomizeServiceMapper generateEvaluationReportCustomizeServiceMapper;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private ReportResultsMainEntityService reportResultsMainEntityService;

    @Autowired
    private ReportResultsMainDimensionsEntityService reportResultsMainDimensionsEntityService;

    @Autowired
    private ReportResultsMainWorstCasesEntityService reportResultsMainWorstCasesEntityService;

    public Map<String, String> generateEvaluationReport(Long readingMaterialCategoryId) {
        List<AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E> MaterialDetailList = new ArrayList<>();
        MaterialDetailEntity MaterialDetail = new MaterialDetailEntity();
        LambdaParamWrapper<AnalysisReportBodyStructure> AnalysisReportBody = new LambdaParamWrapper<>(new AnalysisReportBodyStructure());
        List<Long> queryPram = new ArrayList<>();
        List<AnonymousStructure_0903F75181834EA738590D5E27725CA6> viceEvaluationDetailedList = new ArrayList<>();
        LambdaParamWrapper<List<Report_resultsStructure>> reportResultsList = new LambdaParamWrapper<>(new ArrayList<>());
        Map<Long, Report_resultsStructure> reportResultsMap = new HashMap<>();
        Report_resultsStructure reportResults = new Report_resultsStructure();
        Map<Long, List<AnonymousStructure_0903F75181834EA738590D5E27725CA6>> MapListVioceEvaluationDetailed = new HashMap<>();
        List<Report_char_detailsStructure> reportCharDetailsList = new ArrayList<>();
        ApiReturnOfAnalysisReportStructure interfaceReturn = new ApiReturnOfAnalysisReportStructure();
        LambdaParamWrapper<ReportResultsMainEntity> ReportResultsMain = new LambdaParamWrapper<>(new ReportResultsMainEntity());
        List<ReportResultsMainDimensionsEntity> ReportResultsMainDimensionsList = new ArrayList<>();
        List<ReportResultsMainWorstCasesEntity> ReportResultsMainWorstCases = new ArrayList<>();
        LambdaParamWrapper<Report_dimensionsStructure> tempObj = new LambdaParamWrapper<>(new Report_dimensionsStructure());
        BigDecimal reportScore = BigDecimal.ZERO;
        String errorSign = "";
        List<MaterialRecordFrequencyEntity> batchUpdateList = new ArrayList<>();
        SoundUserSubtaskEntity soundUserSubtask = new SoundUserSubtaskEntity();
        ReadingMaterialCategoryEntity readingMaterialCategory = new ReadingMaterialCategoryEntity();
        Object abnormalResponse = new Object();
        ApiReturnOfAnalysisReportStructure interfaceReturnError = new ApiReturnOfAnalysisReportStructure();
        LambdaParamWrapper<Map<String, Long>> inedxList = new LambdaParamWrapper<>(new HashMap<>());
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("generateEvaluationReport---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",ReadingMaterialCategoryId:")).append(Buildins.function().toString(readingMaterialCategoryId)).toString()));
        if (Buildins.function().hasValue(readingMaterialCategoryId)) {
            MaterialDetailList = generateEvaluationReportCustomizeServiceMapper.getSql1(GlobalContext.getSessionVariable().currentUser, readingMaterialCategoryId); 
            if (((Buildins.function().notEquals(MaterialDetailList, null)) && (Buildins.function().length(MaterialDetailList).compareTo(0L) > 0))) {
                for (Long index = 0L; index < MaterialDetailList.size(); index++) {
                    LambdaParamWrapper<AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E> item = new LambdaParamWrapper<>(MaterialDetailList.get(index.intValue()));
                    if (Buildins.function().hasValue(item.param.cid)) {
                        if (Buildins.function().hasValue(item.param.highestScore)) {
                            reportScore = (reportScore.add(item.param.highestScore)); 
                        } else {
                            reportScore = (reportScore.add(BigDecimal.valueOf(0L))); 
                        } 

                        if (Buildins.function().hasValue(item.param.readRecordId)) {
                            Buildins.function().add(queryPram, item.param.readRecordId);
                        } else {
                        } 

                        Buildins.function().mapPut(reportResultsMap, item.param.readRecordId, Buildins.function().newWithInitiation(new Report_resultsStructure(), _bean1 -> {
    _bean1.recognized_text = item.param.recognizedText; 
    _bean1.filename = item.param.filename; 
    _bean1.status = item.param.scoreStatus; 
    _bean1.text = item.param.content; 
} ));
                    } else {
                        MaterialDetail.materialName = item.param.materialName; 
                        MaterialDetail.category_id = item.param.category_id; 
                        MaterialDetail.content = item.param.content; 
                        MaterialDetail.pinyin = item.param.pinyin; 
                        MaterialDetail.createdTime = item.param.bcreatedTime; 
                        MaterialDetail.id = item.param.bid; 

                        if (Buildins.function().hasValue(item.param.cid)) {
                            errorSign = "1"; 
                        } else {
                        } 

                        break; 
                    } 

                } 

                if (((Buildins.function().equals(reportScore, BigDecimal.valueOf(0L))) || (Buildins.function().equals(Buildins.function().length(MaterialDetailList), 0L)))) {
                    reportScore = BigDecimal.valueOf(0L); 

                } else {
                    reportScore = (reportScore.divide(BigDecimal.valueOf(Buildins.function().length(MaterialDetailList)), MathContext.DECIMAL128)); 
                } 

                if (Buildins.function().hasValue(MaterialDetail)) {
{
                        String _it0 = errorSign;
                        if (Buildins.function().equals(_it0, "2")) {
                            Buildins.function().mapPut(result, "code", "-6");
                            Buildins.function().mapPut(result, "msg", "音频质量问题:静音过多需要重读，或发音质量过低需要重读");
                        } else {
                            Buildins.function().mapPut(result, "code", "-3");
                            Buildins.function().mapPut(result, "msg", "当前材料跟读未完整读完，无法生成报告！");
                        } 

                    } 
                } else {
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("queryPram：")).append(Buildins.function().toString(queryPram)).toString()));
                    if (Buildins.function().hasValue(queryPram)) {
                        viceEvaluationDetailedList = generateEvaluationReportCustomizeServiceMapper.getAnonymousStructure_0903F75181834EA738590D5E27725CA6(queryPram); 
                        MapListVioceEvaluationDetailed = Buildins.function().listGroupBy(viceEvaluationDetailedList, (item) -> item.voiceEvaluationDetailed.readRecordId); 
                        for (Long index = 0L; index < queryPram.size(); index++) {
                            Long item = queryPram.get(index.intValue());
                            List<AnonymousStructure_0903F75181834EA738590D5E27725CA6> currentLcpEachName_2 = Buildins.function().mapGet(MapListVioceEvaluationDetailed, item);
                            for (Long index1 = 0L; index1 < currentLcpEachName_2.size(); index1++) {
                                LambdaParamWrapper<AnonymousStructure_0903F75181834EA738590D5E27725CA6> item1 = new LambdaParamWrapper<>(currentLcpEachName_2.get(index1.intValue()));
                                Buildins.function().add(reportCharDetailsList, Buildins.function().newWithInitiation(new Report_char_detailsStructure(), _bean1 -> {
    _bean1.char1 = item1.param.voiceEvaluationDetailed.pychar; 
    _bean1.TargetInitial = item1.param.voiceEvaluationDetailed.targetInitial; 
    _bean1.TargetInitialScore = item1.param.voiceEvaluationDetailed.targetInitialScore; 
    _bean1.PredictedInitial = item1.param.voiceEvaluationDetailed.predictedInitial; 
    _bean1.PredictedInitialScore = item1.param.voiceEvaluationDetailed.predictedInitialScore; 
    _bean1.TargetFinal = item1.param.voiceEvaluationDetailed.targetFinal; 
    _bean1.TargetFinalScore = item1.param.voiceEvaluationDetailed.targetFinalScore; 
    _bean1.PredictedFinal = item1.param.voiceEvaluationDetailed.predictedFinal; 
    _bean1.PredictedFinalScore = item1.param.voiceEvaluationDetailed.predictedFinalScore; 
    _bean1.TargetTone = item1.param.voiceEvaluationDetailed.targetTone; 
    _bean1.PredictedTone = item1.param.voiceEvaluationDetailed.predictedTone; 
    _bean1.TargetToneScore = item1.param.voiceEvaluationDetailed.targetToneScore; 
    _bean1.PredictedToneScore = item1.param.voiceEvaluationDetailed.predictedToneScore; 
    _bean1.InitialScore = item1.param.voiceEvaluationDetailed.initialScore; 
    _bean1.FinalScore = item1.param.voiceEvaluationDetailed.finalScore; 
    _bean1.ToneScore = item1.param.voiceEvaluationDetailed.toneScore; 
    _bean1.OverallScore = item1.param.voiceEvaluationDetailed.overallScore; 
} ));
                                Buildins.function().mapPut(inedxList.param, new StringBuilder().append(Buildins.function().toString(item1.param.fileUploadRecord.fileContent)).append(Buildins.function().toString("||")).append(Buildins.function().toString(index1)).toString(), item1.param.voiceEvaluationDetailed.id);
                            } 

                            reportResults = Buildins.function().mapGet(reportResultsMap, item); 
                            reportResults.char_details = Buildins.function().clone(reportCharDetailsList); 
                            reportCharDetailsList = Buildins.function().newWithInitiation(new ArrayList<Report_char_detailsStructure>(), _list1 -> {}); 
                            Buildins.function().add(reportResultsList.param, reportResults);
                        } 

                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("inedxList：")).append(Buildins.function().toString(inedxList.param)).toString()));
                    } else {
                    } 

                    AnalysisReportBody.param = Buildins.function().newWithInitiation(new AnalysisReportBodyStructure(), _bean1 -> {
    _bean1.data = Buildins.function().newWithInitiation(new ArrayList<Report_dataStructure>(), _list2 -> {
    _list2.add(Buildins.function().newWithInitiation(new Report_dataStructure(), _bean3 -> {
    _bean3.status = "completed"; 
    _bean3.results = reportResultsList.param; 
} ));
} ); 
    _bean1.top_n = 10L; 
} ); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("generateEvaluationReport---userId:")).append(Buildins.function().toString("请求前：")).append(Buildins.function().toString(JacksonUtils.toJson(AnalysisReportBody.param))).toString()));
                    abnormalResponse = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfAnalysisReportStructure>().setUrl(appAddr.getAddr().getOrDefault("AudioReport", "") + "/api/pronunciation/batch-report").setOpenSsl(appAddr.getAddr().get("AudioReport-OpenSSL")).setBody(AnalysisReportBody.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfAnalysisReportStructure.class)).getResult(), true, null); 
{
                        Object _it1 = abnormalResponse;
                        if (_it1 instanceof ApiReturnOfAnalysisReportStructure) {
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("generateEvaluationReport---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("interfaceReturn请求后：")).append(Buildins.function().toString(JacksonUtils.toJson(interfaceReturn))).toString()));
                            interfaceReturn = (ApiReturnOfAnalysisReportStructure) abnormalResponse; 
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("generateEvaluationReport---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，interfaceReturn 赋值后：")).append(Buildins.function().toString(JacksonUtils.toJson(interfaceReturn))).toString()));
                            if (Buildins.function().hasValue(interfaceReturn)) {
                                if ((Buildins.function().equals(interfaceReturn.status, "completed"))) {
                                    ReportResultsMain.param.status = interfaceReturn.status; 
                                    ReportResultsMain.param.total_chars = interfaceReturn.total_chars; 
                                    ReportResultsMain.param.type = interfaceReturn.type; 
                                    ReportResultsMain.param.user_id = GlobalContext.getSessionVariable().currentUser.userId; 
                                    ReportResultsMain.param.readingMaterialCategoryId = readingMaterialCategoryId; 
                                    ReportResultsMain.param.reportScore = reportScore; 
                                    ReportResultsMain.param.name = (Buildins.function().formatDateTime(Buildins.function().currDateTime("global"), "yyyyMMddHHmmss", "global") + "报告"); 

                                    ReportResultsMain.param = reportResultsMainEntityService.create(ReportResultsMain.param); 
                                    if (Buildins.function().hasValue(interfaceReturn.dimensions)) {
                                        if (Buildins.function().hasValue(Buildins.function().mapGet(interfaceReturn.dimensions, "position"))) {
                                            tempObj.param = Buildins.function().clone(Buildins.function().mapGet(interfaceReturn.dimensions, "position")); 
                                            Buildins.function().add(ReportResultsMainDimensionsList, Buildins.function().newWithInitiation(new ReportResultsMainDimensionsEntity(), _bean1 -> {
    _bean1.normal_count = tempObj.param.normal_count; 
    _bean1.normal_avg_score = tempObj.param.normal_avg_score; 
    _bean1.deformation_count = tempObj.param.deformation_count; 
    _bean1.deformation_avg_score = tempObj.param.deformation_avg_score; 
    _bean1.problem_ratio = tempObj.param.problem_ratio; 
    _bean1.sort = "1"; 
    _bean1.reportResultsMainId = ReportResultsMain.param.id; 
    _bean1.dimension = "position"; 
} ));
                                        } else {
                                        } 

                                        if (Buildins.function().hasValue(Buildins.function().mapGet(interfaceReturn.dimensions, "nasal"))) {
                                            tempObj.param = Buildins.function().clone(Buildins.function().mapGet(interfaceReturn.dimensions, "nasal")); 
                                            Buildins.function().add(ReportResultsMainDimensionsList, Buildins.function().newWithInitiation(new ReportResultsMainDimensionsEntity(), _bean1 -> {
    _bean1.normal_count = tempObj.param.normal_count; 
    _bean1.normal_avg_score = tempObj.param.normal_avg_score; 
    _bean1.deformation_count = tempObj.param.deformation_count; 
    _bean1.deformation_avg_score = tempObj.param.deformation_avg_score; 
    _bean1.problem_ratio = tempObj.param.problem_ratio; 
    _bean1.sort = "2"; 
    _bean1.reportResultsMainId = ReportResultsMain.param.id; 
    _bean1.dimension = "nasal"; 
} ));
                                        } else {
                                        } 

                                        if (Buildins.function().hasValue(Buildins.function().mapGet(interfaceReturn.dimensions, "aspiration"))) {
                                            tempObj.param = Buildins.function().clone(Buildins.function().mapGet(interfaceReturn.dimensions, "aspiration")); 
                                            Buildins.function().add(ReportResultsMainDimensionsList, Buildins.function().newWithInitiation(new ReportResultsMainDimensionsEntity(), _bean1 -> {
    _bean1.normal_count = tempObj.param.normal_count; 
    _bean1.normal_avg_score = tempObj.param.normal_avg_score; 
    _bean1.deformation_count = tempObj.param.deformation_count; 
    _bean1.deformation_avg_score = tempObj.param.deformation_avg_score; 
    _bean1.problem_ratio = tempObj.param.problem_ratio; 
    _bean1.sort = "3"; 
    _bean1.reportResultsMainId = ReportResultsMain.param.id; 
    _bean1.dimension = "aspiration"; 
} ));
                                        } else {
                                        } 

                                        if (Buildins.function().hasValue(Buildins.function().mapGet(interfaceReturn.dimensions, "other_method"))) {
                                            tempObj.param = Buildins.function().clone(Buildins.function().mapGet(interfaceReturn.dimensions, "other_method")); 
                                            Buildins.function().add(ReportResultsMainDimensionsList, Buildins.function().newWithInitiation(new ReportResultsMainDimensionsEntity(), _bean1 -> {
    _bean1.normal_count = tempObj.param.normal_count; 
    _bean1.normal_avg_score = tempObj.param.normal_avg_score; 
    _bean1.deformation_count = tempObj.param.deformation_count; 
    _bean1.deformation_avg_score = tempObj.param.deformation_avg_score; 
    _bean1.problem_ratio = tempObj.param.problem_ratio; 
    _bean1.sort = "4"; 
    _bean1.reportResultsMainId = ReportResultsMain.param.id; 
    _bean1.dimension = "other_method"; 
} ));
                                        } else {
                                        } 

                                        if (Buildins.function().hasValue(Buildins.function().mapGet(interfaceReturn.dimensions, "single_vowel"))) {
                                            tempObj.param = Buildins.function().clone(Buildins.function().mapGet(interfaceReturn.dimensions, "single_vowel")); 
                                            Buildins.function().add(ReportResultsMainDimensionsList, Buildins.function().newWithInitiation(new ReportResultsMainDimensionsEntity(), _bean1 -> {
    _bean1.normal_count = tempObj.param.normal_count; 
    _bean1.normal_avg_score = tempObj.param.normal_avg_score; 
    _bean1.deformation_count = tempObj.param.deformation_count; 
    _bean1.deformation_avg_score = tempObj.param.deformation_avg_score; 
    _bean1.problem_ratio = tempObj.param.problem_ratio; 
    _bean1.sort = "5"; 
    _bean1.reportResultsMainId = ReportResultsMain.param.id; 
    _bean1.dimension = "single_vowel"; 
} ));
                                        } else {
                                        } 

                                        if (Buildins.function().hasValue(Buildins.function().mapGet(interfaceReturn.dimensions, "multiple_vowel"))) {
                                            tempObj.param = Buildins.function().clone(Buildins.function().mapGet(interfaceReturn.dimensions, "multiple_vowel")); 
                                            Buildins.function().add(ReportResultsMainDimensionsList, Buildins.function().newWithInitiation(new ReportResultsMainDimensionsEntity(), _bean1 -> {
    _bean1.normal_count = tempObj.param.normal_count; 
    _bean1.normal_avg_score = tempObj.param.normal_avg_score; 
    _bean1.deformation_count = tempObj.param.deformation_count; 
    _bean1.deformation_avg_score = tempObj.param.deformation_avg_score; 
    _bean1.problem_ratio = tempObj.param.problem_ratio; 
    _bean1.sort = "6"; 
    _bean1.reportResultsMainId = ReportResultsMain.param.id; 
    _bean1.dimension = "multiple_vowel"; 
} ));
                                        } else {
                                        } 

                                    } else {
                                    } 

                                    if (Buildins.function().hasValue(ReportResultsMainDimensionsList)) {
                                        reportResultsMainDimensionsEntityService.batchCreate(ReportResultsMainDimensionsList);
                                    } else {
                                    } 

                                    if (Buildins.function().hasValue(interfaceReturn.worst_cases)) {
                                        for (Long index = 0L; index < interfaceReturn.worst_cases.size(); index++) {
                                            LambdaParamWrapper<Report_worst_casesStructure> item = new LambdaParamWrapper<>(interfaceReturn.worst_cases.get(index.intValue()));
                                            Buildins.function().add(ReportResultsMainWorstCases, Buildins.function().newWithInitiation(new ReportResultsMainWorstCasesEntity(), _bean1 -> {
    _bean1.reportResultsMainId = ReportResultsMain.param.id; 
    _bean1.dimension = item.param.dimension; 
    _bean1.description = item.param.description; 
    _bean1.score = item.param.score; 
    _bean1.char1 = item.param.char1; 
    _bean1.target = JacksonUtils.toJson(item.param.target); 
    _bean1.recognized = JacksonUtils.toJson(item.param.recognized); 
    _bean1.file1 = item.param.file; 
    _bean1.text = item.param.text; 
    _bean1.recognized_text = item.param.recognized_text; 
    _bean1.char_index = item.param.char_index; 
    _bean1.voiceEvaluationDetailedId = Buildins.function().mapGet(inedxList.param, new StringBuilder().append(Buildins.function().toString(item.param.text)).append(Buildins.function().toString("||")).append(Buildins.function().toString(item.param.char_index)).toString()); 
} ));
                                        } 

                                        if (Buildins.function().hasValue(ReportResultsMainWorstCases)) {
                                            ReportResultsMainWorstCases = reportResultsMainWorstCasesEntityService.batchCreate(ReportResultsMainWorstCases); 
                                        } else {
                                        } 

                                    } else {
                                    } 

                                    Buildins.function().mapPut(result, "code", "1");
                                    Buildins.function().mapPut(result, "msg", "报告生成成功！");
                                } else {
                                } 

                            } else {
                                Buildins.function().mapPut(result, "code", "-4");
                                Buildins.function().mapPut(result, "msg", "报告生成失败，请稍后再尝试！");
                            } 

                        } else if (_it1 instanceof InterfaceError) {
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("generateEvaluationReport---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",abnormalResponse请求后：")).append(Buildins.function().toString(JacksonUtils.toJson(((InterfaceError) abnormalResponse)))).append(Buildins.function().toString(":")).toString()));
                            interfaceReturnError = JacksonUtils.fromJson(((InterfaceError) abnormalResponse).responseBody, ApiReturnOfAnalysisReportStructure.class); 
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("generateEvaluationReport---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",interfaceReturnError:")).append(Buildins.function().toString(interfaceReturnError)).toString()));
                            Buildins.function().mapPut(result, "code", "-5");
                            Buildins.function().mapPut(result, "msg", interfaceReturn.error);
                        } else {
                        } 

                    } 
                } 

            } else {
                Buildins.function().mapPut(result, "code", "-2");
                Buildins.function().mapPut(result, "msg", "查询材料跟读为空，或者材料配置不存在");
            } 

        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "材料分类id为空");
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("generateEvaluationReport---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",result：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
