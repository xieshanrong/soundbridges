package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import java.util.HashMap; 
import com.defaulttenant.soundbridges.repository.AddUserInfoCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.netease.lowcode.permission.LCAPPermissionService; 
import com.example.lcbIpUtil.model.VO.IpModel; 
import com.defaulttenant.soundbridges.domain.enumeration.UserSourceEnumEnum; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Map; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.fdddf.IDUtil.api.IDUtil; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserRoleMappingService; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserRoleMapping; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.example.lcbIpUtil.api.LoginInfoUtil; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesLoginlogEntityService; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.LoginStatusEnumEnum; 

@Service
public class AddUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private IsExistsUserInfoCustomizeService isExistsUserInfoCustomizeService;

    @Autowired
    private LoginInfoUtil loginInfoUtil;

    @Autowired
    private CreateTokenOverriddenLcap_authCustomizeService createTokenOverriddenLcap_authCustomizeService;

    @Autowired
    private AddUserInfoCustomizeServiceMapper addUserInfoCustomizeServiceMapper;

    @Autowired
    private SoundBridgesLoginlogEntityService soundBridgesLoginlogEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private GetRoleInfoCustomizeService getRoleInfoCustomizeService;

    @Autowired
    private LCAPUserRoleMappingService lCAPUserRoleMappingService;

    public WxLoginParamStructure addUserInfo(LCAPUser userInfo) {
        LambdaParamWrapper<LCAPUser> userInfoWrapper = new LambdaParamWrapper<>(userInfo);
        LambdaParamWrapper<LCAPUser> resutUserInfo = new LambdaParamWrapper<>(new LCAPUser());
        LCAPUser addUserParam = new LCAPUser();
        LCAPUserRoleMapping addUserRoleMapping = new LCAPUserRoleMapping();
        Map<String, String> extensionInfosMap = new HashMap<>();
        com.netease.lowcode.auth.domain.LCAPUser lcapUser = new com.netease.lowcode.auth.domain.LCAPUser();
        Boolean resultoken = false;
        LCAPRole userRole = new LCAPRole();
        LambdaParamWrapper<IpModel> ipInfo = new LambdaParamWrapper<>(new IpModel());
        WxLoginParamStructure result = new WxLoginParamStructure();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用addUserInfo入参：")).append(CommonFunctionUtil.toString(userInfoWrapper.param)).toString()));
        resutUserInfo.param = isExistsUserInfoCustomizeService.isExistsUserInfo(userInfoWrapper.param.phone); 
        ipInfo.param = loginInfoUtil.ipModel(); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("resultUserInfo是什么：")).append(CommonFunctionUtil.toString(resutUserInfo.param)).append(CommonFunctionUtil.toString("，ipInfo是什么：")).append(CommonFunctionUtil.toString(ipInfo.param)).toString()));
        if ((CommonFunctionUtil.notEquals(resutUserInfo.param, null))) {
            LCAPPermissionService.getUserResources(resutUserInfo.param.userId);
            CommonFunctionUtil.mapPut(extensionInfosMap, "loginType", "h5");
            lcapUser.extensionInfos = extensionInfosMap; 
            lcapUser.userId = resutUserInfo.param.userId; 
            lcapUser.userName = resutUserInfo.param.userName; 

            resultoken = createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(lcapUser); 
            userRole = CommonFunctionUtil.listHead(CommonFunctionUtil.listTransform(addUserInfoCustomizeServiceMapper.getAnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625(resutUserInfo.param), (item) -> item.lCAPRole)); 
            if (CommonFunctionUtil.hasValue(userRole.id)) {
                result.userRole = userRole; 
            } else {
            } 

            soundBridgesLoginlogEntityService.create(CommonFunctionUtil.newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginIp = ipInfo.param.ip; 
    _bean1.loginAddress = (ipInfo.param.subdivision + (" " + ipInfo.param.city)); 
    _bean1.loginTime = CommonFunctionUtil.currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_1; 
    _bean1.userId = resutUserInfo.param.userId; 
    _bean1.userName = resutUserInfo.param.userName; 
    _bean1.displayName = resutUserInfo.param.displayName; 
    _bean1.loginPhone = resutUserInfo.param.phone; 
} ));
            result.isSucceed = true; 
            result.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 
            result.userInfo = resutUserInfo.param; 
            result.userRole = userRole; 
            result.isFirstTime = false; 

        } else {
            addUserParam = CommonFunctionUtil.clone(userInfoWrapper.param); 
            if (CommonFunctionUtil.hasValue(userInfoWrapper.param.displayName)) {
                addUserParam.userName = (userInfoWrapper.param.displayName + CommonFunctionUtil.randomInt(1000L, 999999L)); 
            } else {
                addUserParam.userName = ("dw" + IDUtil.UUIDSimple()); 
                addUserParam.displayName = addUserParam.userName; 

            } 

            addUserParam.source = UserSourceEnumEnum.FIELD_Normal; 
            addUserParam.status = UserStatusEnumEnum.FIELD_Normal; 
            addUserParam.userId = CommonFunctionUtil.replace(IDUtil.UUID(), "-", ""); 

            resutUserInfo.param = lCAPUserService.create(addUserParam); 
            if (CommonFunctionUtil.hasValue(resutUserInfo.param.id)) {
                addUserRoleMapping.userId = resutUserInfo.param.userId; 
                addUserRoleMapping.userName = resutUserInfo.param.userName; 
                addUserRoleMapping.source = "普通登录"; 
                addUserRoleMapping.roleId = getRoleInfoCustomizeService.getRoleInfo(); 

                lCAPUserRoleMappingService.create(addUserRoleMapping);
                LCAPPermissionService.getUserResources(resutUserInfo.param.userId);
                CommonFunctionUtil.mapPut(extensionInfosMap, "loginType", "h5");
                lcapUser.extensionInfos = extensionInfosMap; 
                lcapUser.userId = resutUserInfo.param.userId; 
                lcapUser.userName = resutUserInfo.param.userName; 

                resultoken = createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(lcapUser); 
                userRole = CommonFunctionUtil.listHead(CommonFunctionUtil.listTransform(addUserInfoCustomizeServiceMapper.getAnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB86251(resutUserInfo.param), (item) -> item.lCAPRole)); 
                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("userRole是什么：")).append(CommonFunctionUtil.toString(userRole)).append(CommonFunctionUtil.toString("，")).append(CommonFunctionUtil.toString(resutUserInfo.param)).toString()));
                if (CommonFunctionUtil.hasValue(userRole.id)) {
                    result.userRole = userRole; 
                } else {
                } 

                soundBridgesLoginlogEntityService.create(CommonFunctionUtil.newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginIp = ipInfo.param.ip; 
    _bean1.loginAddress = (ipInfo.param.subdivision + (" " + ipInfo.param.city)); 
    _bean1.loginTime = CommonFunctionUtil.currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_1; 
    _bean1.userId = resutUserInfo.param.userId; 
    _bean1.userName = resutUserInfo.param.userName; 
    _bean1.displayName = resutUserInfo.param.displayName; 
    _bean1.loginPhone = resutUserInfo.param.phone; 
} ));
                result.isSucceed = true; 
                result.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 
                result.userInfo = resutUserInfo.param; 
                result.isFirstTime = true; 

            } else {
                soundBridgesLoginlogEntityService.create(CommonFunctionUtil.newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginIp = ipInfo.param.ip; 
    _bean1.loginAddress = (ipInfo.param.subdivision + (" " + ipInfo.param.city)); 
    _bean1.loginTime = CommonFunctionUtil.currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_2; 
    _bean1.loginPhone = userInfoWrapper.param.phone; 
} ));
                result.isSucceed = false; 
                result.isFirstTime = false; 

            } 

        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("addUserInfo调用回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
