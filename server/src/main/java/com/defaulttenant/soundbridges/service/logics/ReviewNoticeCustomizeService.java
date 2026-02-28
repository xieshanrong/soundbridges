package com.defaulttenant.soundbridges.service.logics; 

import callRelated.controller.MessageApi; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.repository.ReviewNoticeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ReviewNoticeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private ReviewNoticeCustomizeServiceMapper reviewNoticeCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private MessageApi messageApi;

    public StandardReturnStructure reviewNotice(String userid) {
        List<String> userList = new ArrayList<>();
        String ph = "";
        String decPh = "";
        String eventAmount = "";
        String eventLink = "";
        List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> activityList = new ArrayList<>();
        ZonedDateTime nowTime = ZonedDateTime.now();
        StandardReturnStructure result = new StandardReturnStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("审核通知入参用户为：")).append(Buildins.function().toString(userid)).toString()));
        nowTime = Buildins.function().currDateTime("global"); 
        activityList = reviewNoticeCustomizeServiceMapper.getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(nowTime); 
        if ((Buildins.function().length(activityList).compareTo(0L) > 0)) {
            userList = reviewNoticeCustomizeServiceMapper.getSql1(userid); 
            if ((Buildins.function().length(userList).compareTo(0L) > 0)) {
                ph = Buildins.function().listHead(userList); 
                decPh = aesDecService.aesDec(ph); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("审核通知入参用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，下发手机号为：")).append(Buildins.function().toString(decPh)).toString()));
                if (Buildins.function().hasValue(decPh)) {
                    eventAmount = naslConfigurationComponent.getCustomConfig("eventAmount"); 
                    eventLink = naslConfigurationComponent.getCustomConfig("eventLink"); 
                    messageApi.sendBlankMessage(new StringBuilder().append(Buildins.function().toString("【中移互联】[中移无障碍]恭喜！您的“中移无障碍——让世界听懂你的声音”公益活动参与资格已通过核验～点击 ")).append(Buildins.function().toString(eventLink)).append(Buildins.function().toString(" 登录中移无障碍小程序，先完成“语音评估”，即可秒领 ")).append(Buildins.function().toString(eventAmount)).append(Buildins.function().toString(" 立减金，后续完成语料训练还能解锁更多福利～")).toString(), new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(), "middleNum", true);
                    result.code = "0"; 
                    result.msg = "成功"; 

                } else {
                    result.code = "1"; 
                    result.msg = "手机号解密失败！"; 

                } 

            } else {
                result.code = "1"; 
                result.msg = "该用户不存在！"; 

            } 

        } else {
            result.code = "1"; 
            result.msg = "活动未开始！"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("审核通知入参用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，最终返回为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

}
