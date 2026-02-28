package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserBlessingPromptEntity; 
import com.defaulttenant.soundbridges.repository.DelUserBpExpireTimeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserBlessingPromptEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelUserBpExpireTimeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelUserBpExpireTimeCustomizeServiceMapper delUserBpExpireTimeCustomizeServiceMapper;

    @Autowired
    private UserBlessingPromptEntityService userBlessingPromptEntityService;

    public void delUserBpExpireTime() {
        ZonedDateTime currentUser = ZonedDateTime.now();
        List<UserBlessingPromptEntity> res = new ArrayList<>();
        List<Long> delIdList = new ArrayList<>();
        currentUser = Buildins.function().currDateTime("global"); 
        res = Buildins.function().listTransform(delUserBpExpireTimeCustomizeServiceMapper.getAnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF(currentUser), (item) -> item.userBlessingPrompt); 
        if ((Buildins.function().length(res).compareTo(0L) > 0)) {
            delIdList = Buildins.function().listTransform(res, (item) -> item.id); 
            userBlessingPromptEntityService.batchDelete(delIdList);
        } else {
        } 

        return ;
    } 

}
