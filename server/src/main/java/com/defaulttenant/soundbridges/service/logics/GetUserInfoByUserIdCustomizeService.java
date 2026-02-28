package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.repository.GetUserInfoByUserIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserInfoByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserInfoByUserIdCustomizeServiceMapper getUserInfoByUserIdCustomizeServiceMapper;

    public LCAPUser getUserInfoByUserId(String userId) {
        List<LCAPUser> userInfoLisr = new ArrayList<>();
        LCAPUser result = new LCAPUser();
        userInfoLisr = Buildins.function().listTransform(getUserInfoByUserIdCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userId), (item) -> item.lCAPUser); 
        if (Buildins.function().hasValue(userInfoLisr)) {
            result = Buildins.function().listHead(userInfoLisr); 
        } else {
            result = null; 
        } 

        return result;
    } 

}
