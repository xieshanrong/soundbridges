package com.defaulttenant.soundbridges.service.logics; 

import com.baogu.login.guardiantreasurelogin.api.checkTokenApi; 
import com.baogu.login.guardiantreasurelogin.model.RequestParam; 
import com.baogu.login.guardiantreasurelogin.model.vo.LoginComponentVo; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.LoginStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesLoginlogEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.permission.LCAPPermissionService; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetLoginComponentUserInfoByH5CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private checkTokenApi checkTokenApi;

    @Autowired
    private IsExistsUserInfoCustomizeService isExistsUserInfoCustomizeService;

    @Autowired
    private CreateTokenOverriddenLcap_authCustomizeService createTokenOverriddenLcap_authCustomizeService;

    @Autowired
    private SoundBridgesLoginlogEntityService soundBridgesLoginlogEntityService;

    @Autowired
    private GetLoginInfoRoleCustomizeService getLoginInfoRoleCustomizeService;

    public ResultStructure getLoginComponentUserInfoByH5(String token) {
        RequestParam params = new RequestParam();
        LambdaParamWrapper<LoginComponentVo> result = new LambdaParamWrapper<>(new LoginComponentVo());
        LambdaParamWrapper<LCAPUser> dbUserInfo = new LambdaParamWrapper<>(new LCAPUser());
        com.netease.lowcode.auth.domain.LCAPUser lcapUser = new com.netease.lowcode.auth.domain.LCAPUser();
        Boolean resultoken = false;
        Long loginResult = 0L;
        String phone = "";
        Map<String, String> extensionInfosMap = new HashMap<>();
        LoginComponentVo loginComponentResult = new LoginComponentVo();
        String bname = "";
        ResultStructure res = new ResultStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("登录组件调用getLoginComponentUserInfoByH5入参：")).append(Buildins.function().toString(token)).toString()));
        bname = naslConfigurationComponent.getCustomConfig("bnameH5"); 
        result.param = checkTokenApi.loginComponentTokenValidate(bname, token); 
        if ((Buildins.function().equals(LogicCallUtils.fromDependenceType(result.param.code, Long.class), 0L))) {
            dbUserInfo.param = isExistsUserInfoCustomizeService.isExistsUserInfo(result.param.data.msisdn); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("是否存在用户")).append(Buildins.function().toString(dbUserInfo.param)).toString()));
            if ((Buildins.function().notEquals(dbUserInfo.param, null))) {
                LCAPPermissionService.getUserResources(dbUserInfo.param.userId);
                Buildins.function().mapPut(extensionInfosMap, "loginType", "h5");
                lcapUser.extensionInfos = extensionInfosMap; 
                lcapUser.userId = dbUserInfo.param.userId; 
                lcapUser.userName = dbUserInfo.param.userName; 

                resultoken = createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(lcapUser); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("返回token:")).append(Buildins.function().toString(resultoken)).toString()));
                soundBridgesLoginlogEntityService.create(Buildins.function().newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginTime = Buildins.function().currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_1; 
    _bean1.displayName = dbUserInfo.param.displayName; 
    _bean1.userId = dbUserInfo.param.userId; 
    _bean1.userName = dbUserInfo.param.userName; 
    _bean1.loginPhone = dbUserInfo.param.phone; 
} ));
                res.code = 0L; 
                res.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 
                res.msg = "登录成功"; 
                res.userId = dbUserInfo.param.userId; 
                res.userAccout = dbUserInfo.param.userName; 
                res.userName = dbUserInfo.param.displayName; 
                res.roleId = getLoginInfoRoleCustomizeService.getLoginInfoRole(dbUserInfo.param.userId); 
                res.phone = result.param.data.msisdn; 

            } else {
                res.code = 1L; 
                res.msg = "账号被禁用或非有效手机号！请重新登录"; 
                res.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 

                soundBridgesLoginlogEntityService.create(Buildins.function().newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginTime = Buildins.function().currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_2; 
    _bean1.loginPhone = result.param.data.msisdn; 
} ));
            } 

        } else {
            soundBridgesLoginlogEntityService.create(Buildins.function().newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginTime = Buildins.function().currDateTime("global"); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_1; 
} ));
            res.code = 1L; 
            res.msg = "校验token失败！"; 
            res.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getLoginComponentUserInfoByH5回参：")).append(Buildins.function().toString(res)).toString()));
        return res;
    } 

}
