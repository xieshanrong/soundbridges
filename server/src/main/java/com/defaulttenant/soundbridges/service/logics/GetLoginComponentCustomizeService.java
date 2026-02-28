package com.defaulttenant.soundbridges.service.logics; 

import com.baogu.login.guardiantreasurelogin.api.checkTokenApi; 
import com.baogu.login.guardiantreasurelogin.model.RequestParam; 
import com.baogu.login.guardiantreasurelogin.model.vo.LoginComponentVo; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.ResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.LogicCallUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.util.HashMap; 
import java.util.LinkedHashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 
import org.springframework.util.ReflectionUtils; 

@Service
public class GetLoginComponentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private checkTokenApi checkTokenApi;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private HandleTwoNumCustomizeService handleTwoNumCustomizeService;

    @Autowired
    private AddUserInfoLoginComponentCustomizeService addUserInfoLoginComponentCustomizeService;

    public ResultStructure getLoginComponent(String token, String loginId, String code) {
        if (code == null) {
            code = "-1"; 
        } 

        RequestParam params = new RequestParam();
        LoginComponentVo result = new LoginComponentVo();
        LCAPUser dbUserInfo = new LCAPUser();
        com.netease.lowcode.auth.domain.LCAPUser lcapUser = new com.netease.lowcode.auth.domain.LCAPUser();
        Boolean resultoken = false;
        Long loginResult = 0L;
        String phone = "";
        Map<String, String> extensionInfosMap = new HashMap<>();
        LoginComponentVo loginComponentResult = new LoginComponentVo();
        String bname = "";
        LCAPUser userInfoParam = new LCAPUser();
        WxLoginParamStructure wxParam = new WxLoginParamStructure();
        ResultStructure res = new ResultStructure();
        if (Buildins.function().hasValue(loginId)) {
        } else {
            loginId = "1"; 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("登录组件调用getLoginComponentUat入参：")).append(Buildins.function().toString(token)).append(Buildins.function().toString(",loginId是什么：")).append(Buildins.function().toString(loginId)).toString()));
        result = checkTokenApi.loginComponentTokenValidate(naslConfigurationComponent.getCustomConfig("bnameH5"), token); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getLoginComponent返回result：")).append(Buildins.function().toString(result)).toString()));
        if ((Buildins.function().equals(LogicCallUtils.fromDependenceType(result.code, Long.class), 0L))) {
            userInfoParam.phone = result.data.msisdn; 
            handleTwoNumCustomizeService.handleTwoNum(result.data.msisdn);
            wxParam = addUserInfoLoginComponentCustomizeService.addUserInfoLoginComponent(userInfoParam, code); 
            res.code = 0L; 
            res.msg = "登录成功"; 
            res.phone = result.data.msisdn; 
            res.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 
            res.loginId = loginId; 
            res.wxParam = wxParam; 

        } else {
            res.code = 1L; 
            res.msg = "校验token失败！"; 
            res.loginType = naslConfigurationComponent.getCustomConfig("loginComponent"); 
            res.loginId = loginId; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getLoginComponent1回参：")).append(Buildins.function().toString(res)).toString()));
        return res;
    } 

    public void getLoginComponentValidateDefaultValue(Object ext) throws Exception {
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

    public Map<String, Object> getLoginComponentValidateRestDefaultValue(String token, String loginId, String code) throws Exception {
        Map<String, Object> elements = new LinkedHashMap<>();
        try {
            elements.put("token", token);
            elements.put("loginId", loginId);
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
