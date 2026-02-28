package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundGeneralModelEntity; 
import com.defaulttenant.soundbridges.repository.AddGeneralModelCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundGeneralModelEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class AddGeneralModelCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AddGeneralModelCustomizeServiceMapper addGeneralModelCustomizeServiceMapper;

    @Autowired
    private SoundGeneralModelEntityService soundGeneralModelEntityService;

    public void addGeneralModel(String name, String modelId, String taskId, String finishTime, String wer) {
        LambdaParamWrapper<String> nameWrapper = new LambdaParamWrapper<>(name);
        LambdaParamWrapper<String> taskIdWrapper = new LambdaParamWrapper<>(taskId);
        List<SoundGeneralModelEntity> sel = new ArrayList<>();
        SoundGeneralModelEntity head = new SoundGeneralModelEntity();
        sel = Buildins.function().listTransform(addGeneralModelCustomizeServiceMapper.getAnonymousStructure_AD784E43A2CBEDE84D1771AFADB1DDB6(taskIdWrapper.param), (item) -> item.soundGeneralModel); 
        if ((Buildins.function().length(sel).compareTo(0L) > 0)) {
            head = Buildins.function().listHead(sel); 
            head.wer = wer; 
            head.finishTime = finishTime; 
            head.modelId = modelId; 

            soundGeneralModelEntityService.update(head, Arrays.asList("id", "updatedTime", "finishTime", "wer", "modelId"));
        } else {
            soundGeneralModelEntityService.create(Buildins.function().newWithInitiation(new SoundGeneralModelEntity(), _bean1 -> {
    _bean1.name = nameWrapper.param; 
    _bean1.taskId = taskIdWrapper.param; 
} ));
        } 

        return ;
    } 

}
