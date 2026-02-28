package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.PhoneExistWhiteListCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class PhoneExistWhiteListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private PhoneExistWhiteListCustomizeServiceMapper phoneExistWhiteListCustomizeServiceMapper;

    public Boolean phoneExistWhiteList(Long id, String phone) {
        Boolean result = false;
        if (Buildins.function().hasValue(id)) {
            result = Buildins.function().hasValue(phoneExistWhiteListCustomizeServiceMapper.getAnonymousStructure_A1E92C449C57993FACCA57703D1D6FDC(phone, id)); 
        } else {
            result = Buildins.function().hasValue(phoneExistWhiteListCustomizeServiceMapper.getAnonymousStructure_A1E92C449C57993FACCA57703D1D6FDC1(phone)); 
        } 

        return result;
    } 

}
