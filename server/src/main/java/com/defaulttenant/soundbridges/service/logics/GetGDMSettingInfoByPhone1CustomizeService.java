package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F37680FD6B0716657AAC67620202E3B3; 
import com.defaulttenant.soundbridges.repository.GetGDMSettingInfoByPhone1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetGDMSettingInfoByPhone1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetGDMSettingInfoByPhone1CustomizeServiceMapper getGDMSettingInfoByPhone1CustomizeServiceMapper;

    public AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 getGDMSettingInfoByPhone1(String phone) {
        List<AnonymousStructure_F37680FD6B0716657AAC67620202E3B3> configList = new ArrayList<>();
        AnonymousStructure_F37680FD6B0716657AAC67620202E3B3 result = new AnonymousStructure_F37680FD6B0716657AAC67620202E3B3();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getGDMConfigInfoByPhone入参：")).append(Buildins.function().toString(phone)).toString()));
        configList = Buildins.function().listTransform(getGDMSettingInfoByPhone1CustomizeServiceMapper.getAnonymousStructure_7188CC245FCEE7C7F246998FA253C2D2(phone), (item) -> item.guaranteedDeliveryMsgSetting); 
        if ((Buildins.function().length(configList).compareTo(0L) > 0)) {
            result = Buildins.function().listHead(configList); 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getGDMConfigInfoByPhone回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
