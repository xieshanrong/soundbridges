package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.entities.VideoBusinessCardsSettingEntity; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.GetVBCardSettingInfoByPhoneCustomizeServiceMapper; 

@Service
public class GetVBCardSettingInfoByPhoneCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVBCardSettingInfoByPhoneCustomizeServiceMapper getVBCardSettingInfoByPhoneCustomizeServiceMapper;

    public VideoBusinessCardsSettingEntity getVBCardSettingInfoByPhone(String phone) {
        List<VideoBusinessCardsSettingEntity> configList = new ArrayList<>();
        VideoBusinessCardsSettingEntity result = new VideoBusinessCardsSettingEntity();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getVBCardConfigInfoByPhone入参：")).append(CommonFunctionUtil.toString(phone)).toString()));
        configList = CommonFunctionUtil.listTransform(getVBCardSettingInfoByPhoneCustomizeServiceMapper.getAnonymousStructure_FF5123A91320E387441D16A01F1D4961(phone), (item) -> item.videoBusinessCardsSetting); 
        if ((CommonFunctionUtil.length(configList).compareTo(0L) > 0)) {
            result = CommonFunctionUtil.listHead(configList); 
        } else {
        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getGDMConfigInfoByPhone回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
