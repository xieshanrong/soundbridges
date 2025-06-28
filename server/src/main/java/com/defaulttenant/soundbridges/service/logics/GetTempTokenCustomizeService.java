package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.repository.GetTempTokenCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.structure.TokenParamStructure; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetTempTokenCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTempTokenCustomizeServiceMapper getTempTokenCustomizeServiceMapper;

    public TokenParamStructure getTempToken(SoundBridgesTempTokenEntity userParam) {
        List<SoundBridgesTempTokenEntity> tempTokenList = new ArrayList<>();
        TokenParamStructure result = new TokenParamStructure();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getTempToken入参：")).append(CommonFunctionUtil.toString(userParam)).toString()));
        tempTokenList = CommonFunctionUtil.listTransform(getTempTokenCustomizeServiceMapper.getAnonymousStructure_E96EECB10B514D150294F34FC129101C(userParam), (item) -> item.soundBridgesTempToken); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("查询tempTokenList：")).append(CommonFunctionUtil.toString(tempTokenList)).toString()));
        if ((CommonFunctionUtil.length(tempTokenList).compareTo(0L) > 0)) {
            result.isValue = true; 
            result.user = CommonFunctionUtil.get(tempTokenList, 0L); 

        } else {
            result.isValue = false; 

        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getTempToken回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
