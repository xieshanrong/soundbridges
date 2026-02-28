package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.javalogic.GetCloudIdService; 
import com.defaulttenant.soundbridges.javalogic.GetEncodeUrlService; 
import com.defaulttenant.soundbridges.repository.GetRedirectUrlCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CloudDiskRecordEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetRedirectUrlCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCloudIdService getCloudIdService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetEncodeUrlService getEncodeUrlService;

    @Autowired
    private GetRedirectUrlCustomizeServiceMapper getRedirectUrlCustomizeServiceMapper;

    @Autowired
    private CloudDiskRecordEntityService cloudDiskRecordEntityService;

    public String getRedirectUrl(String pageName) {
        String uuid = "";
        String userId = "";
        String url = "";
        String cloudUrl = "";
        String ownUrl = "";
        String appid = "";
        String appkey = "";
        String assembleUrl = "";
        List<CloudDiskRecordEntity> cloudList = new ArrayList<>();
        CloudDiskRecordEntity head = new CloudDiskRecordEntity();
        String result = "";
        uuid = getCloudIdService.getCloudId(); 
        cloudUrl = naslConfigurationComponent.getCustomConfig("cloudDiskBaseUrl"); 
        ownUrl = naslConfigurationComponent.getCustomConfig("ownSystemBaseUrl"); 
        appid = naslConfigurationComponent.getCustomConfig("cloudDiskAppid"); 
        appkey = naslConfigurationComponent.getCustomConfig("cloudDiskAppkey"); 
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        url = new StringBuilder().append(Buildins.function().toString(cloudUrl)).toString(); 
        ownUrl = getEncodeUrlService.getEncodeUrl(new StringBuilder().append(Buildins.function().toString(ownUrl)).append(Buildins.function().toString(pageName)).toString()); 
        assembleUrl = new StringBuilder().append(Buildins.function().toString(cloudUrl)).append(Buildins.function().toString("?pageType=3&appId=")).append(Buildins.function().toString(appid)).append(Buildins.function().toString("&appKey=")).append(Buildins.function().toString(appkey)).append(Buildins.function().toString("&deviceId=")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("&appTitle=soundbridges&uuid=")).append(Buildins.function().toString(uuid)).append(Buildins.function().toString("&redirectUrl=")).append(Buildins.function().toString(ownUrl)).toString(); 
        result = assembleUrl; 
        cloudList = Buildins.function().listTransform(getRedirectUrlCustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(userId), (item) -> item.cloudDiskRecord); 
        if ((Buildins.function().length(cloudList).compareTo(0L) > 0)) {
            head = Buildins.function().listHead(cloudList); 
        } else {
        } 

        head.userId = userId; 
        head.uuid = uuid; 

        cloudDiskRecordEntityService.createOrUpdate(head, null);
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("跳转云盘url：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
