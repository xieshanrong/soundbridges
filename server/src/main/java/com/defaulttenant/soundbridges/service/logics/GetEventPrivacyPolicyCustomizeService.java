package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_024EC79C30039C72CB46A9DEA17B2254; 
import com.defaulttenant.soundbridges.repository.GetEventPrivacyPolicyCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetEventPrivacyPolicyCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetEventPrivacyPolicyCustomizeServiceMapper getEventPrivacyPolicyCustomizeServiceMapper;

    public String getEventPrivacyPolicy(String activityId) {
        List<AnonymousStructure_024EC79C30039C72CB46A9DEA17B2254> list = new ArrayList<>();
        Long id = 0L;
        AnonymousStructure_024EC79C30039C72CB46A9DEA17B2254 head = new AnonymousStructure_024EC79C30039C72CB46A9DEA17B2254();
        String result = "";
        if (Buildins.function().hasValue(activityId)) {
            id = Buildins.function().convert(activityId, Long.class); 
            list = Buildins.function().listTransform(getEventPrivacyPolicyCustomizeServiceMapper.getAnonymousStructure_790493349450224CCDCB17CE804AB3B6(id), (item) -> item.soundActivity); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().listHead(list); 
                result = head.eventPrivacyPolicy; 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
