package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity; 
import com.defaulttenant.soundbridges.repository.GetVideoBusinessCardsConfigInfoCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetVideoBusinessCardsConfigInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVideoBusinessCardsConfigInfoCustomizeServiceMapper getVideoBusinessCardsConfigInfoCustomizeServiceMapper;

    public List<VideoBusinessCardsConfigEntity> getVideoBusinessCardsConfigInfo() {
        List<VideoBusinessCardsConfigEntity> result = new ArrayList<>();
        result = CommonFunctionUtil.listTransform(getVideoBusinessCardsConfigInfoCustomizeServiceMapper.getAnonymousStructure_30DC60AF19FD05A52A3719624899EAFE(), (item) -> item.videoBusinessCardsConfig); 
        return result;
    } 

}
