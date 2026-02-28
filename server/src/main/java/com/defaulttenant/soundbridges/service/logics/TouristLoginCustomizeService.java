package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.enumeration.ActionRecordTypeEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ActionRecordParamStructure; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.repository.TouristLoginCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.permission.LCAPPermissionService; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class TouristLoginCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private TouristLoginCustomizeServiceMapper touristLoginCustomizeServiceMapper;

    @Autowired
    private CreateTokenOverriddenLcap_authCustomizeService createTokenOverriddenLcap_authCustomizeService;

    @Autowired
    private GetUserInfoH5CustomizeService getUserInfoH5CustomizeService;

    @Autowired
    private GetRoleH5CustomizeService getRoleH5CustomizeService;

    @Autowired
    private CreateActionRecordCustomizeService createActionRecordCustomizeService;

    public WxLoginParamStructure touristLogin() {
        LCAPUser tourist = new LCAPUser();
        Map<String, String> extensionInfosMap = new HashMap<>();
        com.netease.lowcode.auth.domain.LCAPUser lcapUser = new com.netease.lowcode.auth.domain.LCAPUser();
        Boolean resultoken = false;
        LCAPRole userRole = new LCAPRole();
        ActionRecordParamStructure logparam = new ActionRecordParamStructure();
        WxLoginParamStructure result = new WxLoginParamStructure();
        tourist = lCAPUserService.get(Buildins.function().convert(naslConfigurationComponent.getCustomConfig("touristID"), Long.class)); 
        userRole = Buildins.function().listHead(Buildins.function().listTransform(touristLoginCustomizeServiceMapper.getAnonymousStructure_A05606C20DDFEAC8C617622F254DFA27(tourist), (item) -> item.lCAPRole)); 
        LCAPPermissionService.getUserResources(tourist.userId);
        Buildins.function().mapPut(extensionInfosMap, "loginType", "h5");
        lcapUser.extensionInfos = extensionInfosMap; 
        lcapUser.userId = tourist.userId; 
        lcapUser.userName = tourist.userName; 

        resultoken = createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(lcapUser); 
        result.isSucceed = true; 
        result.loginType = naslConfigurationComponent.getCustomConfig("WxLoginType"); 
        result.userInfo = getUserInfoH5CustomizeService.getUserInfoH5(tourist); 
        result.userRole = getRoleH5CustomizeService.getRoleH5(userRole); 

        logparam.logContent = new StringBuilder().append(Buildins.function().toString("游客创建token：")).append(Buildins.function().toString(resultoken)).append(Buildins.function().toString(",调用touristLogin回参：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString(); 
        logparam.type = ActionRecordTypeEnumEnum.FIELD_7; 
        logparam.userId = tourist.userId; 

        createActionRecordCustomizeService.createActionRecord(logparam);
        return result;
    } 

}
