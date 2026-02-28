package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.ConfigTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C00358654BD75BC3BF8A67ACF603D0A5; 
import com.defaulttenant.soundbridges.javalogic.ToMapService; 
import com.defaulttenant.soundbridges.repository.GetPromptCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetPromptCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetPromptCustomizeServiceMapper getPromptCustomizeServiceMapper;

    @Autowired
    private ToMapService toMapService;

    public List<Map<String, Object>> getPrompt(ConfigTypeEnum type) {
        List<Map<String, Object>> rspList = new ArrayList<>();
        List<String> newKeyList = new ArrayList<>();
        List<AnonymousStructure_C00358654BD75BC3BF8A67ACF603D0A5> list = new ArrayList<>();
        String listStr = "";
        Map<String, Object> rspMap = new HashMap<>();
        List<Map<String, Object>> result = new ArrayList<>();
        newKeyList = getPromptCustomizeServiceMapper.getSql1(type); 
        for (Long index = 0L; index < newKeyList.size(); index++) {
            String item = newKeyList.get(index.intValue());
            list = Buildins.function().listTransform(getPromptCustomizeServiceMapper.getAnonymousStructure_EA8E84B90931F9D65F242FD3E86CC05D(item, type), (item1) -> item1.soundTaskDetailConfig); 
            listStr = JacksonUtils.toJson(list); 
            rspMap = toMapService.toMap(listStr); 
            Buildins.function().add(rspList, Buildins.function().clone(rspMap));
        } 

        result = rspList; 
        return result;
    } 

}
