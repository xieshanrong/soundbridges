package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserSettingEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.BooleanEnumEnum; 
import com.defaulttenant.soundbridges.repository.UserSettingCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserSettingEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UserSettingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UserSettingCustomizeServiceMapper userSettingCustomizeServiceMapper;

    @Autowired
    private UserSettingEntityService userSettingEntityService;

    public void userSetting(BooleanEnumEnum setFaceToFaceAsHome, BooleanEnumEnum autoPlaySound) {
        LambdaParamWrapper<BooleanEnumEnum> setFaceToFaceAsHomeWrapper = new LambdaParamWrapper<>(setFaceToFaceAsHome);
        LambdaParamWrapper<BooleanEnumEnum> autoPlaySoundWrapper = new LambdaParamWrapper<>(autoPlaySound);
        LambdaParamWrapper<String> userid = new LambdaParamWrapper<>("");
        List<UserSettingEntity> list = new ArrayList<>();
        UserSettingEntity po = new UserSettingEntity();
        userid.param = GlobalContext.getSessionVariable().currentUser.userId; 
        list = Buildins.function().listTransform(userSettingCustomizeServiceMapper.getAnonymousStructure_DF64EF539A6400DA163217458C100098(userid.param), (item) -> item.userSetting); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            for (Long index = 0L; index < list.size(); index++) {
                UserSettingEntity item = list.get(index.intValue());
                if (Buildins.function().hasValue(setFaceToFaceAsHomeWrapper.param)) {
                    item.setFaceToFaceAsHome = setFaceToFaceAsHomeWrapper.param; 
                } else {
                } 

                if (Buildins.function().hasValue(autoPlaySoundWrapper.param)) {
                    item.autoPlaySound = autoPlaySoundWrapper.param; 
                } else {
                } 

                userSettingEntityService.update(item, Arrays.asList("id", "updatedTime", "autoPlaySound", "setFaceToFaceAsHome"));
            } 

        } else {
            po = Buildins.function().newWithInitiation(new UserSettingEntity(), _bean1 -> {
    _bean1.setFaceToFaceAsHome = setFaceToFaceAsHomeWrapper.param; 
    _bean1.autoPlaySound = autoPlaySoundWrapper.param; 
    _bean1.userId = userid.param; 
} ); 
            userSettingEntityService.create(po);
        } 

        return ;
    } 

}
