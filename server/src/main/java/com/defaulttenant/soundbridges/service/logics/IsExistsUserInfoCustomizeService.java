package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.repository.IsExistsUserInfoCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class IsExistsUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private IsExistsUserInfoCustomizeServiceMapper isExistsUserInfoCustomizeServiceMapper;

    public LCAPUser isExistsUserInfo(String phone) {
        LCAPUser resultUserInfo = new LCAPUser();
        resultUserInfo = isExistsUserInfoCustomizeServiceMapper.getSql1(phone); 
        return resultUserInfo;
    } 

}
