package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserNameByUserIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetUserNameByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserNameByUserIdCustomizeServiceMapper lCAPGetUserNameByUserIdCustomizeServiceMapper;

    public String lCAPGetUserNameByUserId(String userId) {
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> search = new ArrayList<>();
        String result = "";
        if (Buildins.function().hasValue(userId)) {
            search = lCAPGetUserNameByUserIdCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userId); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listHead(search).lCAPUser.userName; 
            } else {
                result = ""; 
            } 

        } else {
            result = ""; 
        } 

        return result;
    } 

}
