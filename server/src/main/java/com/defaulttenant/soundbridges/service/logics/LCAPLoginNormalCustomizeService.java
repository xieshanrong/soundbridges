package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.context.UserContext; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.LCAPLoginResponseStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.LCAPLoginNormalCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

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
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> searchUsers = new ArrayList<>();
        LCAPUser loginUser = new LCAPUser();
        com.netease.lowcode.auth.domain.LCAPUser sessionUser = new com.netease.lowcode.auth.domain.LCAPUser();
        LCAPLoginResponseStructure result = new LCAPLoginResponseStructure();
        if (Buildins.function().hasValue(userName, passWord)) {
            searchUsers = lCAPLoginNormalCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userName); 
            if (Buildins.function().hasValue(searchUsers)) {
                loginUser = Buildins.function().listHead(searchUsers).lCAPUser; 
                if ((Buildins.function().equals(loginUser.status, UserStatusEnumEnum.FIELD_Normal))) {
                    if (UserContext.validatePassword(passWord, loginUser.password)) {
                        loginUser.updatedTime = Buildins.function().currDateTime(); 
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
