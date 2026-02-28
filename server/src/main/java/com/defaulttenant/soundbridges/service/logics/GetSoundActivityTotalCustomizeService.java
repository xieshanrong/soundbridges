package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.repository.GetSoundActivityTotalCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSoundActivityTotalCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSoundActivityTotalCustomizeServiceMapper getSoundActivityTotalCustomizeServiceMapper;

    public List<SoundActivityEntity> getSoundActivityTotal() {
        List<SoundActivityEntity> result = new ArrayList<>();
        result = Buildins.function().listTransform(getSoundActivityTotalCustomizeServiceMapper.getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(), (item) -> item.soundActivity); 
        return result;
    } 

}
