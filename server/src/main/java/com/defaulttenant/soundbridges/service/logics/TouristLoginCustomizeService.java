package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import java.util.HashMap; 
import com.netease.lowcode.permission.LCAPPermissionService; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Map; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.TouristLoginCustomizeServiceMapper; 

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

    public WxLoginParamStructure touristLogin() {
        LCAPUser tourist = new LCAPUser();
        Map<String, String> extensionInfosMap = new HashMap<>();
        com.netease.lowcode.auth.domain.LCAPUser lcapUser = new com.netease.lowcode.auth.domain.LCAPUser();
        Boolean resultoken = false;
        LCAPRole userRole = new LCAPRole();
        WxLoginParamStructure result = new WxLoginParamStructure();
        tourist = lCAPUserService.get(CommonFunctionUtil.convert(naslConfigurationComponent.getCustomConfig("touristID"), Long.class)); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("tourist是什么：")).append(CommonFunctionUtil.toString(tourist)).toString()));
        userRole = CommonFunctionUtil.listHead(CommonFunctionUtil.listTransform(touristLoginCustomizeServiceMapper.getAnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625(tourist), (item) -> item.lCAPRole)); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("userRole是什么：")).append(CommonFunctionUtil.toString(userRole)).toString()));
        if (CommonFunctionUtil.hasValue(userRole.id)) {
            result.userRole = userRole; 
        } else {
        } 

        LCAPPermissionService.getUserResources(tourist.userId);
        CommonFunctionUtil.mapPut(extensionInfosMap, "loginType", "h5");
        lcapUser.extensionInfos = extensionInfosMap; 
        lcapUser.userId = tourist.userId; 
        lcapUser.userName = tourist.userName; 

        resultoken = createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(lcapUser); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("游客创建token：")).append(CommonFunctionUtil.toString(resultoken)).toString()));
        result.isSucceed = true; 
        result.loginType = naslConfigurationComponent.getCustomConfig("WxLoginType"); 
        result.userInfo = tourist; 
        result.userRole = userRole; 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用touristLogin回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
