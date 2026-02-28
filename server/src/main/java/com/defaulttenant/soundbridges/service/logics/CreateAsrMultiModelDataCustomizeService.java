package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.AsrMultiModelDataEntity; 
import com.defaulttenant.soundbridges.service.entities.AsrMultiModelDataEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateAsrMultiModelDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AsrMultiModelDataEntityService asrMultiModelDataEntityService;

    public AsrMultiModelDataEntity createAsrMultiModelData(AsrMultiModelDataEntity param) {
        AsrMultiModelDataEntity result = new AsrMultiModelDataEntity();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createAsrMultiModelData入参：")).append(Buildins.function().toString(param)).toString()));
        result = asrMultiModelDataEntityService.create(param); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createAsrMultiModelData回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
