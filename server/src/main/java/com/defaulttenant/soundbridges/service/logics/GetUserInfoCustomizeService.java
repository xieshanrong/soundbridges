package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.repository.GetUserInfoCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserInfoCustomizeServiceMapper getUserInfoCustomizeServiceMapper;

    public LCAPUser getUserInfo(String phone) {
        LCAPUser resultUserInfo = new LCAPUser();
        if (Buildins.function().hasValue(phone)) {
            resultUserInfo = getUserInfoCustomizeServiceMapper.getSql1(phone); 
        } else {
            resultUserInfo = null; 
        } 

        return resultUserInfo;
    } 

}
