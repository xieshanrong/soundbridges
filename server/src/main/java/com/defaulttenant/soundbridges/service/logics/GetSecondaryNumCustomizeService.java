package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SecondaryNumRecordEntity; 
import com.defaulttenant.soundbridges.repository.GetSecondaryNumCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetSecondaryNumCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetSecondaryNumCustomizeServiceMapper getSecondaryNumCustomizeServiceMapper;

    public SecondaryNumRecordEntity getSecondaryNum(String ph) {
        List<SecondaryNumRecordEntity> list = new ArrayList<>();
        SecondaryNumRecordEntity result = new SecondaryNumRecordEntity();
        list = Buildins.function().listTransform(getSecondaryNumCustomizeServiceMapper.getAnonymousStructure_9F96835E0A5ED1E9CAC6EE72CDA6DD18(ph), (item) -> item.secondaryNumRecord); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            result = Buildins.function().get(list, 0L); 
        } else {
        } 

        return result;
    } 

}
