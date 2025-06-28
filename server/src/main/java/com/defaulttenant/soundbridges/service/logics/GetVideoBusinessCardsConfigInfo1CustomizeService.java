package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsConfigEntity; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.repository.GetVideoBusinessCardsConfigInfo1CustomizeServiceMapper; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetVideoBusinessCardsConfigInfo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVideoBusinessCardsConfigInfo1CustomizeServiceMapper getVideoBusinessCardsConfigInfo1CustomizeServiceMapper;

    public List<VideoBusinessCardsConfigEntity> getVideoBusinessCardsConfigInfo1() {
        List<VideoBusinessCardsConfigEntity> variable1 = new ArrayList<>();
        List<VideoBusinessCardsConfigEntity> result = new ArrayList<>();
        variable1 = CommonFunctionUtil.listTransform(getVideoBusinessCardsConfigInfo1CustomizeServiceMapper.getAnonymousStructure_30DC60AF19FD05A52A3719624899EAFE(), (item) -> item.videoBusinessCardsConfig); 
        CommonFunctionUtil.addAll(result, CommonFunctionUtil.clone(variable1));
        CommonFunctionUtil.addAll(result, CommonFunctionUtil.clone(variable1));
        return result;
    } 

}
