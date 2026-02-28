package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserRoleMapping; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.LoginStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.UserSourceEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.UserInfoH5Structure; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.AddUserInfoCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserRoleMappingService; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesLoginlogEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.fdddf.IDUtil.api.IDUtil; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.permission.LCAPPermissionService; 
import java.util.Arrays; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class AddUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private GetUserInfoCustomizeService getUserInfoCustomizeService;

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private CreateTokenOverriddenLcap_authCustomizeService createTokenOverriddenLcap_authCustomizeService;

    @Autowired
    private AddUserInfoCustomizeServiceMapper addUserInfoCustomizeServiceMapper;

    @Autowired
    private SoundBridgesLoginlogEntityService soundBridgesLoginlogEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetUserInfoH5CustomizeService getUserInfoH5CustomizeService;

    @Autowired
    private GetRoleH5CustomizeService getRoleH5CustomizeService;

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
        UserInfoH5Structure userInfoH5 = new UserInfoH5Structure();
        String decryptData = "";
        String phone = "";
        String decode = "";
        WxLoginParamStructure result = new WxLoginParamStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用addUserInfo入参：")).append(Buildins.function().toString(userInfoWrapper.param)).toString()));
        decryptData = aesDecService.aesDec(userInfoWrapper.param.phone); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用解密数据：")).append(Buildins.function().toString(decryptData)).toString()));
        if (Buildins.function().hasValue(decryptData)) {
            phone = Buildins.function().subString(decryptData, 0L, 11L); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用addUserInfo入参：")).append(Buildins.function().toString(phone)).toString()));
            userInfoWrapper.param.phone = aesEncService.aesEnc(phone); 
            userInfoWrapper.param.densePhone = Buildins.function().replace(Buildins.function().clone(phone), Buildins.function().subString(Buildins.function().clone(phone), 3L, 4L), "****"); 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用addUserInfo入参：")).append(Buildins.function().toString(userInfoWrapper.param)).toString()));
            if (Buildins.function().hasValue(userInfoWrapper.param.phone)) {
                resutUserInfo.param = getUserInfoCustomizeService.getUserInfo(userInfoWrapper.param.phone); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("resultUserInfo是什么：")).append(Buildins.function().toString(resutUserInfo.param)).toString()));
                if (((Buildins.function().notEquals(resutUserInfo.param, null)) && (Buildins.function().notEquals(resutUserInfo.param.status, UserStatusEnumEnum.FIELD_Forbidden)))) {
                    if ((Buildins.function().equals(resutUserInfo.param.status, UserStatusEnumEnum.FIELD_Normal))) {
                    } else {
                        resutUserInfo.param.status = UserStatusEnumEnum.FIELD_Normal; 
                        lCAPUserService.update(resutUserInfo.param, Arrays.asList("id", "status"));
                    } 

                    Buildins.function().mapPut(extensionInfosMap, "loginType", "h5");
                    lcapUser.extensionInfos = extensionInfosMap; 
                    lcapUser.userId = resutUserInfo.param.userId; 
                    lcapUser.userName = resutUserInfo.param.userName; 

                    resultoken = createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(lcapUser); 
                    LCAPPermissionService.getUserResources(resutUserInfo.param.userId);
                    userRole = Buildins.function().listHead(Buildins.function().listTransform(addUserInfoCustomizeServiceMapper.getAnonymousStructure_E6F8194367DD26A5E795A7144D117BE2(resutUserInfo.param), (item) -> item.lCAPRole)); 
                    soundBridgesLoginlogEntityService.create(Buildins.function().newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginTime = Buildins.function().currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_1; 
    _bean1.userId = resutUserInfo.param.userId; 
    _bean1.userName = resutUserInfo.param.userName; 
    _bean1.displayName = resutUserInfo.param.displayName; 
    _bean1.loginPhone = resutUserInfo.param.phone; 
} ));
                    result.isSucceed = true; 
                    result.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 
                    result.isFirstTime = false; 
                    result.userInfo = getUserInfoH5CustomizeService.getUserInfoH5(resutUserInfo.param); 
                    result.userRole = getRoleH5CustomizeService.getRoleH5(userRole); 

                } else {
                    addUserParam = Buildins.function().clone(userInfoWrapper.param); 
                    if (Buildins.function().hasValue(userInfoWrapper.param.displayName)) {
                        addUserParam.userName = (userInfoWrapper.param.displayName + Buildins.function().randomInt(1000L, 999999L)); 
                    } else {
                        addUserParam.userName = ("dw" + IDUtil.UUIDSimple()); 
                        addUserParam.displayName = addUserParam.userName; 

                    } 

                    addUserParam.source = UserSourceEnumEnum.FIELD_Normal; 
                    addUserParam.status = UserStatusEnumEnum.FIELD_Normal; 
                    addUserParam.userId = Buildins.function().replace(IDUtil.UUID(), "-", ""); 

                    resutUserInfo.param = lCAPUserService.create(addUserParam); 
                    if (Buildins.function().hasValue(resutUserInfo.param.id)) {
                        addUserRoleMapping.userId = resutUserInfo.param.userId; 
                        addUserRoleMapping.userName = resutUserInfo.param.userName; 
                        addUserRoleMapping.source = "普通登录"; 
                        addUserRoleMapping.roleId = getRoleInfoCustomizeService.getRoleInfo(); 

                        lCAPUserRoleMappingService.create(addUserRoleMapping);
                        Buildins.function().mapPut(extensionInfosMap, "loginType", "h5");
                        lcapUser.extensionInfos = extensionInfosMap; 
                        lcapUser.userId = resutUserInfo.param.userId; 
                        lcapUser.userName = resutUserInfo.param.userName; 

                        resultoken = createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(lcapUser); 
                        LCAPPermissionService.getUserResources(resutUserInfo.param.userId);
                        userRole = Buildins.function().listHead(Buildins.function().listTransform(addUserInfoCustomizeServiceMapper.getAnonymousStructure_E6F8194367DD26A5E795A7144D117BE21(resutUserInfo.param), (item) -> item.lCAPRole)); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("userRole是什么：")).append(Buildins.function().toString(userRole)).append(Buildins.function().toString("，")).append(Buildins.function().toString(resutUserInfo.param)).toString()));
                        if (Buildins.function().hasValue(userRole.id)) {
                            result.userRole = getRoleH5CustomizeService.getRoleH5(userRole); 
                        } else {
                        } 

                        soundBridgesLoginlogEntityService.create(Buildins.function().newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginTime = Buildins.function().currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_1; 
    _bean1.userId = resutUserInfo.param.userId; 
    _bean1.userName = resutUserInfo.param.userName; 
    _bean1.displayName = resutUserInfo.param.displayName; 
    _bean1.loginPhone = resutUserInfo.param.phone; 
} ));
                        result.isSucceed = true; 
                        result.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 
                        result.isFirstTime = true; 
                        result.userInfo = getUserInfoH5CustomizeService.getUserInfoH5(resutUserInfo.param); 

                    } else {
                        soundBridgesLoginlogEntityService.create(Buildins.function().newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginTime = Buildins.function().currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_2; 
    _bean1.loginPhone = userInfoWrapper.param.phone; 
} ));
                        result.isSucceed = false; 
                        result.isFirstTime = false; 

                    } 

                } 

            } else {
            } 

        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("addUserInfo调用回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
