package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.repository.IsExistsUserInfoCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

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
