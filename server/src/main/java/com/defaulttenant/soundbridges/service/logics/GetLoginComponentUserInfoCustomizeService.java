package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.netease.lowcode.permission.LCAPPermissionService; 
import com.example.lcbIpUtil.model.VO.IpModel; 
import com.baogu.login.guardiantreasurelogin.api.checkTokenApi; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Map; 
import com.baogu.login.guardiantreasurelogin.model.RequestParam; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.example.lcbIpUtil.api.LoginInfoUtil; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesLoginlogEntityService; 
import com.baogu.login.guardiantreasurelogin.model.vo.ResultVO; 
import com.baogu.login.guardiantreasurelogin.model.vo.LoginComponentVo; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.LoginStatusEnumEnum; 

@Service
public class GetLoginComponentUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private checkTokenApi checkTokenApi;

    @Autowired
    private LoginInfoUtil loginInfoUtil;

    @Autowired
    private IsExistsUserInfoCustomizeService isExistsUserInfoCustomizeService;

    @Autowired
    private CreateTokenOverriddenLcap_authCustomizeService createTokenOverriddenLcap_authCustomizeService;

    @Autowired
    private SoundBridgesLoginlogEntityService soundBridgesLoginlogEntityService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetLoginInfoRoleCustomizeService getLoginInfoRoleCustomizeService;

    public ResultStructure getLoginComponentUserInfo(String sso_token) {
        RequestParam params = new RequestParam();
        LambdaParamWrapper<ResultVO> result = new LambdaParamWrapper<>(new ResultVO());
        LambdaParamWrapper<LCAPUser> dbUserInfo = new LambdaParamWrapper<>(new LCAPUser());
        com.netease.lowcode.auth.domain.LCAPUser lcapUser = new com.netease.lowcode.auth.domain.LCAPUser();
        Boolean resultoken = false;
        Long loginResult = 0L;
        String phone = "";
        Map<String, String> extensionInfosMap = new HashMap<>();
        LoginComponentVo loginComponentResult = new LoginComponentVo();
        LambdaParamWrapper<IpModel> ipInfo = new LambdaParamWrapper<>(new IpModel());
        ResultStructure res = new ResultStructure();
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("登录组件调用getLoginComponentUserInfo入参：")).append(CommonFunctionUtil.toString(sso_token)).toString()));
        params.ssoToken = sso_token; 

        result.param = checkTokenApi.SgTokenValidateGuardian(params); 
        ipInfo.param = loginInfoUtil.ipModel(); 
        if ((CommonFunctionUtil.equals(result.param.result, "1000"))) {
            dbUserInfo.param = isExistsUserInfoCustomizeService.isExistsUserInfo(result.param.mobile); 
            LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("是否存在用户")).append(CommonFunctionUtil.toString(dbUserInfo.param)).toString()));
            if ((CommonFunctionUtil.notEquals(dbUserInfo.param, null))) {
                LCAPPermissionService.getUserResources(dbUserInfo.param.userId);
                CommonFunctionUtil.mapPut(extensionInfosMap, "loginType", "pc");
                lcapUser.extensionInfos = extensionInfosMap; 
                lcapUser.userId = dbUserInfo.param.userId; 
                lcapUser.userName = dbUserInfo.param.userName; 

                resultoken = createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(lcapUser); 
                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("返回token:")).append(CommonFunctionUtil.toString(resultoken)).toString()));
                soundBridgesLoginlogEntityService.create(CommonFunctionUtil.newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginIp = ipInfo.param.ip; 
    _bean1.loginAddress = (ipInfo.param.subdivision + (" " + ipInfo.param.city)); 
    _bean1.loginTime = CommonFunctionUtil.currDateTime("global"); 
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
                res.phone = result.param.mobile; 

            } else {
                res.code = 1L; 
                res.msg = "账号被禁用或非有效手机号！请重新登录"; 
                res.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 

                soundBridgesLoginlogEntityService.create(CommonFunctionUtil.newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginTime = CommonFunctionUtil.currDateTime("global"); 
    _bean1.loginIp = ipInfo.param.ip; 
    _bean1.loginAddress = (ipInfo.param.subdivision + (" " + ipInfo.param.city)); 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_2; 
    _bean1.loginPhone = result.param.mobile; 
} ));
            } 

        } else {
            soundBridgesLoginlogEntityService.create(CommonFunctionUtil.newWithInitiation(new SoundBridgesLoginlogEntity(), _bean1 -> {
    _bean1.loginTime = CommonFunctionUtil.currDateTime("global"); 
    _bean1.loginAddress = (ipInfo.param.subdivision + (" " + ipInfo.param.city)); 
    _bean1.loginIp = ipInfo.param.ip; 
    _bean1.loginStatus = LoginStatusEnumEnum.FIELD_1; 
} ));
            res.code = 1L; 
            res.msg = "校验token失败！"; 
            res.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 

        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用getLoginComponentUserInfo回参：")).append(CommonFunctionUtil.toString(res)).toString()));
        return res;
    } 

}
