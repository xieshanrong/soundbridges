package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Arrays; 
import com.defaulttenant.soundbridges.service.entities.VideoBusinessCardsSettingEntityService; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class CreateOrUpdateVBCardSettingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private VideoBusinessCardsSettingEntityService videoBusinessCardsSettingEntityService;

    @Autowired
    private AesDecService aesDecService;

    public VideoBusinessCardsSettingEntity createOrUpdateVBCardSetting(VideoBusinessCardsSettingEntity settingParam) {
        String phoneStr = "";
        VideoBusinessCardsSettingEntity result = new VideoBusinessCardsSettingEntity();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用createOrUpdateVBCardSetting入参：")).append(CommonFunctionUtil.toString(settingParam)).toString()));
        if (CommonFunctionUtil.hasValue(settingParam.id)) {
            result = videoBusinessCardsSettingEntityService.update(settingParam, Arrays.asList("id", "updatedBy", "updatedTime", "templateId")); 
        } else {
            phoneStr = aesDecService.aesDec(CommonFunctionUtil.mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone")); 
            settingParam.displayName = CommonFunctionUtil.mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "DisplayName"); 
            settingParam.phoneStr = new StringBuilder().append(CommonFunctionUtil.toString(CommonFunctionUtil.subString(phoneStr, 0L, 3L))).append(CommonFunctionUtil.toString("****")).append(CommonFunctionUtil.toString(CommonFunctionUtil.subString(phoneStr, 7L, 4L))).toString(); 
            settingParam.userId = GlobalContext.getSessionVariable().currentUser.userId; 
            settingParam.phone = CommonFunctionUtil.mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 

            result = videoBusinessCardsSettingEntityService.create(settingParam); 
        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用createOrUpdateVBCardSetting回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
