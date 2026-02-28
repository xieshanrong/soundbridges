package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.stereotype.Service; 

@Service
public class GetTestUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    public Map<String, String> getTestUserInfo() {
        Map<String, String> variable1 = new HashMap<>();
        String variable2 = "";
        String variable3 = "";
        Map<String, String> result = new HashMap<>();
        variable1 = GlobalContext.getSessionVariable().currentUser.extensionInfos; 
        variable2 = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 
        variable3 = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "DensePhone"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("是什么：")).append(Buildins.function().toString(variable1)).append(Buildins.function().toString(",手机号码：")).append(Buildins.function().toString(variable2)).append(Buildins.function().toString("，脱敏：")).append(Buildins.function().toString(variable3)).append(Buildins.function().toString("，cuurentUser:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser)).toString()));
        result = GlobalContext.getSessionVariable().currentUser.extensionInfos; 
        return result;
    } 

}
