package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.disabledPersonsFederation.ApiReturnOfGetVerifyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.disabledPersonsFederation.GetVerifyBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.VerifyDigestService; 
import com.defaulttenant.soundbridges.javalogic.VerifySignService; 
import com.defaulttenant.soundbridges.javalogic.VerifySm2Service; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.HashMap; 
import java.util.Map; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class GetVerifyCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private VerifySm2Service verifySm2Service;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private VerifyDigestService verifyDigestService;

    @Autowired
    private VerifySignService verifySignService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfGetVerifyStructure getVerify(String name, String idNumber) {
        GetVerifyBodyStructure Body = new GetVerifyBodyStructure();
        LambdaParamWrapper<String> verifyName = new LambdaParamWrapper<>("");
        LambdaParamWrapper<String> verifyIdNumber = new LambdaParamWrapper<>("");
        Map<String, String> mapDigest = new HashMap<>();
        String digestStr = "";
        String sign = "";
        String timeStr = "";
        String requsetDigst = "";
        String requestSignature = "";
        ApiReturnOfGetVerifyStructure result = new ApiReturnOfGetVerifyStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getVerify入参name：")).append(Buildins.function().toString(name)).append(Buildins.function().toString("，idNumber：")).append(Buildins.function().toString(idNumber)).toString()));
        timeStr = getTimeStampService.getTimeStamp(); 
        verifyName.param = verifySm2Service.verifySm2(naslConfigurationComponent.getCustomConfig("verifyPublicKey"), name); 
        verifyIdNumber.param = verifySm2Service.verifySm2(naslConfigurationComponent.getCustomConfig("verifyPublicKey"), idNumber); 
        mapDigest = Buildins.function().newWithInitiation(new HashMap<String, String>(), _map1 -> {
    _map1.put("name", verifyName.param);
    _map1.put("id_number", verifyIdNumber.param);
} ); 
        digestStr = verifyDigestService.verifyDigest(JacksonUtils.toJson(digestStr)); 
        sign = verifySignService.verifySign(timeStr, digestStr, naslConfigurationComponent.getCustomConfig("verifyPrivateKey")); 
        Body.name = verifyName.param; 
        Body.id_number = verifyIdNumber.param; 

        requsetDigst = ("SM3=" + digestStr); 
        requestSignature = new StringBuilder().append(Buildins.function().toString("KeyId=")).append(Buildins.function().toString(naslConfigurationComponent.getCustomConfig("verifyKeyId"))).append(Buildins.function().toString(",algorithm=\"sm2\",created=")).append(Buildins.function().toString(timeStr)).append(Buildins.function().toString(",headers=\"(request-target):POST /disabled/verify (created):")).append(Buildins.function().toString(timeStr)).append(Buildins.function().toString(" digest:SM3=")).append(Buildins.function().toString(digestStr)).append(Buildins.function().toString("\",signature=\"")).append(Buildins.function().toString(sign)).append(Buildins.function().toString("\"")).toString(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用残疾人信息检验接口入参Digest：")).append(Buildins.function().toString(requsetDigst)).append(Buildins.function().toString("，Signature：")).append(Buildins.function().toString(requestSignature)).append(Buildins.function().toString("，Body：")).append(Buildins.function().toString(Body)).toString()));
        result = ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfGetVerifyStructure>().setUrl(appAddr.getAddr().getOrDefault("disabledPersonsFederation", "") + "/disabled/verify").setOpenSsl(appAddr.getAddr().get("disabledPersonsFederation-OpenSSL")).addHeader("Digest", requsetDigst).addHeader("Signature", requestSignature).addHeader("Content-Type", "application/json").addHeader("Accept", "application/json").setBody(Body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetVerifyStructure.class)).getResult(); 
        return result;
    } 

}
