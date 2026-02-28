package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.AccessToken1BodyStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDriveCapability.ApiReturnOfAccessToken1Structure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.repository.AccessToken1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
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
public class AccessToken1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AccessToken1CustomizeServiceMapper accessToken1CustomizeServiceMapper;

    @Resource
    private AppAddrProperties appAddr;

    public ApiReturnOfAccessToken1Structure accessToken1() {
        String userId = "";
        List<AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A> recordList = new ArrayList<>();
        AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A head = new AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A();
        AccessToken1BodyStructure body = new AccessToken1BodyStructure();
        ApiReturnOfAccessToken1Structure result = new ApiReturnOfAccessToken1Structure();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        if (Buildins.function().hasValue(userId)) {
            recordList = accessToken1CustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(userId); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("获取云盘token的userid为：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，查询到的记录为：")).append(Buildins.function().toString(JacksonUtils.toJson(recordList))).toString()));
            if ((Buildins.function().length(recordList).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(recordList); 
                if (Buildins.function().hasValue(head.cloudDiskRecord.uuid)) {
                    body.uuid = head.cloudDiskRecord.uuid; 

                    result = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfAccessToken1Structure>().setUrl(appAddr.getAddr().getOrDefault("cloudDriveCapability", "") + "/open-mpplatform/oauth2/accessToken1").setOpenSsl(appAddr.getAddr().get("cloudDriveCapability-OpenSSL")).setBody(body).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfAccessToken1Structure.class)).getResult(); 
                } else {
                } 

            } else {
            } 

        } else {
        } 

        return result;
    } 

}
