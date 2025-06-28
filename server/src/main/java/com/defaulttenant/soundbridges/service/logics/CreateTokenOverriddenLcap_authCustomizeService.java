package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.netease.lowcode.auth.util.encrypt.EncryptHandler; 
import java.time.ZonedDateTime; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.ResultTempTokenStructure; 
import java.util.Map; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import com.netease.lowcode.auth.util.http.NaslCookie; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.netease.lowcode.auth.util.encrypt.NaslJwtToken; 

@Service
public class CreateTokenOverriddenLcap_authCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private GetCreateTempTokenByAESCustomizeService getCreateTempTokenByAESCustomizeService;

    public Boolean createTokenOverriddenLcap_auth(LCAPUser lcapUser) {
        Map<String, String> paramMap = new HashMap<>();
        NaslJwtToken jwtToken = new NaslJwtToken();
        String token = "";
        NaslCookie naslCookie = new NaslCookie();
        SoundBridgesTempTokenEntity tempTokenParam = new SoundBridgesTempTokenEntity();
        String strByAes = "";
        String loginType = "";
        ResultTempTokenStructure resultTempToken = new ResultTempTokenStructure();
        ZonedDateTime expTime = ZonedDateTime.now();
        Boolean result = false;
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("调用createToken入参：")).append(CommonFunctionUtil.toString(lcapUser)).toString()));
        CommonFunctionUtil.mapPut(paramMap, "UserId", lcapUser.userId);
        CommonFunctionUtil.mapPut(paramMap, "UserName", lcapUser.userName);
        jwtToken.paramMap = paramMap; 
        jwtToken.expireTime = CommonFunctionUtil.fromString(naslConfigurationComponent.getCustomConfig("expTime"), Long.class); 

        token = EncryptHandler.createJwtToken(jwtToken, naslConfigurationComponent.getCustomConfig("platformKey")); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("创建JwtToken:")).append(CommonFunctionUtil.toString(token)).toString()));
        strByAes = aesEncService.aesEnc((lcapUser.userId + lcapUser.userName)); 
        loginType = CommonFunctionUtil.mapGet(lcapUser.extensionInfos, "loginType"); 
        expTime = CommonFunctionUtil.alterDateTime(CommonFunctionUtil.currDateTime("global"), "Increase", 30L, "day"); 
        tempTokenParam.expTime = expTime; 
        tempTokenParam.loginType = loginType; 
        tempTokenParam.token = token; 
        tempTokenParam.userId = lcapUser.userId; 
        tempTokenParam.userName = lcapUser.userName; 

        resultTempToken = getCreateTempTokenByAESCustomizeService.getCreateTempTokenByAES(tempTokenParam, strByAes); 
        if ((CommonFunctionUtil.equals(resultTempToken.code, 0L))) {
            naslCookie.cookiePath = "/"; 
            naslCookie.httpOnly = true; 
            naslCookie.secure = false; 
            naslCookie.value = token; 
            naslCookie.name = naslConfigurationComponent.getCustomConfig("appCookieKey"); 
            naslCookie.maxAge = CommonFunctionUtil.fromString(naslConfigurationComponent.getCustomConfig("expTime"), Long.class); 

            HttpRequestHandler.addCookie(naslCookie);
            result = true; 
        } else {
            LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("创建失败：")).append(CommonFunctionUtil.toString(resultTempToken.msg)).toString()));
            result = false; 
        } 

        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("创建token回参：")).append(CommonFunctionUtil.toString(result)).toString()));
        return result;
    } 

}
