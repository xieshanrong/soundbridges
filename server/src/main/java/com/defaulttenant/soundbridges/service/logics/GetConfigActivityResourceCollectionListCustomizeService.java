package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityResourceAllocationEntity; 
import com.defaulttenant.soundbridges.domain.structure.ConfigActivityResourceCollectionListStructure; 
import com.defaulttenant.soundbridges.domain.structure.SoundMaterialConfigListStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_86D01A496516582F6D2FA6095787E8B4; 
import com.defaulttenant.soundbridges.repository.GetConfigActivityResourceCollectionListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.ActivityResourceAllocationEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetConfigActivityResourceCollectionListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ActivityResourceAllocationEntityService activityResourceAllocationEntityService;

    @Autowired
    private GetConfigActivityResourceCollectionListCustomizeServiceMapper getConfigActivityResourceCollectionListCustomizeServiceMapper;

    public ConfigActivityResourceCollectionListStructure getConfigActivityResourceCollectionList(Long activityResourceCollectionId) {
        ActivityResourceAllocationEntity activityResourceCollection = new ActivityResourceAllocationEntity();
        List<SoundMaterialConfigListStructure> SoundMaterialConfigList = new ArrayList<>();
        List<AnonymousStructure_86D01A496516582F6D2FA6095787E8B4> list = new ArrayList<>();
        ConfigActivityResourceCollectionListStructure result = new ConfigActivityResourceCollectionListStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getConfigActivityResourceCollectionList---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",activityResourceCollectionId:")).append(Buildins.function().toString(activityResourceCollectionId)).toString()));
        activityResourceCollection = activityResourceAllocationEntityService.get(activityResourceCollectionId); 
        list = getConfigActivityResourceCollectionListCustomizeServiceMapper.getAnonymousStructure_86D01A496516582F6D2FA6095787E8B4(activityResourceCollectionId); 
        for (Long index = 0L; index < list.size(); index++) {
            LambdaParamWrapper<AnonymousStructure_86D01A496516582F6D2FA6095787E8B4> item = new LambdaParamWrapper<>(list.get(index.intValue()));
            Buildins.function().add(SoundMaterialConfigList, Buildins.function().newWithInitiation(new SoundMaterialConfigListStructure(), _bean1 -> {
    _bean1.rewardAmount = item.param.soundMaterialConfig.rewardAmount; 
    _bean1.aeaProdName = item.param.soundMaterialConfig.aeaProdName; 
    _bean1.quantity = item.param.soundMaterialConfig.quantity; 
    _bean1.materialName = item.param.soundMaterialConfig.materialName; 
    _bean1.remainingQuantity = item.param.soundMaterialConfig.remainingQuantity; 
    _bean1.issuedQuantity = item.param.soundMaterialConfig.issuedQuantity; 
    _bean1.name = item.param.soundTaskConfig.taskTitle; 
} ));
        } 

        result.activityResourceCollection = activityResourceCollection; 
        result.soundMaterialConfigList = SoundMaterialConfigList; 

        return result;
    } 

}
