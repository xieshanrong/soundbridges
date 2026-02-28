package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.AppAddrProperties; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk.ApiReturnOfGetRefreshTokenStructure; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudEduMobileCloudDisk.GetRefreshTokenBodyStructure; 
import com.defaulttenant.soundbridges.integration.core.ClientContext; 
import com.defaulttenant.soundbridges.integration.http.HttpCallRequest; 
import com.defaulttenant.soundbridges.repository.RefreshTokenScheduledtasksCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CloudDiskRecordEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpMethod; 
import org.springframework.stereotype.Service; 

@Service
public class RefreshTokenScheduledtasksCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private RefreshTokenScheduledtasksCustomizeServiceMapper refreshTokenScheduledtasksCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Resource
    private AppAddrProperties appAddr;

    @Autowired
    private CloudDiskRecordEntityService cloudDiskRecordEntityService;

    public void refreshTokenScheduledtasks() {
        ZonedDateTime expTime = ZonedDateTime.now();
        List<CloudDiskRecordEntity> cloudDiskRecordList = new ArrayList<>();
        GetRefreshTokenBodyStructure refreshTokenParam = new GetRefreshTokenBodyStructure();
        ApiReturnOfGetRefreshTokenStructure refreshResult = new ApiReturnOfGetRefreshTokenStructure();
        List<CloudDiskRecordEntity> updateCloudDiskRecord = new ArrayList<>();
        expTime = Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Increase", 2L, "day"); 
        cloudDiskRecordList = Buildins.function().listTransform(refreshTokenScheduledtasksCustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(expTime), (item) -> item.cloudDiskRecord); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("数据有哪些：")).append(Buildins.function().toString(cloudDiskRecordList)).toString()));
        if ((Buildins.function().length(cloudDiskRecordList).compareTo(0L) > 0)) {
            for (Long index = 0L; index < cloudDiskRecordList.size(); index++) {
                CloudDiskRecordEntity item = cloudDiskRecordList.get(index.intValue());
                refreshTokenParam.appId = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
                refreshTokenParam.appSecret = naslConfigurationComponent.getCustomConfig("cloudDiskAppSecret"); 
                refreshTokenParam.refreshToken = item.token; 

                refreshResult = ClientContext.get("HTTPS").call(new HttpCallRequest<Object, ApiReturnOfGetRefreshTokenStructure>().setUrl(appAddr.getAddr().getOrDefault("cloudEduMobileCloudDisk", "") + "/open-mpplatform/oauth2/refreshToken").setOpenSsl(appAddr.getAddr().get("cloudEduMobileCloudDisk-OpenSSL")).setBody(refreshTokenParam).setRequestMethod(HttpMethod.resolve("POST")).setReturnClazz(ApiReturnOfGetRefreshTokenStructure.class)).getResult(); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("refreshResult结果是什么：")).append(Buildins.function().toString(refreshResult)).toString()));
                if ((Buildins.function().equals(refreshResult.code, 0L))) {
                    item.token = refreshResult.data.accessToken; 
                    item.expireTime = Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Increase", 30L, "day"); 

                    Buildins.function().add(updateCloudDiskRecord, item);
                } else {
                } 

            } 

            if ((Buildins.function().length(updateCloudDiskRecord).compareTo(0L) > 0)) {
                cloudDiskRecordEntityService.batchUpdate(updateCloudDiskRecord, Arrays.asList("id", "token", "expireTime"));
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
