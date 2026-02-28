package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.BlessingRecordsEntity; 
import com.defaulttenant.soundbridges.repository.GetBrInfoByUserIdNewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetBrInfoByUserIdNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetBrInfoByUserIdNewCustomizeServiceMapper getBrInfoByUserIdNewCustomizeServiceMapper;

    public Boolean getBrInfoByUserIdNew() {
        List<BlessingRecordsEntity> listBr = new ArrayList<>();
        String userId = "";
        Boolean result = false;
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getBrInfoByUserId---userId:")).append(Buildins.function().toString(userId)).toString()));
        listBr = Buildins.function().listTransform(getBrInfoByUserIdNewCustomizeServiceMapper.getAnonymousStructure_9D129BD40911AE823B57E63CC466FAD8(userId), (item) -> item.blessingRecords); 
        if ((Buildins.function().length(listBr).compareTo(0L) > 0)) {
            result = true; 
        } else {
            result = false; 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getBrInfoByUserId回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
