package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C74E3B81FA6282BC6C5E6C449AC33B37; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.ApiReturnOfQueryUserModelsStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.QueryModelsBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.QueryUserModelsBodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.trainingPlatform.QueryUserModelsRspStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncryptByEcbService; 
import com.defaulttenant.soundbridges.javalogic.GenerateSignService; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class QueryUserModelsRequestCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private AesEncryptByEcbService aesEncryptByEcbService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private GenerateSignService generateSignService;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private DeleteUserModelRequestCustomizeService deleteUserModelRequestCustomizeService;

    public ApiReturnOfQueryUserModelsStructure queryUserModelsRequest(String ph) {
        String decPh = "";
        QueryUserModelsBodyStructure body = new QueryUserModelsBodyStructure();
        QueryModelsBodyStructure queryBody = new QueryModelsBodyStructure();
        String queryBodyStr = "";
        String timeStamp = "";
        String traceId = "";
        String sign = "";
        String appid = "";
        ApiReturnOfQueryUserModelsStructure rsp = new ApiReturnOfQueryUserModelsStructure();
        List<QueryUserModelsRspStructure> data = new ArrayList<>();
        List<QueryUserModelsRspStructure> modList = new ArrayList<>();
        QueryUserModelsRspStructure head = new QueryUserModelsRspStructure();
        ApiReturnOfQueryUserModelsStructure result = new ApiReturnOfQueryUserModelsStructure();
        decPh = aesDecService.aesDec(ph); 
        queryBody.msisdn = aesEncryptByEcbService.aesEncryptByEcb(decPh); 
        queryBodyStr = JacksonUtils.toJson(queryBody); 
        appid = naslConfigurationComponent.getCustomConfig("trainingPlatformAppId"); 
        timeStamp = getTimeStampService.getTimeStamp(); 
        traceId = getTraIdService.getTraId(); 
        sign = generateSignService.generateSign(traceId, timeStamp, "queryUserModels", queryBodyStr); 
        body.seq = traceId; 
        body.timeStamp = timeStamp; 
        body.cmdType = "queryUserModels"; 
        body.sign = sign; 
        body.body = queryBody; 
        body.appId = appid; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询用户模型手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，请求body为：")).append(Buildins.function().toString(JacksonUtils.toJson(body))).toString()));
        rsp = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfQueryUserModelsStructure>().setUrl(appAddr.getAddr().getOrDefault("trainingPlatform", "") + "/queryUserModels").setOpenSsl(appAddr.getAddr().get("trainingPlatform-OpenSSL")).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfQueryUserModelsStructure.class)).getResult(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询用户模型手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，响应结果为：")).append(Buildins.function().toString(JacksonUtils.toJson(rsp))).toString()));
        result = rsp; 
        data = rsp.body.results; 
        modList = Buildins.function().listFilter(data, (item) -> (Buildins.function().notEquals(item.modelType, 1L))); 
        Buildins.function().listSort(modList, (item) -> Buildins.function().newWithInitiation(new AnonymousStructure_C74E3B81FA6282BC6C5E6C449AC33B37(), _bean1 -> {
    _bean1.asc = true; 
    _bean1.by = item.trainFinishTime; 
} ));
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("模型结果排序后：")).append(Buildins.function().toString(JacksonUtils.toJson(modList))).toString()));
        if ((Buildins.function().length(modList).compareTo(4L) > 0)) {
            head = Buildins.function().get(modList, 0L); 
            deleteUserModelRequestCustomizeService.deleteUserModelRequest(ph, head.id);
        } else {
        } 

        return result;
    } 

}
