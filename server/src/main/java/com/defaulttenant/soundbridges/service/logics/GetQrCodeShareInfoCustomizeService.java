package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E; 
import com.defaulttenant.soundbridges.repository.GetQrCodeShareInfoCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetQrCodeShareInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetQrCodeShareInfoCustomizeServiceMapper getQrCodeShareInfoCustomizeServiceMapper;

    public Boolean getQrCodeShareInfo(String uuid, String sessionId) {
        List<AnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E> list = new ArrayList<>();
        Boolean result = false;
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getQrCodeShareInfo入参uuid:")).append(Buildins.function().toString(uuid)).append(Buildins.function().toString("，sessionId：")).append(Buildins.function().toString(sessionId)).toString()));
        list = getQrCodeShareInfoCustomizeServiceMapper.getAnonymousStructure_8CFA40CE73959D13D18753C4F7341D3E(sessionId, uuid); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            result = true; 
        } else {
            result = false; 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getQrCodeShareInfo回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
