package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.TokenParamStructure; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesTempTokenEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class RemoveTokenOverriddenLcap_authCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTempTokenCustomizeService getTempTokenCustomizeService;

    @Autowired
    private SoundBridgesTempTokenEntityService soundBridgesTempTokenEntityService;

    public Boolean removeTokenOverriddenLcap_auth() {
        SoundBridgesTempTokenEntity userParam = new SoundBridgesTempTokenEntity();
        TokenParamStructure resultToken = new TokenParamStructure();
        Boolean result = false;
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用removeToken，当前用户信息：")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser)).toString()));
        userParam.userId = GlobalContext.getSessionVariable().currentUser.userId; 
        userParam.userName = GlobalContext.getSessionVariable().currentUser.userName; 
        userParam.token = Buildins.function().mapGet(GlobalContext.getSessionVariable().httpRequest.cookies, naslConfigurationComponent.getCustomConfig("appCookieKey")).value; 

        resultToken = getTempTokenCustomizeService.getTempToken(userParam); 
        if ((Buildins.function().equals(resultToken.isValue, true))) {
            soundBridgesTempTokenEntityService.delete(resultToken.user.id);
        } else {
        } 

        HttpRequestHandler.clearCookie(naslConfigurationComponent.getCustomConfig("appCookieKey"));
        return result;
    } 

}
