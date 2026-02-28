package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MiddleCallRecordsEntity; 
import com.defaulttenant.soundbridges.repository.GetMiddleRecordByCallIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetMiddleRecordByCallIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetMiddleRecordByCallIdCustomizeServiceMapper getMiddleRecordByCallIdCustomizeServiceMapper;

    public MiddleCallRecordsEntity getMiddleRecordByCallId(String callId) {
        List<MiddleCallRecordsEntity> list = new ArrayList<>();
        MiddleCallRecordsEntity head = new MiddleCallRecordsEntity();
        MiddleCallRecordsEntity result = new MiddleCallRecordsEntity();
        if (Buildins.function().hasValue(callId)) {
            list = Buildins.function().listTransform(getMiddleRecordByCallIdCustomizeServiceMapper.getAnonymousStructure_8B7BECCE34AC94AC5485A894DF6E1546(callId), (item) -> item.middleCallRecords); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                head = Buildins.function().get(list, 0L); 
                result = head; 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
