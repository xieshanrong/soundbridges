package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A; 
import com.defaulttenant.soundbridges.repository.GetExpireYunPanCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetExpireYunPanCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetExpireYunPanCustomizeServiceMapper getExpireYunPanCustomizeServiceMapper;

    public String getExpireYunPan() {
        List<AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A> variable1 = new ArrayList<>();
        AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A res = new AnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A();
        String userId = "";
        String result = "";
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        variable1 = getExpireYunPanCustomizeServiceMapper.getAnonymousStructure_B726D2E991D6F47C5FAC99425E9C473A(userId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("variable1")).append(Buildins.function().toString(variable1)).toString()));
        if ((Buildins.function().length(variable1).compareTo(1L) >= 0)) {
            res = Buildins.function().listHead(variable1); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("res")).append(Buildins.function().toString(res)).toString()));
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("输出判断条件")).append(Buildins.function().toString((Buildins.function().hasValue(res.cloudDiskRecord.expireTime) && (res.cloudDiskRecord.expireTime.compareTo(Buildins.function().currDateTime("global")) > 0)))).toString()));
            if ((Buildins.function().hasValue(res.cloudDiskRecord.expireTime) && (res.cloudDiskRecord.expireTime.compareTo(Buildins.function().currDateTime("global")) > 0))) {
                result = "1"; 
            } else {
                result = "0"; 
            } 

        } else {
            result = "0"; 
        } 

        return result;
    } 

}
