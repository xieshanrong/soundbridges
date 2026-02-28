package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.WechatGetPhoneNumberVoStructure; 
import com.defaulttenant.soundbridges.domain.structure.WxLoginParamStructure; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.javalogic.GetTraIdService; 
import com.defaulttenant.soundbridges.javalogic.URLEncodeUtils; 
import com.defaulttenant.soundbridges.javalogic.WechatGetPhoneNumber; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.auth.model.WechatPhoneInfoDTO; 
import com.netease.lowcode.auth.model.WechatPhoneNumberDTO; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetLogicPhoneNumberOverriddenAuth_library_wechath5CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private WechatGetPhoneNumber wechatGetPhoneNumber;

    @Autowired
    private GetTraIdService getTraIdService;

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private URLEncodeUtils uRLEncodeUtils;

    public Object getLogicPhoneNumberOverriddenAuth_library_wechath5(String code) {
        String phone = "";
        LambdaParamWrapper<String> encryPhone = new LambdaParamWrapper<>("");
        WxLoginParamStructure res = new WxLoginParamStructure();
        String returnStr = "";
        LambdaParamWrapper<String> countryCode = new LambdaParamWrapper<>("");
        String randomKey = "";
        String BeforeEncryption = "";
        Object result = new Object();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("微信code进来了吗")).append(Buildins.function().toString(code)).toString()));
        returnStr = wechatGetPhoneNumber.wechatGetPhoneNumber(code); 
        phone = JacksonUtils.fromJson(returnStr, WechatGetPhoneNumberVoStructure.class).phoneNumber; 
        countryCode.param = JacksonUtils.fromJson(returnStr, WechatGetPhoneNumberVoStructure.class).countryCode; 
        if (Buildins.function().hasValue(phone)) {
            randomKey = getTraIdService.getTraId(); 
            BeforeEncryption = (phone + randomKey); 
            encryPhone.param = aesEncService.aesEnc(BeforeEncryption); 
            encryPhone.param = uRLEncodeUtils.encode(encryPhone.param); 
            result = (Buildins.function().newWithInitiation(new WechatPhoneNumberDTO(), _bean1 -> {
    _bean1.errcode = "0"; 
    _bean1.phone_info = Buildins.function().newWithInitiation(new WechatPhoneInfoDTO(), _bean2 -> {
    _bean2.countryCode = countryCode.param; 
    _bean2.purePhoneNumber = encryPhone.param; 
} ); 
    _bean1.errmsg = "success"; 
} )); 

        } else {
            result = (Buildins.function().newWithInitiation(new WechatPhoneNumberDTO(), _bean1 -> {
    _bean1.errcode = "-1"; 
    _bean1.errmsg = "无法获取手机号信息"; 
    _bean1.phone_info = Buildins.function().newWithInitiation(new WechatPhoneInfoDTO(), _bean2 -> {
    _bean2.countryCode = "86"; 
} ); 
} )); 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("前端逻辑addUser返回结果：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
