package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.defaulttenant.soundbridges.repository.LCAPLoginNormalCustomizeServiceMapper; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Arrays; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.context.UserContext; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.LCAPLoginResponseStructure; 

@Service
public class LCAPLoginNormalCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoginNormalCustomizeServiceMapper lCAPLoginNormalCustomizeServiceMapper;

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private CreateTokenOverriddenLcap_authCustomizeService createTokenOverriddenLcap_authCustomizeService;

    public LCAPLoginResponseStructure lCAPLoginNormal(String userName, String passWord) {
        List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> searchUsers = new ArrayList<>();
        LCAPUser loginUser = new LCAPUser();
        com.netease.lowcode.auth.domain.LCAPUser sessionUser = new com.netease.lowcode.auth.domain.LCAPUser();
        LCAPLoginResponseStructure result = new LCAPLoginResponseStructure();
        if (CommonFunctionUtil.hasValue(userName, passWord)) {
            searchUsers = lCAPLoginNormalCustomizeServiceMapper.getAnonymousStructure_47C167E7217746A55100F50A57F637C0(userName); 
            if (CommonFunctionUtil.hasValue(searchUsers)) {
                loginUser = CommonFunctionUtil.listHead(searchUsers).lCAPUser; 
                if ((CommonFunctionUtil.equals(loginUser.status, UserStatusEnumEnum.FIELD_Normal))) {
                    if (UserContext.validatePassword(passWord, loginUser.password)) {
                        loginUser.updatedTime = CommonFunctionUtil.currDateTime(); 
                        lCAPUserService.update(loginUser, Arrays.asList("id", "updatedTime"));
                        sessionUser.userId = loginUser.userId; 
                        sessionUser.userName = loginUser.userName; 

                        createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth(sessionUser);
                        result.code = 200L; 
                        result.msg = "登录成功"; 

                    } else {
                        result.code = 403L; 
                        result.msg = "账号或密码错误"; 

                    } 

                } else {
                    result.code = 403L; 
                    result.msg = "用户已被禁用"; 

                } 

            } else {
                result.code = 403L; 
                result.msg = "账号或密码错误"; 

            } 

        } else {
            result.code = 400L; 
            result.msg = "账号或密码为空"; 

        } 

        return result;
    } 

}
