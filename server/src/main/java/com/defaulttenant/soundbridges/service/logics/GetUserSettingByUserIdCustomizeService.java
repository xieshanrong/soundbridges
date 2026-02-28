package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserSettingEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DF64EF539A6400DA163217458C100098; 
import com.defaulttenant.soundbridges.repository.GetUserSettingByUserIdCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserSettingByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserSettingByUserIdCustomizeServiceMapper getUserSettingByUserIdCustomizeServiceMapper;

    public UserSettingEntity getUserSettingByUserId() {
        List<AnonymousStructure_DF64EF539A6400DA163217458C100098> list = new ArrayList<>();
        String userId = "";
        UserSettingEntity result = new UserSettingEntity();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        list = getUserSettingByUserIdCustomizeServiceMapper.getAnonymousStructure_DF64EF539A6400DA163217458C100098(userId); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("用户设置id：")).append(Buildins.function().toString(userId)).toString()));
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            result = Buildins.function().get(list, 0L).userSetting; 
        } else {
        } 

        return result;
    } 

}
