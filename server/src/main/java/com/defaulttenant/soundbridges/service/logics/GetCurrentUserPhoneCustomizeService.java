package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.CurrentUserPhoneStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncFrontRervice; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCurrentUserPhoneCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private AesEncFrontRervice aesEncFrontRervice;

    public CurrentUserPhoneStructure getCurrentUserPhone() {
        String phone = "";
        String phStr = "";
        CurrentUserPhoneStructure result = new CurrentUserPhoneStructure();
        phone = Buildins.function().mapGet(GlobalContext.getSessionVariable().currentUser.extensionInfos, "Phone"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("当前用户号码：")).append(Buildins.function().toString(phone)).append(Buildins.function().toString(",userId：")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).toString()));
        phStr = aesDecService.aesDec(phone); 
        result.densePhone = Buildins.function().replace(Buildins.function().clone(phStr), Buildins.function().subString(Buildins.function().clone(phStr), 3L, 4L), "****"); 
        result.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        result.phone = aesEncFrontRervice.aesEncFront(phStr); 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getCurrentUserPhone回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
