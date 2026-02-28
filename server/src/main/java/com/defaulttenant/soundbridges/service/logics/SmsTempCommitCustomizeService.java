package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi.ApiReturnOfTempCommitCommitStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi.TempCommitCommitBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.javalogic.GetTimeStampService; 
import com.defaulttenant.soundbridges.javalogic.Md5HexService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.definition.error.InterfaceError; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class SmsTempCommitCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private Md5HexService md5HexService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfTempCommitCommitStructure smsTempCommit(String templateHeadline, String templateContent) {
        LambdaParamWrapper<TempCommitCommitBodyStructure> body = new LambdaParamWrapper<>(new TempCommitCommitBodyStructure());
        String timestamp = "";
        String smsSecret = "";
        String smsCompanyId = "";
        String signStr = "";
        String signCode = "";
        Object rsp = new Object();
        ApiReturnOfTempCommitCommitStructure result = new ApiReturnOfTempCommitCommitStructure();
        smsSecret = naslConfigurationComponent.getCustomConfig("smsSecret"); 
        smsCompanyId = naslConfigurationComponent.getCustomConfig("smsCompanyId"); 
        timestamp = getTimeStampService.getTimeStamp(); 
        signStr = new StringBuilder().append(Buildins.function().toString(templateHeadline)).append(Buildins.function().toString(timestamp)).append(Buildins.function().toString(smsSecret)).toString(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("短信模板提交sign加密前为：")).append(Buildins.function().toString(signStr)).toString()));
        signCode = md5HexService.md5Hex(signStr); 
        body.param.companyId = Buildins.function().convert(smsCompanyId, Long.class); 
        body.param.templateHeadline = templateHeadline; 
        body.param.templateContent = templateContent; 
        body.param.type = 0L; 
        body.param.timestamp = Buildins.function().convert(timestamp, Long.class); 
        body.param.signCode = signCode; 
        body.param.sendAudit = 0L; 
        body.param.category = 0L; 
        body.param.svcType = "030"; 
        body.param.templateScene = 0L; 
        body.param.bizAuditorId = 145L; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("短信模板提交入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfTempCommitCommitStructure>().setUrl(appAddr.getAddr().getOrDefault("smscenterapi", "") + "/smscenterapi/tempCommit/commit").setOpenSsl(appAddr.getAddr().get("smscenterapi-OpenSSL")).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfTempCommitCommitStructure.class)).getResult(), true, null); 
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfTempCommitCommitStructure) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("短信模板提交返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(((ApiReturnOfTempCommitCommitStructure) rsp)))).toString()));
                result = (ApiReturnOfTempCommitCommitStructure) rsp; 
            } else if (_it0 instanceof InterfaceError) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("短信模板提交异常为：")).append(Buildins.function().toString(JacksonUtils.toJson(((InterfaceError) _it0)))).toString()));
                result.code = ((InterfaceError) _it0).statusCode; 
                result.msg = ((InterfaceError) _it0).errorMsg; 
                result.data = ((InterfaceError) _it0).responseBody; 

            } else {
            } 

        } 
        return result;
    } 

}
