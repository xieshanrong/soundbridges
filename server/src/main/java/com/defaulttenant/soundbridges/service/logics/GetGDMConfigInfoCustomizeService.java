package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_72B8E5F6F7962AF671DD1BCBD2398C13; 
import com.defaulttenant.soundbridges.repository.GetGDMConfigInfoCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetGDMConfigInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetGDMConfigInfoCustomizeServiceMapper getGDMConfigInfoCustomizeServiceMapper;

    public List<AnonymousStructure_72B8E5F6F7962AF671DD1BCBD2398C13> getGDMConfigInfo() {
        List<AnonymousStructure_72B8E5F6F7962AF671DD1BCBD2398C13> result = new ArrayList<>();
        result = Buildins.function().listTransform(getGDMConfigInfoCustomizeServiceMapper.getAnonymousStructure_0B6EF741C69C361A98B0FDC0887D0973(), (item) -> item.guaranteedDeliveryMsgConfig); 
        return result;
    } 

}
