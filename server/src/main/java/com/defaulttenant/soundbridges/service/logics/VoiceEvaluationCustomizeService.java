package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FileUploadRecordEntity; 
import com.defaulttenant.soundbridges.domain.entities.MaterialRecordFrequencyEntity; 
import com.defaulttenant.soundbridges.domain.entities.VoiceEvaluationDetailedEntity; 
import com.defaulttenant.soundbridges.domain.structure.VoiceEvaluationStructureStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation.ApiReturnOfVoiceassessmentStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation.Assessment_req_detailsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation.Assessment_resp_chardetailsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation.Assessment_resp_reviewResultsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioEvaluation.VoiceassessmentBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.repository.VoiceEvaluationCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.FileUploadRecordEntityService; 
import com.defaulttenant.soundbridges.service.entities.MaterialRecordFrequencyEntityService; 
import com.defaulttenant.soundbridges.service.entities.VoiceEvaluationDetailedEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.math.BigDecimal; 
import java.math.MathContext; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.LinkedHashMap; 
import java.util.List; 
import java.util.Map; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 
import org.springframework.util.ReflectionUtils; 

@Service
public class VoiceEvaluationCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private VoiceEvaluationDetailedEntityService voiceEvaluationDetailedEntityService;

    @Autowired
    private FileUploadRecordEntityService fileUploadRecordEntityService;

    @Autowired
    private VoiceEvaluationCustomizeServiceMapper voiceEvaluationCustomizeServiceMapper;

    @Autowired
    private MaterialRecordFrequencyEntityService materialRecordFrequencyEntityService;

    public VoiceEvaluationStructureStructure voiceEvaluation(String filename, String content, String reference_text, List<String> pinyin, String type, String readRecordId, String materialId, String targetId) {
        LambdaParamWrapper<String> filenameWrapper = new LambdaParamWrapper<>(filename);
        LambdaParamWrapper<String> contentWrapper = new LambdaParamWrapper<>(content);
        LambdaParamWrapper<String> reference_textWrapper = new LambdaParamWrapper<>(reference_text);
        LambdaParamWrapper<List<String>> pinyinWrapper = new LambdaParamWrapper<>(pinyin);
        LambdaParamWrapper<String> readRecordIdWrapper = new LambdaParamWrapper<>(readRecordId);
        if (filename == null) {
            filename = ""; 
        } 

        LambdaParamWrapper<Assessment_req_detailsStructure> voiceEvaluationData = new LambdaParamWrapper<>(new Assessment_req_detailsStructure());
        ApiReturnOfVoiceassessmentStructure returnData = new ApiReturnOfVoiceassessmentStructure();
        BigDecimal totalScore = BigDecimal.ZERO;
        MaterialRecordFrequencyEntity MaterialRecordFrequency = new MaterialRecordFrequencyEntity();
        Long temp = 0L;
        LambdaParamWrapper<BigDecimal> averageScore = new LambdaParamWrapper<>(BigDecimal.valueOf(0L));
        List<VoiceEvaluationDetailedEntity> VoiceEvaluationDetailedList = new ArrayList<>();
        Assessment_resp_reviewResultsStructure ReviewResultsDetail = new Assessment_resp_reviewResultsStructure();
        VoiceassessmentBodyStructure VoiceassessmentBody = new VoiceassessmentBodyStructure();
        Assessment_resp_reviewResultsStructure returnDataResults = new Assessment_resp_reviewResultsStructure();
        VoiceassessmentBodyStructure logVoiceassessmentBody = new VoiceassessmentBodyStructure();
        LambdaParamWrapper<Assessment_req_detailsStructure> logVoiceEvaluationData = new LambdaParamWrapper<>(new Assessment_req_detailsStructure());
        LambdaParamWrapper<Long> readRecordIdObj = new LambdaParamWrapper<>(0L);
        List<String> pycharList = new ArrayList<>();
        List<Long> idList = new ArrayList<>();
        List<BigDecimal> overallScoreList = new ArrayList<>();
        String lengthCheck = "";
        VoiceEvaluationStructureStructure result = new VoiceEvaluationStructureStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("voiceEvaluation--userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("filename：")).append(Buildins.function().toString(filenameWrapper.param)).append(Buildins.function().toString("|reference_text：")).append(Buildins.function().toString(reference_textWrapper.param)).append(Buildins.function().toString("|readRecordId：")).append(Buildins.function().toString(readRecordIdWrapper.param)).append(Buildins.function().toString("|pinyin：")).append(Buildins.function().toString(pinyinWrapper.param)).append(Buildins.function().toString("|materialId：")).append(Buildins.function().toString(materialId)).append(Buildins.function().toString("|targetId：")).append(Buildins.function().toString(targetId)).toString()));
        if (Buildins.function().hasValue(filenameWrapper.param)) {
        } else {
            result.code = "-1"; 
            result.msg = "filename不能为空"; 

            return result;
        } 

        if (Buildins.function().hasValue(contentWrapper.param)) {
        } else {
            result.code = "-1"; 
            result.msg = "content不能为空"; 

            return result;
        } 

        if (Buildins.function().hasValue(reference_textWrapper.param)) {
        } else {
            result.code = "-1"; 
            result.msg = "reference_text不能为空"; 

            return result;
        } 

        if (Buildins.function().hasValue(pinyinWrapper.param)) {
        } else {
            result.code = "-1"; 
            result.msg = "pinyin不能为空"; 

            return result;
        } 

        if (((Buildins.function().equals(type, "1")) || Buildins.function().hasValue(readRecordIdWrapper.param))) {
        } else {
            result.code = "-1"; 
            result.msg = "readRecordId不能为空"; 

            return result;
        } 

        if (((Buildins.function().equals(type, "1")) || (Buildins.function().hasValue(materialId) || Buildins.function().hasValue(targetId)))) {
        } else {
            result.code = "-1"; 
            result.msg = "materialId和targetId不能同时为空"; 

            return result;
        } 

        voiceEvaluationData.param = Buildins.function().newWithInitiation(new Assessment_req_detailsStructure(), _bean1 -> {
    _bean1.filename = filenameWrapper.param; 
    _bean1.content = contentWrapper.param; 
    _bean1.reference_text = reference_textWrapper.param; 
    _bean1.pinyin = (pinyinWrapper.param); 
} ); 
        logVoiceEvaluationData.param = Buildins.function().clone(voiceEvaluationData.param); 
        VoiceassessmentBody.data = Buildins.function().newWithInitiation(new ArrayList<Assessment_req_detailsStructure>(), _list1 -> {
    _list1.add(voiceEvaluationData.param);
} ); 

        logVoiceassessmentBody = Buildins.function().clone(VoiceassessmentBody); 
        logVoiceEvaluationData.param.content = null; 
        logVoiceassessmentBody.data = Buildins.function().newWithInitiation(new ArrayList<Assessment_req_detailsStructure>(), _list1 -> {
    _list1.add(logVoiceEvaluationData.param);
} ); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("voiceEvaluation--userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，请求前：")).append(Buildins.function().toString(JacksonUtils.toJson(logVoiceassessmentBody))).toString()));
        returnData = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfVoiceassessmentStructure>().setUrl(appAddr.getAddr().getOrDefault("AudioEvaluation", "") + "/assessment").setOpenSsl(appAddr.getAddr().get("AudioEvaluation-OpenSSL")).setBody(VoiceassessmentBody).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfVoiceassessmentStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("voiceEvaluation--userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，请求后：")).append(Buildins.function().toString(JacksonUtils.toJson(returnData))).toString()));
{
            String _it0 = returnData.status;
            if (Buildins.function().equals(_it0, "completed")) {
                if ((Buildins.function().notEquals(returnData.results, null))) {
                    returnDataResults = Buildins.function().get(returnData.results, 0L); 
{
                        String _it1 = returnDataResults.status;
                        if (Buildins.function().equals(_it1, "success")) {
                            for (Long index = 0L; index < returnDataResults.char_details.size(); index++) {
                                LambdaParamWrapper<Assessment_resp_chardetailsStructure> item = new LambdaParamWrapper<>(returnDataResults.char_details.get(index.intValue()));
                                if (Buildins.function().hasValue(readRecordIdWrapper.param)) {
                                    readRecordIdObj.param = Buildins.function().convert(readRecordIdWrapper.param, Long.class); 
                                } else {
                                } 

                                Buildins.function().add(VoiceEvaluationDetailedList, Buildins.function().newWithInitiation(new VoiceEvaluationDetailedEntity(), _bean1 -> {
    _bean1.pychar = item.param.char1; 
    _bean1.targetInitial = item.param.TargetInitial; 
    _bean1.targetInitialScore = item.param.TargetInitialScore; 
    _bean1.targetFinal = item.param.TargetFinal; 
    _bean1.targetFinalScore = item.param.TargetFinalScore; 
    _bean1.targetTone = item.param.TargetTone; 
    _bean1.targetToneScore = item.param.TargetToneScore; 
    _bean1.predictedInitial = item.param.PredictedInitial; 
    _bean1.predictedInitialScore = item.param.PredictedInitialScore; 
    _bean1.predictedFinal = item.param.PredictedFinal; 
    _bean1.predictedFinalScore = item.param.PredictedFinalScore; 
    _bean1.predictedTone = item.param.PredictedTone; 
    _bean1.predictedToneScore = item.param.PredictedToneScore; 
    _bean1.initialScore = item.param.InitialScore; 
    _bean1.finalScore = item.param.FinalScore; 
    _bean1.toneScore = item.param.ToneScore; 
    _bean1.overallScore = item.param.OverallScore; 
    _bean1.userId = GlobalContext.getSessionVariable().currentUser.userId; 
    _bean1.readRecordId = readRecordIdObj.param; 
} ));
                                if (Buildins.function().hasValue(item.param.OverallScore)) {
                                    totalScore = (totalScore.add(item.param.OverallScore)); 
                                } else {
                                    totalScore = (totalScore.add(BigDecimal.valueOf(0L))); 
                                } 

                            } 

                            if (Buildins.function().hasValue(VoiceEvaluationDetailedList)) {
                                VoiceEvaluationDetailedList = voiceEvaluationDetailedEntityService.batchCreate(VoiceEvaluationDetailedList); 
                            } else {
                            } 

{
                                String _it2 = type;
                                if (Buildins.function().equals(_it2, "1")) {
                                    for (Long index = 0L; index < VoiceEvaluationDetailedList.size(); index++) {
                                        VoiceEvaluationDetailedEntity item = VoiceEvaluationDetailedList.get(index.intValue());
                                        Buildins.function().add(idList, item.id);
                                        Buildins.function().add(pycharList, item.pychar);
                                        Buildins.function().add(overallScoreList, item.overallScore);
                                    } 

                                    result.pycharList = pycharList; 
                                    result.vedIdList = idList; 
                                    result.overallScoreList = overallScoreList; 
                                    result.recognized_text = returnDataResults.recognized_text; 
                                    result.lengthCheck = returnDataResults.length_check; 

                                } else {
                                    result.lengthCheck = returnDataResults.length_check; 

                                    if ((totalScore.compareTo(BigDecimal.valueOf(0L)) > -1)) {
                                        if (((Buildins.function().equals(totalScore, BigDecimal.valueOf(0L))) || (Buildins.function().equals(Buildins.function().length(returnDataResults.char_details), 0L)))) {
                                            averageScore.param = BigDecimal.valueOf(0L); 

                                        } else {
                                            averageScore.param = (totalScore.divide(BigDecimal.valueOf(Buildins.function().length(returnDataResults.char_details)), MathContext.DECIMAL128)); 
                                        } 

                                        fileUploadRecordEntityService.update(Buildins.function().newWithInitiation(new FileUploadRecordEntity(), _bean1 -> {
    _bean1.fraction = averageScore.param; 
    _bean1.id = Buildins.function().convert(readRecordIdWrapper.param, Long.class); 
} ), Arrays.asList("id", "fraction", "updatedBy"));
                                        if (Buildins.function().hasValue(materialId)) {
                                            MaterialRecordFrequency = voiceEvaluationCustomizeServiceMapper.getSql1(GlobalContext.getSessionVariable().currentUser, materialId); 
                                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("voiceEvaluation--userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("MaterialRecordFrequency：")).append(Buildins.function().toString(MaterialRecordFrequency)).append(Buildins.function().toString("，materialId：")).append(Buildins.function().toString(materialId)).toString()));
                                            ReviewResultsDetail = Buildins.function().get(returnData.results, 0L); 
                                            if (((Buildins.function().equals("0", returnDataResults.length_check)) || (Buildins.function().equals("2", returnDataResults.length_check)))) {
                                                lengthCheck = "1"; 
                                            } else {
                                                lengthCheck = "2"; 
                                            } 

                                            MaterialRecordFrequency.highestScore = averageScore.param; 
                                            MaterialRecordFrequency.filename = ReviewResultsDetail.filename; 
                                            MaterialRecordFrequency.scoreStatus = ReviewResultsDetail.status; 
                                            MaterialRecordFrequency.recognizedText = ReviewResultsDetail.recognized_text; 
                                            MaterialRecordFrequency.reread = lengthCheck; 
                                            MaterialRecordFrequency.readRecordId = Buildins.function().convert(readRecordIdWrapper.param, Long.class); 

                                            materialRecordFrequencyEntityService.update(MaterialRecordFrequency, Arrays.asList("id", "highestScore", "filename", "scoreStatus", "recognizedText", "readRecordId", "reread", "updatedTime"));
                                        } else {
                                        } 

                                        if (Buildins.function().hasValue(targetId)) {
                                            MaterialRecordFrequency = voiceEvaluationCustomizeServiceMapper.getSql2(GlobalContext.getSessionVariable().currentUser, targetId); 
                                            MaterialRecordFrequency.highestScore = BigDecimal.valueOf(temp); 

                                            MaterialRecordFrequency.filename = ReviewResultsDetail.filename; 
                                            MaterialRecordFrequency.scoreStatus = ReviewResultsDetail.status; 
                                            MaterialRecordFrequency.recognizedText = ReviewResultsDetail.recognized_text; 
                                            MaterialRecordFrequency.readRecordId = Buildins.function().convert(readRecordIdWrapper.param, Long.class); 
                                            MaterialRecordFrequency.reread = "2"; 

                                            materialRecordFrequencyEntityService.update(MaterialRecordFrequency, Arrays.asList("id", "highestScore", "filename", "scoreStatus", "recognizedText", "readRecordId", "reread", "updatedTime"));
                                        } else {
                                        } 

                                    } else {
                                    } 

                                } 

                            } 
                            result.code = "1"; 
                            result.msg = returnDataResults.status; 

                        } else {
                            result.code = "-4"; 
                            result.msg = returnDataResults.error; 

                        } 

                    } 
                } else {
                    result.code = "-3"; 
                    result.msg = "音频检测返回为空！"; 

                } 

            } else {
                result.code = "-2"; 
                result.msg = "音频检测失败！"; 

            } 

        } 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("voiceEvaluation--userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result请求前：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

    public void voiceEvaluationValidateDefaultValue(Object ext) throws Exception {
        try {
            Field filename = ReflectionUtils.findField(ext.getClass(), "filename");
            if (filename != null) {
                ReflectionUtils.makeAccessible(filename);
                if (ReflectionUtils.getField(filename, ext) == null) {
                    ReflectionUtils.setField(filename, ext, "");
                } 

            } 

        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set default value error", e);
            throw e; 
        } 
    } 

    public Map<String, Object> voiceEvaluationValidateRestDefaultValue(String filename, String content, String reference_text, List<String> pinyin, String type, String readRecordId, String materialId, String targetId) throws Exception {
        Map<String, Object> elements = new LinkedHashMap<>();
        try {
            if (filename == null) {
                filename = ""; 
            } 

            elements.put("filename", filename);
            elements.put("content", content);
            elements.put("reference_text", reference_text);
            elements.put("pinyin", pinyin);
            elements.put("type", type);
            elements.put("readRecordId", readRecordId);
            elements.put("materialId", materialId);
            elements.put("targetId", targetId);
        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set rest default value error", e);
            throw e; 
        } 
        return elements;
    } 

}
