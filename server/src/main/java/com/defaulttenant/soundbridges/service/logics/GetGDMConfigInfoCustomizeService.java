package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity; 
import com.defaulttenant.soundbridges.repository.GetGDMConfigInfoCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetGDMConfigInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetGDMConfigInfoCustomizeServiceMapper getGDMConfigInfoCustomizeServiceMapper;

    public List<GuaranteedDeliveryMsgConfigEntity> getGDMConfigInfo() {
        List<GuaranteedDeliveryMsgConfigEntity> result = new ArrayList<>();
        result = CommonFunctionUtil.listTransform(getGDMConfigInfoCustomizeServiceMapper.getAnonymousStructure_6818B345DFAAE4F5A467698E72CBE081(), (item) -> item.guaranteedDeliveryMsgConfig); 
        return result;
    } 

}
