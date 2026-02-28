package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0792794FC936E4FD2B93A85F751EE150; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.GetMiddleStatisticsCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetMiddleStatisticsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private GetMiddleStatisticsCustomizeServiceMapper getMiddleStatisticsCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    public List<AnonymousStructure_0792794FC936E4FD2B93A85F751EE150> getMiddleStatistics(String ph) {
        List<AnonymousStructure_0792794FC936E4FD2B93A85F751EE150> list = new ArrayList<>();
        List<AnonymousStructure_0792794FC936E4FD2B93A85F751EE150> result = new ArrayList<>();
        if (Buildins.function().hasValue(ph)) {
            ph = aesEncService.aesEnc(ph); 
            list = getMiddleStatisticsCustomizeServiceMapper.getSql1(ph); 
        } else {
            list = getMiddleStatisticsCustomizeServiceMapper.getSql2(); 
        } 

        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            for (Long index = 0L; index < list.size(); index++) {
                AnonymousStructure_0792794FC936E4FD2B93A85F751EE150 item = list.get(index.intValue());
                item.numA = aesDecService.aesDec(item.numA); 
            } 

            result = list; 
        } else {
        } 

        return result;
    } 

}
