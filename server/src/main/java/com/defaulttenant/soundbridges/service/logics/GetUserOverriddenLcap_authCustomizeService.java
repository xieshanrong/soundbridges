package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E6F8194367DD26A5E795A7144D117BE2; 
import com.defaulttenant.soundbridges.repository.GetUserOverriddenLcap_authCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import com.netease.lowcode.auth.util.encrypt.EncryptHandler; 
import com.netease.lowcode.auth.util.encrypt.NaslJwtToken; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import com.netease.lowcode.auth.util.http.NaslCookie; 
import java.util.HashMap; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserOverriddenLcap_authCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetUserOverriddenLcap_authCustomizeServiceMapper getUserOverriddenLcap_authCustomizeServiceMapper;

    public LCAPUser getUserOverriddenLcap_auth() {
        NaslCookie naslCookie = new NaslCookie();
        NaslJwtToken token = new NaslJwtToken();
        Map<String, String> extensionInfosMap = new HashMap<>();
        AnonymousStructure_E6F8194367DD26A5E795A7144D117BE2 userRoleMapping = new AnonymousStructure_E6F8194367DD26A5E795A7144D117BE2();
        String userId = "";
        LCAPUser result = new LCAPUser();
        naslCookie = HttpRequestHandler.getCookie(naslConfigurationComponent.getCustomConfig("appCookieKey")); 
        if ((Buildins.function().equals(naslCookie, null))) {
            return result;
        } else {
        } 

        token = EncryptHandler.parseJwtToken(naslCookie.value, naslConfigurationComponent.getCustomConfig("platformKey")); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("token是什么：")).append(Buildins.function().toString(token)).toString()));
        userId = Buildins.function().mapGet(token.paramMap, "UserId"); 
        userRoleMapping = Buildins.function().listHead(Buildins.function().listTransform(getUserOverriddenLcap_authCustomizeServiceMapper.getAnonymousStructure_E6F8194367DD26A5E795A7144D117BE2(userId), (item) -> item)); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("用户信息是什么：")).append(Buildins.function().toString(userRoleMapping)).toString()));
        if (Buildins.function().hasValue(userRoleMapping.lCAPUser, userRoleMapping.lCAPUserRoleMapping, userRoleMapping.lCAPRole)) {
            LCAP_LOGGER.info(Buildins.function().toString("进入这里了吗1？"));
            Buildins.function().mapPut(extensionInfosMap, "RoleName", Buildins.function().toString(userRoleMapping.lCAPRole.name));
            Buildins.function().mapPut(extensionInfosMap, "RoleId", Buildins.function().toString(userRoleMapping.lCAPUserRoleMapping.roleId));
            Buildins.function().mapPut(extensionInfosMap, "Phone", Buildins.function().toString(userRoleMapping.lCAPUser.phone));
            Buildins.function().mapPut(extensionInfosMap, "DisplayName", Buildins.function().toString(userRoleMapping.lCAPUser.displayName));
            Buildins.function().mapPut(extensionInfosMap, "DensePhone", Buildins.function().toString(userRoleMapping.lCAPUser.densePhone));
            result.userName = Buildins.function().mapGet(token.paramMap, "UserName"); 
            result.extensionInfos = extensionInfosMap; 
            result.userId = userId; 

        } else {
            LCAP_LOGGER.info(Buildins.function().toString("没有进入这里？"));
        } 

        return result;
    } 

}
