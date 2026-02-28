package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SmsVerificationEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.VerifyStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.javalogic.AesDecFrontService; 
import com.defaulttenant.soundbridges.repository.VerifyCodeLatestCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SmsVerificationEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class VerifyCodeLatestCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesDecFrontService aesDecFrontService;

    @Autowired
    private VerifyCodeLatestCustomizeServiceMapper verifyCodeLatestCustomizeServiceMapper;

    @Autowired
    private SmsVerificationEntityService smsVerificationEntityService;

    public StandardReturnStructure verifyCodeLatest(String code, String type) {
        String dec = "";
        String userid = "";
        List<SmsVerificationEntity> list = new ArrayList<>();
        SmsVerificationEntity head = new SmsVerificationEntity();
        ZonedDateTime now = ZonedDateTime.now();
        StandardReturnStructure result = new StandardReturnStructure();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        now = Buildins.function().currDateTime("global"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("验证验证码，用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，验证码为：")).append(Buildins.function().toString(code)).toString()));
        if (Buildins.function().hasValue(code)) {
            dec = aesDecFrontService.aesDecFront(code); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("验证验证码，用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，验证码为：")).append(Buildins.function().toString(code)).append(Buildins.function().toString(",解密为：")).append(Buildins.function().toString(dec)).toString()));
            if (Buildins.function().hasValue(dec)) {
                list = Buildins.function().listTransform(verifyCodeLatestCustomizeServiceMapper.getAnonymousStructure_EDC539E60D8D63E067FE428947E2C700(type, userid), (item) -> item.smsVerification); 
                if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                    head = Buildins.function().listHead(list); 
                    if ((Buildins.function().equals(dec, head.code))) {
                        if ((now.compareTo(head.expireTime) < 0)) {
                            head.status = VerifyStatusEnum.FIELD_1; 
                            result.code = "0"; 
                            result.msg = "验证成功"; 

                        } else {
                            head.status = VerifyStatusEnum.FIELD_2; 
                            result.code = "1"; 
                            result.msg = "验证码已失效！"; 

                        } 

                        head.verifiedTime = now; 
                        smsVerificationEntityService.update(head, Arrays.asList("id", "status", "verifiedTime"));
                    } else {
                        result.code = "1"; 
                        result.msg = "验证码不正确"; 

                    } 

                } else {
                    result.code = "1"; 
                    result.msg = "验证码不正确"; 

                } 

            } else {
                result.code = "1"; 
                result.msg = "验证码错误"; 

            } 

        } else {
            result.code = "1"; 
            result.msg = "验证码不能未空"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("验证验证码，用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，验证码为：")).append(Buildins.function().toString(code)).append(Buildins.function().toString("，响应为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
