package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity; 
import com.defaulttenant.soundbridges.domain.entities.VoiceEvaluationDetailedEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioDesc.ApiReturnOfResultDescStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioDesc.AudioDesc_rep_messagesStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioDesc.AudioDesc_resp_choicesStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.AudioDesc.ResultDescBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetBase64StrService; 
import com.defaulttenant.soundbridges.javalogic.GetCsidService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.Md5HexService; 
import com.defaulttenant.soundbridges.service.entities.ReportResultsMainWorstCasesEntityService; 
import com.defaulttenant.soundbridges.service.entities.VoiceEvaluationDetailedEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.Map; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class ResultExplanaAiCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private VoiceEvaluationDetailedEntityService voiceEvaluationDetailedEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private GetCsidService getCsidService;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private GetBase64StrService getBase64StrService;

    @Autowired
    private Md5HexService md5HexService;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private ReportResultsMainWorstCasesEntityService reportResultsMainWorstCasesEntityService;

    public Map<String, String> resultExplanaAi(String type, Long voiceEvaluationDetailedId, Long reportResultsMainWorstCasesId) {
        LambdaParamWrapper<String> appid = new LambdaParamWrapper<>("");
        String appkey = "";
        String appname = "";
        String uuid = "";
        LambdaParamWrapper<String> csid = new LambdaParamWrapper<>("");
        Map<String, String> map = new HashMap<>();
        String mapStr = "";
        String baseStr = "";
        String timeStr = "";
        String checkSumStr = "";
        String xCheckSum = "";
        ResultDescBodyStructure ResultDescbody = new ResultDescBodyStructure();
        LambdaParamWrapper<AudioDesc_rep_messagesStructure> messages = new LambdaParamWrapper<>(new AudioDesc_rep_messagesStructure());
        String promptContent = "";
        VoiceEvaluationDetailedEntity VoiceEvaluationDetailed = new VoiceEvaluationDetailedEntity();
        ApiReturnOfResultDescStructure ApiReturnOfResultDesc = new ApiReturnOfResultDescStructure();
        AudioDesc_resp_choicesStructure choices = new AudioDesc_resp_choicesStructure();
        ReportResultsMainWorstCasesEntity ReportResultsMainWorstCases = new ReportResultsMainWorstCasesEntity();
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("testResultExplanaAi---userId：")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，voiceEvaluationDetailedId：")).append(Buildins.function().toString(voiceEvaluationDetailedId)).append(Buildins.function().toString(",reportResultsMainWorstCasesId:")).append(Buildins.function().toString(reportResultsMainWorstCasesId)).toString()));
        if (Buildins.function().hasValue(voiceEvaluationDetailedId)) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "voiceEvaluationDetailedId入参不能为空");
            return result;
        } 

        if (((Buildins.function().equals(type, "1")) || Buildins.function().hasValue(reportResultsMainWorstCasesId))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "reportResultsMainWorstCasesId入参不能为空");
            return result;
        } 

        if (Buildins.function().hasValue(type)) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "type入参不能为空");
            return result;
        } 

        VoiceEvaluationDetailed = voiceEvaluationDetailedEntityService.get(voiceEvaluationDetailedId); 
        if ((Buildins.function().notEquals(VoiceEvaluationDetailed.userId, GlobalContext.getSessionVariable().currentUser.userId))) {
            Buildins.function().mapPut(result, "code", "-2");
            Buildins.function().mapPut(result, "msg", "非当前用户信息，无法查询！");
            return result;
        } else {
        } 

        appid.param = naslConfigurationComponent.getCustomConfig("asrAppId"); 
        appkey = naslConfigurationComponent.getCustomConfig("asrAppkey"); 
        appname = naslConfigurationComponent.getCustomConfig("asrAppName"); 
        uuid = getTraIdService.getTraId(); 
        csid.param = getCsidService.getCsid(appid.param, appname, uuid); 
        timeStr = getTimeStampService.getTimeStamp(); 
        map = Buildins.function().newWithInitiation(new HashMap<String, String>(), _map1 -> {
    _map1.put("appid", appid.param);
    _map1.put("csid", csid.param);
} ); 
        mapStr = JacksonUtils.toJson(map); 
        baseStr = getBase64StrService.getBase64Str(mapStr); 
        checkSumStr = new StringBuilder().append(Buildins.function().toString(appkey)).append(Buildins.function().toString(timeStr)).append(Buildins.function().toString(baseStr)).toString(); 
        xCheckSum = md5HexService.md5Hex(checkSumStr); 
        promptContent = new StringBuilder().append(Buildins.function().toString("我把声母\"")).append(Buildins.function().toString(VoiceEvaluationDetailed.targetInitial)).append(Buildins.function().toString("\",发音成了\"")).append(Buildins.function().toString(VoiceEvaluationDetailed.predictedInitial)).append(Buildins.function().toString("\",把韵母\"")).append(Buildins.function().toString(VoiceEvaluationDetailed.targetFinal)).append(Buildins.function().toString("\",发音成了\"")).append(Buildins.function().toString(VoiceEvaluationDetailed.predictedFinal)).append(Buildins.function().toString("\"，把音调\"")).append(Buildins.function().toString(VoiceEvaluationDetailed.targetTone)).append(Buildins.function().toString("\"声,发音成了\"")).append(Buildins.function().toString(VoiceEvaluationDetailed.predictedTone)).append(Buildins.function().toString("\"声，请从以上三个维度，在我正确的维度给予鼓励，在我出错的维度指导我的发音问题，尤其是口腔动作如何修正。输出形式为:\"声母反馈\"+\"韵母反馈\"+\"声调反馈\"，字数不要超过200字。")).toString(); 
        messages.param.role = "user"; 
        messages.param.content = promptContent; 

        ResultDescbody.stream = false; 
        ResultDescbody.model = "Qwen3-30B-A3B"; 
        ResultDescbody.messages = Buildins.function().newWithInitiation(new ArrayList<AudioDesc_rep_messagesStructure>(), _list1 -> {
    _list1.add(messages.param);
} ); 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("resultExplanaAi--userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",pychar:")).append(Buildins.function().toString(VoiceEvaluationDetailed.pychar)).append(Buildins.function().toString("\nX-CheckSum为：")).append(Buildins.function().toString(xCheckSum)).append(Buildins.function().toString("，X-Server-Param为")).append(Buildins.function().toString(baseStr)).append(Buildins.function().toString(",ResultDescbody:")).append(Buildins.function().toString(JacksonUtils.toJson(ResultDescbody))).toString()));
        ApiReturnOfResultDesc = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfResultDescStructure>().setUrl(appAddr.getAddr().getOrDefault("AudioDesc", "") + "/groupaceBwaXq/api/v1/qwen3-30b-a3b-2507/chat/completions").setOpenSsl(appAddr.getAddr().get("AudioDesc-OpenSSL")).addHeader("appKey", appkey).addHeader("X-Server-Param", baseStr).addHeader("X-CurTime", timeStr).addHeader("X-CheckSum", xCheckSum).addHeader("content-type", null).addHeader("x-callback-url", "http://10.5.174.27:8888/test").setBody(ResultDescbody).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfResultDescStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("resultExplanaAi--userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",ResultDescbody:")).append(Buildins.function().toString(JacksonUtils.toJson(ApiReturnOfResultDesc))).toString()));
{
            String _it0 = type;
            if (Buildins.function().equals(_it0, "1")) {
                if ((Buildins.function().length(ApiReturnOfResultDesc.choices).compareTo(0L) > 0)) {
                    choices = Buildins.function().get(ApiReturnOfResultDesc.choices, 0L); 
                } else {
                } 

                if (((Buildins.function().notEquals(choices, null)) && (Buildins.function().notEquals(choices.message, null)))) {
                    Buildins.function().mapPut(result, "content", choices.message.content);
                } else {
                } 

            } else if (Buildins.function().equals(_it0, "2")) {
                if ((Buildins.function().length(ApiReturnOfResultDesc.choices).compareTo(0L) > 0)) {
                    choices = Buildins.function().get(ApiReturnOfResultDesc.choices, 0L); 
                } else {
                } 

                if (((Buildins.function().notEquals(choices, null)) && (Buildins.function().notEquals(choices.message, null)))) {
                    Buildins.function().mapPut(result, "content", choices.message.content);
                    ReportResultsMainWorstCases = reportResultsMainWorstCasesEntityService.get(reportResultsMainWorstCasesId); 
                    if (Buildins.function().hasValue(ReportResultsMainWorstCases)) {
                        ReportResultsMainWorstCases.descriptionAI = choices.message.content; 
                        reportResultsMainWorstCasesEntityService.createOrUpdate(ReportResultsMainWorstCases, null);
                    } else {
                    } 

                } else {
                } 

            } else {
            } 

        } 
        Buildins.function().mapPut(result, "code", "1");
        Buildins.function().mapPut(result, "msg", "success");
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("resultExplanaAi---userid:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",result：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
