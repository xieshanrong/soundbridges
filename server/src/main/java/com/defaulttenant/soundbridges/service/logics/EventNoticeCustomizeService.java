package com.defaulttenant.soundbridges.service.logics; 

import callRelated.controller.MessageApi; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9F6A75E11A5AB0051603FB98AACC3C16; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862; 
import com.defaulttenant.soundbridges.javalogic.AesDecService; 
import com.defaulttenant.soundbridges.repository.EventNoticeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class EventNoticeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private EventNoticeCustomizeServiceMapper eventNoticeCustomizeServiceMapper;

    @Autowired
    private AesDecService aesDecService;

    @Autowired
    private MessageApi messageApi;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public void eventNotice(String content, String type) {
        List<AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862> list = new ArrayList<>();
        String ph = "";
        String decPh = "";
        List<AnonymousStructure_9F6A75E11A5AB0051603FB98AACC3C16> newList = new ArrayList<>();
        String eventAmount = "";
        String eventLink = "";
{
            String _it0 = type;
            if (Buildins.function().equals(_it0, "Recruitment")) {
                list = eventNoticeCustomizeServiceMapper.getAnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862(); 
                for (Long index = 0L; index < list.size(); index++) {
                    AnonymousStructure_C109EB6F74658FE25B3D2C380AE4C862 item = list.get(index.intValue());
                    ph = item.soundNotificationPersonnelList.contactNumber; 
                    decPh = aesDecService.aesDec(ph); 
                    if (Buildins.function().hasValue(decPh)) {
                        messageApi.sendBlankMessage(new StringBuilder().append(Buildins.function().toString("【中移互联】[中移无障碍]")).append(Buildins.function().toString(content)).toString(), new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(), "middleNum", true);
                    } else {
                    } 

                } 

            } else if (Buildins.function().equals(_it0, "Review")) {
                newList = Buildins.function().listTransform(eventNoticeCustomizeServiceMapper.getAnonymousStructure_B9BD1A51D11860B289D8932B81D1BF50(), (item) -> item.userEnrollment); 
                for (Long index = 0L; index < newList.size(); index++) {
                    AnonymousStructure_9F6A75E11A5AB0051603FB98AACC3C16 item = newList.get(index.intValue());
                    ph = item.userPhone; 
                    decPh = aesDecService.aesDec(ph); 
                    if (Buildins.function().hasValue(decPh)) {
                        eventAmount = naslConfigurationComponent.getCustomConfig("eventAmount"); 
                        eventLink = naslConfigurationComponent.getCustomConfig("eventLink"); 
                        messageApi.sendBlankMessage(new StringBuilder().append(Buildins.function().toString("【中移互联】[中移无障碍]恭喜！您的“中移无障碍——让世界听懂你的声音”公益活动参与资格已通过核验～点击 ")).append(Buildins.function().toString(eventLink)).append(Buildins.function().toString(" 登录中移无障碍小程序，先完成“语音评估”，即可秒领 ")).append(Buildins.function().toString(eventAmount)).append(Buildins.function().toString(" 立减金，后续完成语料训练还能解锁更多福利～")).toString(), new StringBuilder().append(Buildins.function().toString("86")).append(Buildins.function().toString(decPh)).toString(), "middleNum", true);
                    } else {
                    } 

                } 

            } else {
            } 

        } 
        return ;
    } 

}
