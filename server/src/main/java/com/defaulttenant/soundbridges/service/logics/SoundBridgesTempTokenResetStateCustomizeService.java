package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesTempTokenEntity; 
import com.defaulttenant.soundbridges.domain.structure.SoundBridgesTempTokenStructureStructure; 
import com.defaulttenant.soundbridges.repository.SoundBridgesTempTokenResetStateCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesTempTokenEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class SoundBridgesTempTokenResetStateCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SoundBridgesTempTokenResetStateCustomizeServiceMapper soundBridgesTempTokenResetStateCustomizeServiceMapper;

    @Autowired
    private SoundBridgesTempTokenEntityService soundBridgesTempTokenEntityService;

    public Map<String, String> soundBridgesTempTokenResetState(SoundBridgesTempTokenStructureStructure SoundBridgesTempTokenStructure) {
        List<SoundBridgesTempTokenEntity> list = new ArrayList<>();
        Map<String, String> result = new HashMap<>();
        if ((((Buildins.function().notEquals(SoundBridgesTempTokenStructure.userId, null)) || (Buildins.function().notEquals(SoundBridgesTempTokenStructure.userName, null))) || ((Buildins.function().notEquals(SoundBridgesTempTokenStructure.infor, null)) || ((Buildins.function().notEquals(SoundBridgesTempTokenStructure.startTime, null)) && (Buildins.function().notEquals(SoundBridgesTempTokenStructure.endTime, null)))))) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "用户id、用户名、登录凭证和开始结束时间不能同时为空！");
            return result;
        } 

        if ((Buildins.function().notEquals(SoundBridgesTempTokenStructure.staus, null))) {
        } else {
            Buildins.function().mapPut(result, "code", "-2");
            Buildins.function().mapPut(result, "msg", "重置状态不能同时为空！");
            return result;
        } 

        list = Buildins.function().listTransform(soundBridgesTempTokenResetStateCustomizeServiceMapper.getAnonymousStructure_F9C0377164340FC7ECABA9F7A597EAB5(SoundBridgesTempTokenStructure), (item) -> item.soundBridgesTempToken); 
        if (Buildins.function().hasValue(list)) {
            for (Long index = 0L; index < list.size(); index++) {
                SoundBridgesTempTokenEntity item = list.get(index.intValue());
                item.loginStaus = SoundBridgesTempTokenStructure.staus; 
            } 

            soundBridgesTempTokenEntityService.batchUpdate(list, Arrays.asList("id", "loginStaus"));
        } else {
        } 

        Buildins.function().mapPut(result, "code", "-1");
        Buildins.function().mapPut(result, "msg", "成功");
        return result;
    } 

}
