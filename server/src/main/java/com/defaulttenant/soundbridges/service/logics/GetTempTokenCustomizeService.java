package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.TokenParamStructure; 
import com.defaulttenant.soundbridges.repository.GetTempTokenCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTempTokenCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetTempTokenCustomizeServiceMapper getTempTokenCustomizeServiceMapper;

    public TokenParamStructure getTempToken(SoundBridgesTempTokenEntity userParam) {
        List<SoundBridgesTempTokenEntity> tempTokenList = new ArrayList<>();
        ZonedDateTime dateTime = ZonedDateTime.now();
        TokenParamStructure result = new TokenParamStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getTempToken入参为：")).append(Buildins.function().toString(userParam)).toString()));
        if (Buildins.function().hasValue(userParam.userId)) {
            dateTime = Buildins.function().currDateTime("global"); 
            tempTokenList = Buildins.function().listTransform(getTempTokenCustomizeServiceMapper.getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(dateTime, userParam), (item) -> item.soundBridgesTempToken); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询tempTokenList：")).append(Buildins.function().toString(tempTokenList)).toString()));
            if ((Buildins.function().length(tempTokenList).compareTo(0L) > 0)) {
                result.isValue = true; 
                result.user = Buildins.function().get(tempTokenList, 0L); 

            } else {
                result.isValue = false; 

            } 

        } else {
            result.isValue = false; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getTempToken回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
