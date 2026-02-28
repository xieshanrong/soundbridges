package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.CallRecordsEntity; 
import com.defaulttenant.soundbridges.service.entities.CallRecordsEntityService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class PhysicalCardCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CallRecordsEntityService callRecordsEntityService;

    public void physicalCard(String numA, String numB, String callId, String physicalCardNo) {
        LambdaParamWrapper<String> numAWrapper = new LambdaParamWrapper<>(numA);
        LambdaParamWrapper<String> numBWrapper = new LambdaParamWrapper<>(numB);
        LambdaParamWrapper<String> callIdWrapper = new LambdaParamWrapper<>(callId);
        CallRecordsEntity po = new CallRecordsEntity();
        LambdaParamWrapper<Long> listener = new LambdaParamWrapper<>(0L);
        if ((Buildins.function().equals(numAWrapper.param, physicalCardNo))) {
            listener.param = 0L; 
        } else {
        } 

        if ((Buildins.function().equals(numBWrapper.param, physicalCardNo))) {
            listener.param = 1L; 
        } else {
        } 

        po = Buildins.function().newWithInitiation(new CallRecordsEntity(), _bean1 -> {
    _bean1.numA = numAWrapper.param; 
    _bean1.numB = numBWrapper.param; 
    _bean1.listener = listener.param; 
    _bean1.callId = callIdWrapper.param; 
} ); 
        callRecordsEntityService.create(po);
        return ;
    } 

}
