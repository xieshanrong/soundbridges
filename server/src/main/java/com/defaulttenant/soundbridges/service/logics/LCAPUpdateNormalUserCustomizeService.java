package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Arrays; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.context.UserContext; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPUpdateNormalUserCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPUserService lCAPUserService;

    public Boolean lCAPUpdateNormalUser(LCAPUser user, Boolean isUpdate) {
        Boolean result = false;
{
            Boolean _it0 = ((!isUpdate) && ((CommonFunctionUtil.length(user.password).compareTo(12L) <= 0) && (CommonFunctionUtil.length(user.password).compareTo(8L) >= 0)));
            if (CommonFunctionUtil.equals(_it0, true)) {
                user.password = UserContext.encryptPassword(user.password); 
                lCAPUserService.update(user, Arrays.asList("id", "password"));
            } else if (CommonFunctionUtil.equals(_it0, false)) {
                lCAPUserService.update(user, Arrays.asList("id", "userName", "phone", "email", "displayName", "status", "source", "directLeaderId"));
            } else {
            } 

        } 
        result = true; 
        return result;
    } 

}
