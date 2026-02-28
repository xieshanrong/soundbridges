package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.UserBlessingPromptEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.PromptTypeEnum; 
import com.defaulttenant.soundbridges.repository.CreateUserNotificationCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.UserBlessingPromptEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateUserNotificationCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CreateUserNotificationCustomizeServiceMapper createUserNotificationCustomizeServiceMapper;

    @Autowired
    private UserBlessingPromptEntityService userBlessingPromptEntityService;

    public UserBlessingPromptEntity createUserNotification(Long activeId) {
        String userId = "";
        UserBlessingPromptEntity addParam = new UserBlessingPromptEntity();
        List<SoundTaskConfigEntity> taskConfigList = new ArrayList<>();
        Long taskId = 0L;
        UserBlessingPromptEntity result = new UserBlessingPromptEntity();
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用createUserNotification入参activeId：")).append(Buildins.function().toString(activeId)).append(Buildins.function().toString("，userId：")).append(Buildins.function().toString(userId)).toString()));
        taskConfigList = Buildins.function().listTransform(createUserNotificationCustomizeServiceMapper.getAnonymousStructure_09225BA22E511F711273769FF96852D8(), (item) -> item.soundTaskConfig); 
        if ((Buildins.function().length(taskConfigList).compareTo(0L) > 0)) {
            addParam.userId = userId; 
            addParam.expireTime = Buildins.function().alterDateTime(Buildins.function().currDateTime("global"), "Increase", 7L, "day"); 
            addParam.taskId = Buildins.function().listHead(taskConfigList).id; 
            addParam.type = PromptTypeEnum.FIELD_taskThree; 

            result = userBlessingPromptEntityService.create(addParam); 
        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserNotification回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
