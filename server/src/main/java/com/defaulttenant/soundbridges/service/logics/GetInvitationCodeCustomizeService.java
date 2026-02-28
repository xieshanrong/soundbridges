package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.InvitationCodeRecordEntity; 
import com.defaulttenant.soundbridges.javalogic.GenerateUniqueInviteCoService; 
import com.defaulttenant.soundbridges.service.entities.InvitationCodeRecordEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetInvitationCodeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GenerateUniqueInviteCoService generateUniqueInviteCoService;

    @Autowired
    private InvitationCodeRecordEntityService invitationCodeRecordEntityService;

    public Map<String, String> getInvitationCode(String userId) {
        LambdaParamWrapper<String> code = new LambdaParamWrapper<>("");
        Map<String, String> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getInvitationCode---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "非当前用户，非法请求！");
            return result;
        } 

        code.param = generateUniqueInviteCoService.generateUniqueInviteCode(); 
        invitationCodeRecordEntityService.create(Buildins.function().newWithInitiation(new InvitationCodeRecordEntity(), _bean1 -> {
    _bean1.code = code.param; 
    _bean1.userId = GlobalContext.getSessionVariable().currentUser.userId; 
    _bean1.isEffective = true; 
} ));
        Buildins.function().mapPut(result, "code", "1");
        Buildins.function().mapPut(result, "msg", "成功");
        Buildins.function().mapPut(result, "invitationCode", code.param);
        return result;
    } 

}
