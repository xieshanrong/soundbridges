package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.repository.GetGDMSettingInfoByPhoneCustomizeServiceMapper; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgSettingEntity; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetGDMSettingInfoByPhoneCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetGDMSettingInfoByPhoneCustomizeServiceMapper getGDMSettingInfoByPhoneCustomizeServiceMapper;

    public GuaranteedDeliveryMsgSettingEntity getGDMSettingInfoByPhone(String phone) {
        List<GuaranteedDeliveryMsgSettingEntity> configList = new ArrayList<>();
        GuaranteedDeliveryMsgSettingEntity result = new GuaranteedDeliveryMsgSettingEntity();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getGDMConfigInfoByPhone入参：")).append(CommonFunctionUtil.toString(phone)).toString()));
        configList = CommonFunctionUtil.listTransform(getGDMSettingInfoByPhoneCustomizeServiceMapper.getAnonymousStructure_5448A1BEFEF4345473EBD825020840F9(phone), (item) -> item.guaranteedDeliveryMsgSetting); 
        if ((CommonFunctionUtil.length(configList).compareTo(0L) > 0)) {
            result = CommonFunctionUtil.listHead(configList); 
        } else {
        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getGDMConfigInfoByPhone回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
