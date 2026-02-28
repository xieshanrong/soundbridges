package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserBlessingPromptEntity; 
import com.defaulttenant.soundbridges.repository.GetUserNotificationStatusCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetUserNotificationStatusCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetUserNotificationStatusCustomizeServiceMapper getUserNotificationStatusCustomizeServiceMapper;

    public Boolean getUserNotificationStatus(Long activeId) {
        String userId = "";
        Long taskId = 0L;
        List<SoundTaskConfigEntity> taskConfigList = new ArrayList<>();
        List<UserBlessingPromptEntity> userNotifacationList = new ArrayList<>();
        Boolean result = false;
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getUserNotificationStatus入参userId：")).append(Buildins.function().toString(userId)).append(Buildins.function().toString("，activeId：")).append(Buildins.function().toString(activeId)).toString()));
        taskConfigList = Buildins.function().listTransform(getUserNotificationStatusCustomizeServiceMapper.getAnonymousStructure_09225BA22E511F711273769FF96852D8(), (item) -> item.soundTaskConfig); 
        if ((Buildins.function().length(taskConfigList).compareTo(0L) > 0)) {
            taskId = Buildins.function().listHead(taskConfigList).id; 
            userNotifacationList = Buildins.function().listTransform(getUserNotificationStatusCustomizeServiceMapper.getAnonymousStructure_0A129AE3CE60F1D6F3DFFF80C77AAEAF(userId, taskId), (item) -> item.userBlessingPrompt); 
            if (Buildins.function().hasValue(userNotifacationList)) {
                result = true; 
            } else {
                result = false; 
            } 

        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getUserNotificationStatus回参result：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
