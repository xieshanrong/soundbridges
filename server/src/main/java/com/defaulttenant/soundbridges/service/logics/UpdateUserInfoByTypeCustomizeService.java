package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.UpdateUserinfoStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6583170340A046BBFD1A6CB324D847F6; 
import com.defaulttenant.soundbridges.repository.UpdateUserInfoByTypeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UpdateUserInfoByTypeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UpdateUserInfoByTypeCustomizeServiceMapper updateUserInfoByTypeCustomizeServiceMapper;

    @Autowired
    private LCAPUserService lCAPUserService;

    public UpdateUserinfoStructure updateUserInfoByType(String userId, String type) {
        List<AnonymousStructure_6583170340A046BBFD1A6CB324D847F6> resultList = new ArrayList<>();
        List<LCAPUser> userResultList = new ArrayList<>();
        LCAPUser updateUserInfo = new LCAPUser();
        String picUrl = "";
        UpdateUserinfoStructure result = new UpdateUserinfoStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("updateUserInfoByType---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).toString()));
        if ((Buildins.function().equals(userId, GlobalContext.getSessionVariable().currentUser.userId))) {
            resultList = updateUserInfoByTypeCustomizeServiceMapper.getAnonymousStructure_6583170340A046BBFD1A6CB324D847F6(type); 
            if ((Buildins.function().length(resultList).compareTo(0L) > 0)) {
                picUrl = Buildins.function().listHead(resultList).sysDictItem.dict_value; 
                userResultList = Buildins.function().listTransform(updateUserInfoByTypeCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(userId), (item) -> item.lCAPUser); 
                if ((Buildins.function().length(userResultList).compareTo(0L) > 0)) {
                    updateUserInfo = Buildins.function().listHead(userResultList); 
                    updateUserInfo.updatedTime = Buildins.function().currDateTime("global"); 
                    updateUserInfo.proPictureUrl = picUrl; 

                    lCAPUserService.update(updateUserInfo, Arrays.asList("id", "updatedTime", "proPictureUrl"));
                    result.code = "0"; 
                    result.msg = "成功"; 

                } else {
                } 

            } else {
            } 

        } else {
            result.code = "1"; 
            result.msg = "用户校验异常，非法请求！"; 

        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("updateUserInfoByType回参---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，result:")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
