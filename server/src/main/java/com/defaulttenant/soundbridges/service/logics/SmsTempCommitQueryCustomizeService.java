package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi.ApiReturnOfTempCommitQueryStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.smscenterapi.TempCommitQueryBodyStructure; 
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
public class SmsTempCommitQueryCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTimeStampService getTimeStampService;

    @Autowired
    private Md5HexService md5HexService;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfTempCommitQueryStructure smsTempCommitQuery(String templateId) {
        LambdaParamWrapper<TempCommitQueryBodyStructure> body = new LambdaParamWrapper<>(new TempCommitQueryBodyStructure());
        String timestamp = "";
        String smsSecret = "";
        String smsCompanyId = "";
        String signStr = "";
        String signCode = "";
        Object rsp = new Object();
        ApiReturnOfTempCommitQueryStructure result = new ApiReturnOfTempCommitQueryStructure();
        smsSecret = naslConfigurationComponent.getCustomConfig("smsSecret"); 
        smsCompanyId = naslConfigurationComponent.getCustomConfig("smsCompanyId"); 
        timestamp = getTimeStampService.getTimeStamp(); 
        signStr = new StringBuilder().append(Buildins.function().toString(templateId)).append(Buildins.function().toString(timestamp)).append(Buildins.function().toString(smsSecret)).toString(); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("短信模板状态查询sign加密前为：")).append(Buildins.function().toString(signStr)).toString()));
        signCode = md5HexService.md5Hex(signStr); 
        body.param.companyId = Buildins.function().convert(smsCompanyId, Long.class); 
        body.param.templateId = Buildins.function().convert(templateId, Long.class); 
        body.param.timestamp = Buildins.function().convert(timestamp, Long.class); 
        body.param.signCode = signCode; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("短信模板状态查询入参为：")).append(Buildins.function().toString(JacksonUtils.toJson(body.param))).toString()));
        rsp = LogicCallUtils.callWithInterfaceError(() -> ClientContext.get("HTTP").call(new HttpCallRequest<Object, ApiReturnOfTempCommitQueryStructure>().setUrl(appAddr.getAddr().getOrDefault("smscenterapi", "") + "/smscenterapi/tempCommit/query").setOpenSsl(appAddr.getAddr().get("smscenterapi-OpenSSL")).setBody(body.param).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfTempCommitQueryStructure.class)).getResult(), true, null); 
{
            Object _it0 = rsp;
            if (_it0 instanceof ApiReturnOfTempCommitQueryStructure) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("短信模板状态查询返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(((ApiReturnOfTempCommitQueryStructure) rsp)))).toString()));
                result = (ApiReturnOfTempCommitQueryStructure) rsp; 
            } else if (_it0 instanceof InterfaceError) {
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("短信模板状态查询异常返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(((InterfaceError) _it0)))).toString()));
                result.msg = ((InterfaceError) _it0).errorMsg; 
                result.code = ((InterfaceError) _it0).statusCode; 

            } else {
            } 

        } 
        return result;
    } 

}
