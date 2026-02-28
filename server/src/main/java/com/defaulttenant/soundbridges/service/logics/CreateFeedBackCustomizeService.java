package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FeedBackEntity; 
import com.defaulttenant.soundbridges.service.entities.FeedBackEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateFeedBackCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private FeedBackEntityService feedBackEntityService;

    public void createFeedBack(FeedBackEntity feedBack) {
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createFeedBack入参：")).append(Buildins.function().toString(feedBack)).append(Buildins.function().toString("，")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).toString()));
        feedBack.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        feedBackEntityService.create(feedBack);
        return ;
    } 

}
