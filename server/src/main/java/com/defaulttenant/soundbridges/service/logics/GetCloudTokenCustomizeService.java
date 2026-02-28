package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CloudDiskRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.apis.cloudDiskAbility.ApiReturnOfGetAccessTokenStructure; 
import com.defaulttenant.soundbridges.repository.GetCloudTokenCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.CloudDiskRecordEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCloudTokenCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UploadTokenCustomizeService uploadTokenCustomizeService;

    @Autowired
    private GetCloudTokenCustomizeServiceMapper getCloudTokenCustomizeServiceMapper;

    @Autowired
    private CloudDiskRecordEntityService cloudDiskRecordEntityService;

    @Autowired
    private NewCreateFirstLevelCatalogCustomizeService newCreateFirstLevelCatalogCustomizeService;

    public void getCloudToken() {
        String userId = "";
        ApiReturnOfGetAccessTokenStructure tokenRsp = new ApiReturnOfGetAccessTokenStructure();
        List<CloudDiskRecordEntity> userList = new ArrayList<>();
        CloudDiskRecordEntity head = new CloudDiskRecordEntity();
        ZonedDateTime nowTime = ZonedDateTime.now();
        LCAP_LOGGER.info(Buildins.function().toString("有去获取token了吗"));
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        tokenRsp = uploadTokenCustomizeService.uploadToken(userId); 
        if (Buildins.function().hasValue(tokenRsp.rspdata.accessToken)) {
            userList = Buildins.function().listTransform(getCloudTokenCustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(userId), (item) -> item.cloudDiskRecord); 
            if ((Buildins.function().length(userList).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(userList); 
                nowTime = Buildins.function().currDateTime("global"); 
                head.token = tokenRsp.rspdata.accessToken; 
                head.startTime = nowTime; 
                head.expireTime = Buildins.function().alterDateTime(nowTime, "Increase", 30L, "day"); 

                cloudDiskRecordEntityService.update(head, Arrays.asList("id", "token", "startTime", "expireTime"));
            } else {
            } 

            newCreateFirstLevelCatalogCustomizeService.newCreateFirstLevelCatalog(userId, tokenRsp.rspdata.accessToken);
        } else {
        } 

        return ;
    } 

}
