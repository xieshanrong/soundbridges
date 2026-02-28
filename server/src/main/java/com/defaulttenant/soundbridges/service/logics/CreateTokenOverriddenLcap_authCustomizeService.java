package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.ResultTempTokenStructure; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import com.netease.lowcode.auth.util.encrypt.EncryptHandler; 
import com.netease.lowcode.auth.util.encrypt.NaslJwtToken; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import com.netease.lowcode.auth.util.http.NaslCookie; 
import java.time.ZonedDateTime; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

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
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createToken入参：")).append(Buildins.function().toString(lcapUser)).toString()));
        Buildins.function().mapPut(paramMap, "UserId", lcapUser.userId);
        Buildins.function().mapPut(paramMap, "UserName", lcapUser.userName);
        jwtToken.paramMap = paramMap; 
        jwtToken.expireTime = Buildins.function().fromString(naslConfigurationComponent.getCustomConfig("expTime"), Long.class); 

        token = EncryptHandler.createJwtToken(jwtToken, naslConfigurationComponent.getCustomConfig("platformKey")); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建JwtToken:")).append(Buildins.function().toString(token)).toString()));
        strByAes = aesEncService.aesEnc((lcapUser.userId + lcapUser.userName)); 
        loginType = Buildins.function().mapGet(lcapUser.extensionInfos, "loginType"); 
        expTime = Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Increase", 29L, "day"); 
        tempTokenParam.expTime = expTime; 
        tempTokenParam.loginType = loginType; 
        tempTokenParam.token = token; 
        tempTokenParam.userId = lcapUser.userId; 
        tempTokenParam.userName = lcapUser.userName; 

        resultTempToken = getCreateTempTokenByAESCustomizeService.getCreateTempTokenByAES(tempTokenParam, strByAes); 
        if ((Buildins.function().equals(resultTempToken.code, 0L))) {
            naslCookie.cookiePath = "/"; 
            naslCookie.httpOnly = true; 
            naslCookie.secure = false; 
            naslCookie.value = token; 
            naslCookie.name = naslConfigurationComponent.getCustomConfig("appCookieKey"); 
            naslCookie.maxAge = Buildins.function().fromString(naslConfigurationComponent.getCustomConfig("expTime"), Long.class); 

            HttpRequestHandler.addCookie(naslCookie);
            result = true; 
        } else {
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建失败：")).append(Buildins.function().toString(resultTempToken.msg)).toString()));
            result = false; 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("创建token回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
