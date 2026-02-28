package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 
import com.defaulttenant.soundbridges.domain.structure.VideoBusinessCardsSettingDataStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA; 
import com.defaulttenant.soundbridges.service.entities.VideoBusinessCardsSettingEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateOrUpdateVBCardSettingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVBCardSettingInfoByPhoneCustomizeService getVBCardSettingInfoByPhoneCustomizeService;

    @Autowired
    private VideoBusinessCardsSettingEntityService videoBusinessCardsSettingEntityService;

    public void createOrUpdateVBCardSetting(VideoBusinessCardsSettingDataStructure settingParam) {
        LambdaParamWrapper<VideoBusinessCardsSettingDataStructure> settingParamWrapper = new LambdaParamWrapper<>(settingParam);
        LambdaParamWrapper<AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA> settingInfo = new LambdaParamWrapper<>(new AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA());
        VideoBusinessCardsSettingEntity addSettingInfo = new VideoBusinessCardsSettingEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createOrUpdateVBCardSetting入参：")).append(Buildins.function().toString(settingParamWrapper.param)).toString()));
        settingInfo.param = getVBCardSettingInfoByPhoneCustomizeService.getVBCardSettingInfoByPhone(settingParamWrapper.param.phone); 
        if (Buildins.function().hasValue(settingInfo.param.id)) {
            settingInfo.param.templateId = settingParamWrapper.param.templateId; 
            addSettingInfo = Buildins.function().newWithInitiation(new VideoBusinessCardsSettingEntity(), _bean1 -> {
    _bean1.id = settingInfo.param.id; 
    _bean1.templateId = settingInfo.param.templateId; 
} ); 
            videoBusinessCardsSettingEntityService.update(addSettingInfo, Arrays.asList("id", "updatedBy", "updatedTime", "templateId"));
        } else {
            addSettingInfo = Buildins.function().newWithInitiation(new VideoBusinessCardsSettingEntity(), _bean1 -> {
    _bean1.phone = settingParamWrapper.param.phone; 
    _bean1.phoneStr = settingParamWrapper.param.phoneStr; 
    _bean1.templateId = settingParamWrapper.param.templateId; 
    _bean1.userId = settingParamWrapper.param.userId; 
} ); 
            videoBusinessCardsSettingEntityService.create(addSettingInfo);
        } 

        return ;
    } 

}
