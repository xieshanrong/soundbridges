package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundNotificationPersonnelListEntity; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.service.entities.SoundNotificationPersonnelListEntityService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ImportHandleCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private SoundNotificationPersonnelListEntityService soundNotificationPersonnelListEntityService;

    public String importHandle(List<String> param1) {
        SoundNotificationPersonnelListEntity pers = new SoundNotificationPersonnelListEntity();
        List<SoundNotificationPersonnelListEntity> list = new ArrayList<>();
        String result = "";
        for (Long index = 0L; index < param1.size(); index++) {
            String item = param1.get(index.intValue());
            pers = JacksonUtils.fromJson(item, SoundNotificationPersonnelListEntity.class); 
            pers.contactNumber = aesEncService.aesEnc(pers.contactNumber); 
            Buildins.function().add(list, Buildins.function().clone(pers));
        } 

        soundNotificationPersonnelListEntityService.batchCreate(list);
        return result;
    } 

}
