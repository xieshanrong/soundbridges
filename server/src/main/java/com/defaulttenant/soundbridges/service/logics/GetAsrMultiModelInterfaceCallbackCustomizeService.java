package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.AsrMultiModelDataEntity; 
import com.defaulttenant.soundbridges.domain.structure.AsrParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.CallBcakResultStructure; 
import com.defaulttenant.soundbridges.service.entities.AsrMultiModelDataEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetAsrMultiModelInterfaceCallbackCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AsrMultiModelDataEntityService asrMultiModelDataEntityService;

    public CallBcakResultStructure getAsrMultiModelInterfaceCallback(AsrParamStructure request, String userId) {
        AsrMultiModelDataEntity addParam = new AsrMultiModelDataEntity();
        CallBcakResultStructure result = new CallBcakResultStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getAsrMultiModelInterfaceCallback回调数据:")).append(Buildins.function().toString(request)).append(Buildins.function().toString(",userId:")).append(Buildins.function().toString(userId)).toString()));
        addParam.uuid = userId; 

        if ((Buildins.function().equals(request.status, "completed"))) {
            addParam.text = Buildins.function().listHead(request.results).text; 
        } else {
            addParam.text = "未识别到文本"; 
        } 

        asrMultiModelDataEntityService.create(addParam);
        result.status = "completed"; 
        return result;
    } 

}
