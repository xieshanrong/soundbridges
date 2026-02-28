package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886; 
import com.defaulttenant.soundbridges.repository.GetActivityHeadCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetActivityHeadCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetActivityHeadCustomizeServiceMapper getActivityHeadCustomizeServiceMapper;

    public AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886 getActivityHead() {
        List<AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886> list = new ArrayList<>();
        Long activityId = 0L;
        AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886 result = new AnonymousStructure_C404F49F8281E11E72D3BF7D486A2886();
        activityId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("followActivityId"), Long.class); 
        list = Buildins.function().listTransform(getActivityHeadCustomizeServiceMapper.getAnonymousStructure_5B51257590EE21FE910F722DD918D1CB(activityId), (item) -> item.soundActivity); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            result = Buildins.function().get(list, 0L); 
        } else {
        } 

        return result;
    } 

}
