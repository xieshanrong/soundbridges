package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 
import com.defaulttenant.soundbridges.domain.structure.VideoBusinessCardsSettingDataStructure; 
import com.defaulttenant.soundbridges.service.entities.VideoBusinessCardsSettingEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateOrUpdateVideoBusinessCardsSettingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private VideoBusinessCardsSettingEntityService videoBusinessCardsSettingEntityService;

    public void createOrUpdateVideoBusinessCardsSetting(VideoBusinessCardsSettingDataStructure VideoBusinessCardsSettingData) {
        LambdaParamWrapper<VideoBusinessCardsSettingDataStructure> VideoBusinessCardsSettingDataWrapper = new LambdaParamWrapper<>(VideoBusinessCardsSettingData);
        VideoBusinessCardsSettingEntity VideoBusinessCardsSetting = new VideoBusinessCardsSettingEntity();
        VideoBusinessCardsSetting = Buildins.function().newWithInitiation(new VideoBusinessCardsSettingEntity(), _bean1 -> {
    _bean1.id = VideoBusinessCardsSettingDataWrapper.param.id; 
    _bean1.templateId = VideoBusinessCardsSettingDataWrapper.param.templateId; 
    _bean1.phone = VideoBusinessCardsSettingDataWrapper.param.phone; 
    _bean1.phoneStr = VideoBusinessCardsSettingDataWrapper.param.phoneStr; 
    _bean1.userId = VideoBusinessCardsSettingDataWrapper.param.userId; 
    _bean1.displayName = VideoBusinessCardsSettingDataWrapper.param.displayName; 
} ); 
        videoBusinessCardsSettingEntityService.createOrUpdate(VideoBusinessCardsSetting, null);
        return ;
    } 

}
