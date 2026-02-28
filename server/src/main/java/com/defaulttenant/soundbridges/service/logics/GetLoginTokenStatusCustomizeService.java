package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.TokenStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.LoginTokenResultStructure; 
import com.defaulttenant.soundbridges.repository.GetLoginTokenStatusCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetLoginTokenStatusCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetLoginTokenStatusCustomizeServiceMapper getLoginTokenStatusCustomizeServiceMapper;

    public LoginTokenResultStructure getLoginTokenStatus(String userId) {
        Long soundBridgesTempTokenSum = 0L;
        ZonedDateTime currDateTime = ZonedDateTime.now();
        LoginTokenResultStructure loginTokenResult = new LoginTokenResultStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("addUserInfoLoginComponent--userId：")).append(Buildins.function().toString(userId)).toString()));
        if (Buildins.function().hasValue(userId)) {
        } else {
            loginTokenResult.resultCode = "-1"; 
            loginTokenResult.resultMsg = "用户id不能为空"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("addUserInfoLoginComponent--userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",currentUser:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
            currDateTime = Buildins.function().currDateTime("global"); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("addUserInfoLoginComponent--userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",currDateTime:")).append(Buildins.function().toString(currDateTime)).toString()));
            soundBridgesTempTokenSum = Buildins.function().length(getLoginTokenStatusCustomizeServiceMapper.getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(currDateTime, userId)); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("addUserInfoLoginComponent--userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",soundBridgesTempTokenSum:")).append(Buildins.function().toString(soundBridgesTempTokenSum)).toString()));
            if ((soundBridgesTempTokenSum.compareTo(0L) > 0)) {
                loginTokenResult.resultCode = "0"; 
                loginTokenResult.resultMsg = "获取成功"; 
                loginTokenResult.tokenStatus = TokenStatusEnum.FIELD_1; 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("addUserInfoLoginComponent--userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",loginTokenResult：")).append(Buildins.function().toString(loginTokenResult)).append(Buildins.function().toString(",Token is valid------")).toString()));
            } else {
                loginTokenResult.resultCode = "0"; 
                loginTokenResult.resultMsg = "获取成功"; 
                loginTokenResult.tokenStatus = TokenStatusEnum.FIELD_0; 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("addUserInfoLoginComponent--userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString(",loginTokenResult：")).append(Buildins.function().toString(loginTokenResult)).append(Buildins.function().toString(",Token invalid------")).toString()));
            } 

        } else {
            loginTokenResult.resultCode = "-2"; 
            loginTokenResult.resultMsg = "用户id与当前用户id不一致，请核实"; 

        } 

        return loginTokenResult;
    } 

}
