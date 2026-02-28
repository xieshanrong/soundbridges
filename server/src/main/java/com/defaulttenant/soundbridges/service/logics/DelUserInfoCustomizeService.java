package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267; 
import com.defaulttenant.soundbridges.repository.DelUserInfoCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.Arrays; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelUserInfoCustomizeServiceMapper delUserInfoCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private LCAPUserService lCAPUserService;

    public void delUserInfo() {
        AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267 userInfo = new AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267();
        userInfo = Buildins.function().listHead(Buildins.function().listTransform(delUserInfoCustomizeServiceMapper.getAnonymousStructure_C1B33B5C38A667CD7DA74841C0965267(GlobalContext.getSessionVariable().currentUser), (item) -> item)); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("delUserInfo:是什么")).append(Buildins.function().toString(userInfo)).toString()));
        if (Buildins.function().hasValue(userInfo.lCAPUser.id, userInfo.lCAPUserRoleMapping.id)) {
            if ((Buildins.function().equals(userInfo.lCAPUser.id, Buildins.function().fromString(naslConfigurationComponent.getCustomConfig("touristID"), Long.class)))) {
            } else {
                userInfo.lCAPUser.status = UserStatusEnumEnum.FIELD_Forbidden; 
                lCAPUserService.update(userInfo.lCAPUser, Arrays.asList("id", "status"));
                LCAP_LOGGER.info(Buildins.function().toString("delUserInfo更新成功"));
            } 

        } else {
        } 

        return ;
    } 

}
