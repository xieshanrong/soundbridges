package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MiddleCallRecordsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.repository.GetMiddleStatisticsDetailCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetMiddleStatisticsDetailCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetMiddleStatisticsDetailCustomizeServiceMapper getMiddleStatisticsDetailCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    public List<AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750> getMiddleStatisticsDetail(MiddleCallRecordsEntity fiter) {
        List<AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750> list = new ArrayList<>();
        Boolean hasNumA = false;
        List<AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750> result = new ArrayList<>();
        if (Buildins.function().hasValue(fiter.numA)) {
            hasNumA = true; 
        } else {
        } 

        list = getMiddleStatisticsDetailCustomizeServiceMapper.getSql1(hasNumA, fiter); 
        for (Long index = 0L; index < list.size(); index++) {
            AnonymousStructure_76D2D2958D52C0F5889F3B1DA4790750 item = list.get(index.intValue());
            item.numA = aesDecService.aesDec(item.numA); 
            item.numB = aesDecService.aesDec(item.numB); 
            item.numX = aesDecService.aesDec(item.numX); 
        } 

        result = list; 
        return result;
    } 

}
