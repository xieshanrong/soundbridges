package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.CurrentUserExistWhiteListCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CurrentUserExistWhiteListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CurrentUserExistWhiteListCustomizeServiceMapper currentUserExistWhiteListCustomizeServiceMapper;

    public Boolean currentUserExistWhiteList(String phone) {
        Boolean result = false;
        if (Buildins.function().hasValue(phone)) {
            if ((currentUserExistWhiteListCustomizeServiceMapper.getSql1(phone).compareTo(0L) > 0)) {
                result = true; 
            } else {
                result = false; 
            } 

        } else {
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("currentUsePhone:")).append(Buildins.function().toString(phone)).toString()));
        } 

        return result;
    } 

}
