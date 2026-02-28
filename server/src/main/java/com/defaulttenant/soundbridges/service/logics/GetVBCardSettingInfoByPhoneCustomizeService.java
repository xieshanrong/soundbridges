package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA; 
import com.defaulttenant.soundbridges.repository.GetVBCardSettingInfoByPhoneCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetVBCardSettingInfoByPhoneCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVBCardSettingInfoByPhoneCustomizeServiceMapper getVBCardSettingInfoByPhoneCustomizeServiceMapper;

    public AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA getVBCardSettingInfoByPhone(String phone) {
        List<AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA> configList = new ArrayList<>();
        AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA result = new AnonymousStructure_1E9A5201D7537376820471AF7FE59AEA();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getVBCardConfigInfoByPhone入参：")).append(Buildins.function().toString(phone)).toString()));
        if (Buildins.function().hasValue(phone)) {
            configList = Buildins.function().listTransform(getVBCardSettingInfoByPhoneCustomizeServiceMapper.getAnonymousStructure_53B71F14AC12E8C145752775F198B69E(phone), (item) -> item.videoBusinessCardsSetting); 
            if ((Buildins.function().length(configList).compareTo(0L) > 0)) {
                result = Buildins.function().listHead(configList); 
            } else {
            } 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getGDMConfigInfoByPhone回参：")).append(Buildins.function().toString(result)).toString()));
        } else {
        } 

        return result;
    } 

}
