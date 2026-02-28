package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserModelSetEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.defaulttenant.soundbridges.repository.AutomaticTrainingCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class AutomaticTrainingCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AutomaticTrainingCustomizeServiceMapper automaticTrainingCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private CreateUserSubtaskNewCustomizeService createUserSubtaskNewCustomizeService;

    @Autowired
    private ActivityTrainingCustomizeService activityTrainingCustomizeService;

    public void automaticTraining(String userid) {
        Long taskList = 0L;
        Long rewardList = 0L;
        List<UserModelSetEntity> modelList = new ArrayList<>();
        String activityTwoTaskId = "";
        Long taskSentencesCompleted70 = 0L;
        List<TaskProgressStatusEnum> taskTwoStatus = new ArrayList<>();
        if (Buildins.function().hasValue(userid)) {
            taskList = automaticTrainingCustomizeServiceMapper.getSql1(userid); 
            rewardList = automaticTrainingCustomizeServiceMapper.getSql2(userid); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("活动自动训练，用户为：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，任务状态为：")).append(Buildins.function().toString(taskList)).append(Buildins.function().toString("，领取奖励状态为：")).append(Buildins.function().toString(rewardList)).toString()));
            modelList = Buildins.function().listTransform(automaticTrainingCustomizeServiceMapper.getAnonymousStructure_C7DBFAFA163BF982885CE167662EB218(userid), (item) -> item.userModelSet); 
            taskSentencesCompleted70 = Buildins.function().length(automaticTrainingCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(userid)); 
            activityTwoTaskId = naslConfigurationComponent.getCustomConfig("ActivityTwoTaskId"); 
            taskTwoStatus = automaticTrainingCustomizeServiceMapper.getTaskProgressStatus(userid); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--userId：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，rewardList：")).append(Buildins.function().toString(rewardList)).append(Buildins.function().toString("，taskSentencesCompleted70：")).append(Buildins.function().toString(taskSentencesCompleted70)).append(Buildins.function().toString("，activityTwoTaskId：")).append(Buildins.function().toString(activityTwoTaskId)).append(Buildins.function().toString("，taskTwoIStatus：")).append(Buildins.function().toString(taskTwoStatus)).toString()));
            if ((((Buildins.function().equals(rewardList, 1L)) && (Buildins.function().equals(taskSentencesCompleted70, 1L))) && (Buildins.function().equals(Buildins.function().length(taskTwoStatus), 0L)))) {
                createUserSubtaskNewCustomizeService.createUserSubtaskNew(TaskProgressStatusEnum.FIELD_1, Buildins.function().convert(activityTwoTaskId, Long.class), null, userid);
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--userId：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，activityTwoTaskId：")).append(Buildins.function().toString(activityTwoTaskId)).append(Buildins.function().toString("。createUserSubtask--finished")).toString()));
            } else {
            } 

            if (((Buildins.function().equals(taskList, 1L)) && (Buildins.function().equals(rewardList, 1L)))) {
                if ((Buildins.function().length(modelList).compareTo(0L) > 0)) {
                } else {
                    activityTrainingCustomizeService.activityTraining(userid);
                } 

            } else {
            } 

        } else {
        } 

        return ;
    } 

}
