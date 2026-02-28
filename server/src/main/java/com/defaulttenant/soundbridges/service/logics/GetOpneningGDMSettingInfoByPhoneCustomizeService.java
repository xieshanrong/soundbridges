package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.GetOpneningGDMSettingInfoByPhoneCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetOpneningGDMSettingInfoByPhoneCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private GetOpneningGDMSettingInfoByPhoneCustomizeServiceMapper getOpneningGDMSettingInfoByPhoneCustomizeServiceMapper;

    public AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA getOpneningGDMSettingInfoByPhone(String phone) {
        List<AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA> configList = new ArrayList<>();
        AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA result = new AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA();
        phone = aesEncService.aesEnc(phone); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getOpneningGDMConfigInfoByPhone加密后的数据：")).append(Buildins.function().toString(phone)).toString()));
        configList = Buildins.function().listTransform(getOpneningGDMSettingInfoByPhoneCustomizeServiceMapper.getAnonymousStructure_55622F03DF643B39E1BD78BE941CBBC9(phone), (item) -> item.guaranteedDeliveryMsgSetting); 
        if ((Buildins.function().length(configList).compareTo(0L) > 0)) {
            result = Buildins.function().listHead(configList); 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getOpneningGDMConfigInfoByPhone回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
