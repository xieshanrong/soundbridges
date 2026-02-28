package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.UserInfoResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.UserInfoStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.javalogic.AesEncFrontRervice; 
import com.defaulttenant.soundbridges.repository.GetCurrentUserInfoCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCurrentUserInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCurrentUserInfoCustomizeServiceMapper getCurrentUserInfoCustomizeServiceMapper;

    @Autowired
    private AesEncFrontRervice aesEncFrontRervice;

    @Autowired
    private AesDecService aesDecService;

    public UserInfoResultStructure getCurrentUserInfo(String userId) {
        LambdaParamWrapper<String> userIdWrapper = new LambdaParamWrapper<>(userId);
        List<LCAPUser> userResultList = new ArrayList<>();
        LambdaParamWrapper<LCAPUser> userInfo = new LambdaParamWrapper<>(new LCAPUser());
        LambdaParamWrapper<String> userPhone = new LambdaParamWrapper<>("");
        UserInfoResultStructure result = new UserInfoResultStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getCurrentUserInfo---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userIdWrapper.param)).toString()));
        if ((Buildins.function().equals(userIdWrapper.param, GlobalContext.getSessionVariable().currentUser.userId))) {
            userResultList = Buildins.function().listTransform(getCurrentUserInfoCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userIdWrapper.param), (item) -> item.lCAPUser); 
            if ((Buildins.function().length(userResultList).compareTo(0L) > 0)) {
                userInfo.param = Buildins.function().listHead(userResultList); 
                userPhone.param = aesEncFrontRervice.aesEncFront(aesDecService.aesDec(userInfo.param.phone)); 
                result.code = "0"; 
                result.msg = "成功"; 
                result.userData = Buildins.function().newWithInitiation(new UserInfoStructure(), _bean1 -> {
    _bean1.userId = userIdWrapper.param; 
    _bean1.userPhone = userPhone.param; 
    _bean1.userProfPicture = userInfo.param.proPictureUrl; 
} ); 

            } else {
                result.code = "1"; 
                result.msg = "用户数据为空"; 

            } 

        } else {
            result.code = "1"; 
            result.msg = "用户校验异常，非法请求！"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("updateUserInfoByType回参---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result:")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
