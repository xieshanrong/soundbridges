package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.AsrMultiModelDataEntity; 
import com.defaulttenant.soundbridges.repository.GetAsrDataCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetAsrDataCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetAsrDataCustomizeServiceMapper getAsrDataCustomizeServiceMapper;

    public AsrMultiModelDataEntity getAsrData(String uuid) {
        String userId = "";
        List<AsrMultiModelDataEntity> asrDatalist = new ArrayList<>();
        AsrMultiModelDataEntity result = new AsrMultiModelDataEntity();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        asrDatalist = Buildins.function().listTransform(getAsrDataCustomizeServiceMapper.getAnonymousStructure_4AD2A2F8B37232A4A99CFF5EFCF5E8B2(userId, uuid), (item) -> item.asrMultiModelData); 
        if ((Buildins.function().length(asrDatalist).compareTo(0L) > 0)) {
            result = Buildins.function().listHead(asrDatalist); 
        } else {
        } 

        return result;
    } 

}
