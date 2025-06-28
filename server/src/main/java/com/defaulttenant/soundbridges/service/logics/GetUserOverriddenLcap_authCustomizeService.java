package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import com.netease.lowcode.auth.util.http.HttpRequestHandler; 
import com.netease.lowcode.auth.util.encrypt.EncryptHandler; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Map; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import com.netease.lowcode.auth.util.http.NaslCookie; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.GetUserOverriddenLcap_authCustomizeServiceMapper; 
import com.netease.lowcode.auth.util.encrypt.NaslJwtToken; 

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
        AnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625 userRoleMapping = new AnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625();
        String userId = "";
        LCAPUser result = new LCAPUser();
        naslCookie = HttpRequestHandler.getCookie(naslConfigurationComponent.getCustomConfig("appCookieKey")); 
        if ((CommonFunctionUtil.equals(naslCookie, null))) {
            return result;
        } else {
        } 

        token = EncryptHandler.parseJwtToken(naslCookie.value, naslConfigurationComponent.getCustomConfig("platformKey")); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("token是什么：")).append(CommonFunctionUtil.toString(token)).toString()));
        userId = CommonFunctionUtil.mapGet(token.paramMap, "UserId"); 
        userRoleMapping = CommonFunctionUtil.listHead(CommonFunctionUtil.listTransform(getUserOverriddenLcap_authCustomizeServiceMapper.getAnonymousStructure_DB888B8BD7DBFF31665BCA5E50FB8625(userId), (item) -> item)); 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("用户信息是什么：")).append(CommonFunctionUtil.toString(userRoleMapping)).toString()));
        CommonFunctionUtil.mapPut(extensionInfosMap, "RoleName", CommonFunctionUtil.toString(userRoleMapping.lCAPRole.name));
        CommonFunctionUtil.mapPut(extensionInfosMap, "RoleId", CommonFunctionUtil.toString(userRoleMapping.lCAPUserRoleMapping.roleId));
        CommonFunctionUtil.mapPut(extensionInfosMap, "Phone", CommonFunctionUtil.toString(userRoleMapping.lCAPUser.phone));
        CommonFunctionUtil.mapPut(extensionInfosMap, "DisplayName", CommonFunctionUtil.toString(userRoleMapping.lCAPUser.displayName));
        result.userName = CommonFunctionUtil.mapGet(token.paramMap, "UserName"); 
        result.extensionInfos = extensionInfosMap; 
        result.userId = userId; 

        return result;
    } 

}
