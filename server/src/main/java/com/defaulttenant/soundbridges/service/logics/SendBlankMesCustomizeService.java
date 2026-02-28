package com.defaulttenant.soundbridges.service.logics; 

import callRelated.controller.MessageApi; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class SendBlankMesCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private MessageApi messageApi;

    public void sendBlankMes(String ph, String text) {
        List<String> list = new ArrayList<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("训练结果5g消息下发入参，手机号为：")).append(Buildins.function().toString(ph)).append(Buildins.function().toString("，文本为：")).append(Buildins.function().toString(text)).toString()));
        if (Buildins.function().contains(list, ph)) {
        } else {
            messageApi.sendBlankMessage(text, ph, "middleNum", true);
        } 

        return ;
    } 

}
