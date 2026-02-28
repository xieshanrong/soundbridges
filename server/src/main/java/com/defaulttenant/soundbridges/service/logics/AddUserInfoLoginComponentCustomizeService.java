package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserRoleMapping; 
import com.defaulttenant.soundbridges.domain.entities.RegistrationEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.LoginStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.UserSourceEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.UserInfoH5Structure; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.repository.AddUserInfoLoginComponentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserRoleMappingService; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.defaulttenant.soundbridges.service.entities.RegistrationEntityService; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesLoginlogEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.fdddf.IDUtil.api.IDUtil; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.permission.LCAPPermissionService; 
import java.lang.reflect.Field; 
import java.util.Arrays; 
import java.util.HashMap; 
import java.util.LinkedHashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 
import org.springframework.util.ReflectionUtils; 

@Service
public class AddUserInfoLoginComponentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserInfoCustomizeService getUserInfoCustomizeService;

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private CreateTokenOverriddenLcap_authCustomizeService createTokenOverriddenLcap_authCustomizeService;

    @Autowired
    private AddUserInfoLoginComponentCustomizeServiceMapper addUserInfoLoginComponentCustomizeServiceMapper;

    @Autowired
    private SoundBridgesLoginlogEntityService soundBridgesLoginlogEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetUserInfoH5CustomizeService getUserInfoH5CustomizeService;

    @Autowired
    private GetRoleH5CustomizeService getRoleH5CustomizeService;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private RegistrationEntityService registrationEntityService;

    @Autowired
    private GetRoleInfoCustomizeService getRoleInfoCustomizeService;

    @Autowired
    private LCAPUserRoleMappingService lCAPUserRoleMappingService;

    @Autowired
    private RegisterInviterInforCustomizeService registerInviterInforCustomizeService;

    public WxLoginParamStructure addUserInfoLoginComponent(LCAPUser userInfo, String code) {
        LambdaParamWrapper<LCAPUser> userInfoWrapper = new LambdaParamWrapper<>(userInfo);
        LambdaParamWrapper<String> codeWrapper = new LambdaParamWrapper<>(code);
        if (code == null) {
            code = "-1"; 
        } 

        LambdaParamWrapper<LCAPUser> resutUserInfo = new LambdaParamWrapper<>(new LCAPUser());
        LCAPUser addUserParam = new LCAPUser();
        LCAPUserRoleMapping addUserRoleMapping = new LCAPUserRoleMapping();
        Map<String, String> extensionInfosMap = new HashMap<>();
        com.netease.lowcode.auth.domain.LCAPUser lcapUser = new com.netease.lowcode.auth.domain.LCAPUser();
        Boolean resultoken = false;
        LCAPRole userRole = new LCAPRole();
        UserInfoH5Structure userInfoH5 = new UserInfoH5Structure();
        String phone = "";
        String decode = "";
        String densePhone = "";
        String inviterUserld = "";
        Map<String, String> inviterResult = new HashMap<>();
        Boolean isNewUser = false;
        WxLoginParamStructure result = new WxLoginParamStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用addUserInfoLoginComponent入参：")).append(Buildins.function().toString(userInfoWrapper.param)).toString()));
        if (Buildins.function().hasValue(userInfoWrapper.param.phone)) {
            resutUserInfo.param = getUserInfoCustomizeService.getUserInfo(userInfoWrapper.param.phone); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("resultUserInfo是什么：")).append(Buildins.function().toString(resutUserInfo.param)).toString()));
            if ((Buildins.function().notEquals(resutUserInfo.param, null))) {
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
                userRole = Buildins.function().listHead(Buildins.function().listTransform(addUserInfoLoginComponentCustomizeServiceMapper.getAnonymousStructure_E6F8194367DD26A5E795A7144D117BE2(resutUserInfo.param), (item) -> item.lCAPRole)); 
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
                densePhone = aesDecService.aesDec(userInfoWrapper.param.phone); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("手机是什么：")).append(Buildins.function().toString(densePhone)).toString()));
                if (Buildins.function().hasValue(densePhone)) {
                    userInfoWrapper.param.densePhone = new StringBuilder().append(Buildins.function().toString(Buildins.function().subString(densePhone, 0L, 3L))).append(Buildins.function().toString("****")).append(Buildins.function().toString(Buildins.function().subString(densePhone, 7L, 4L))).toString(); 
                } else {
                } 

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
                    registrationEntityService.create(Buildins.function().newWithInitiation(new RegistrationEntity(), _bean1 -> {
    _bean1.userid = resutUserInfo.param.userId; 
    _bean1.userNumber = resutUserInfo.param.densePhone; 
    _bean1.denseNumber = resutUserInfo.param.phone; 
} ));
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
                    userRole = Buildins.function().listHead(Buildins.function().listTransform(addUserInfoLoginComponentCustomizeServiceMapper.getAnonymousStructure_E6F8194367DD26A5E795A7144D117BE21(resutUserInfo.param), (item) -> item.lCAPRole)); 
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
                    result.userInfo = getUserInfoH5CustomizeService.getUserInfoH5(resutUserInfo.param); 
                    result.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 
                    result.isSucceed = true; 
                    result.isFirstTime = true; 

                    isNewUser = true; 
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

            if (((Buildins.function().notEquals(codeWrapper.param, "-1")) && (Buildins.function().notEquals(codeWrapper.param, null)))) {
                if (isNewUser) {
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("存在邀请码：")).append(Buildins.function().toString(codeWrapper.param)).append(Buildins.function().toString("，走绑定邀请人逻辑")).toString()));
                    inviterUserld = Buildins.function().listFind(addUserInfoLoginComponentCustomizeServiceMapper.getAnonymousStructure_97AD88138B346F766D8A34C39230ABB3(codeWrapper.param), (item) -> (Buildins.function().equals(item.invitationCodeRecord.code, codeWrapper.param))).invitationCodeRecord.userId; 
                    inviterResult = registerInviterInforCustomizeService.registerInviterInfor(resutUserInfo.param.userId, codeWrapper.param, inviterUserld); 
                    result.inviteCode = Buildins.function().mapGet(inviterResult, "code"); 
                    result.inviteMsg = Buildins.function().mapGet(inviterResult, "msg"); 

                } else {
                    result.inviteCode = "-8"; 
                    result.inviteMsg = "您已注册过小程序，邀请奖励仅对新用户生效。"; 

                } 

            } else {
                LCAP_LOGGER.info(Buildins.function().toString("邀请码判断不存在，无需绑定邀请人信息"));
            } 

        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用addUserInfoLoginComponent回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

    public void addUserInfoLoginComponentValidateDefaultValue(Object ext) throws Exception {
        try {
            Field code = ReflectionUtils.findField(ext.getClass(), "code");
            if (code != null) {
                ReflectionUtils.makeAccessible(code);
                if (ReflectionUtils.getField(code, ext) == null) {
                    ReflectionUtils.setField(code, ext, "-1");
                } 

            } 

        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set default value error", e);
            throw e; 
        } 
    } 

    public Map<String, Object> addUserInfoLoginComponentValidateRestDefaultValue(LCAPUser userInfo, String code) throws Exception {
        Map<String, Object> elements = new LinkedHashMap<>();
        try {
            elements.put("userInfo", userInfo);
            if (code == null) {
                code = "-1"; 
            } 

            elements.put("code", code);
        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set rest default value error", e);
            throw e; 
        } 
        return elements;
    } 

}
