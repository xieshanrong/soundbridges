package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_56C83F2AD39CAB87E6260D94EA9E4887; 
import com.defaulttenant.soundbridges.repository.GetUserAgentCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserAgentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserAgentCustomizeServiceMapper getUserAgentCustomizeServiceMapper;

    public AnonymousStructure_56C83F2AD39CAB87E6260D94EA9E4887 getUserAgent() {
        AnonymousStructure_56C83F2AD39CAB87E6260D94EA9E4887 result = new AnonymousStructure_56C83F2AD39CAB87E6260D94EA9E4887();
        result = Buildins.function().listHead(getUserAgentCustomizeServiceMapper.getAnonymousStructure_56C83F2AD39CAB87E6260D94EA9E4887()); 
        return result;
    } 

}
