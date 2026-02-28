package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_407E7CF4831F155AACBA2FC65827F0DB; 
import com.defaulttenant.soundbridges.repository.CreateUserSubtaskForTaskOneCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundUserSubtaskEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class CreateUserSubtaskForTaskOneCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private CreateUserSubtaskForTaskOneCustomizeServiceMapper createUserSubtaskForTaskOneCustomizeServiceMapper;

    @Autowired
    private SoundUserSubtaskEntityService soundUserSubtaskEntityService;

    @Autowired
    private UnlockNextTaskCustomizeService unlockNextTaskCustomizeService;

    @Autowired
    private SetSoundRewardNewCustomizeService setSoundRewardNewCustomizeService;

    public void createUserSubtaskForTaskOne(String userid) {
        LambdaParamWrapper<String> useridWrapper = new LambdaParamWrapper<>(userid);
        List<SoundUserSubtaskEntity> list = new ArrayList<>();
        String taskId = "";
        LambdaParamWrapper<Long> taskIdInt = new LambdaParamWrapper<>(0L);
        List<AnonymousStructure_407E7CF4831F155AACBA2FC65827F0DB> materialList = new ArrayList<>();
        LambdaParamWrapper<AnonymousStructure_407E7CF4831F155AACBA2FC65827F0DB> head = new LambdaParamWrapper<>(new AnonymousStructure_407E7CF4831F155AACBA2FC65827F0DB());
        SoundUserSubtaskEntity taskHead = new SoundUserSubtaskEntity();
        List<TaskProgressStatusEnum> complete = new ArrayList<>();
        Long materialCategoryId = 0L;
        LambdaParamWrapper<TaskProgressStatusEnum> status = new LambdaParamWrapper<>(null);
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("用户userid:")).append(Buildins.function().toString(useridWrapper.param)).append(Buildins.function().toString(",任务一自动解锁")).toString()));
        if (Buildins.function().hasValue(useridWrapper.param)) {
            taskId = naslConfigurationComponent.getCustomConfig("taskOneId"); 
            taskIdInt.param = Buildins.function().convert(taskId, Long.class); 
            list = Buildins.function().listTransform(createUserSubtaskForTaskOneCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(taskIdInt.param, useridWrapper.param), (item) -> item.soundUserSubtask); 
            materialList = createUserSubtaskForTaskOneCustomizeServiceMapper.getSql1(taskIdInt.param); 
            if ((Buildins.function().length(materialList).compareTo(0L) > 0)) {
                head.param = Buildins.function().listHead(materialList); 
            } else {
            } 

            if (Buildins.function().hasValue(head.param)) {
                materialCategoryId = head.param.materialCategoryId; 
                complete = createUserSubtaskForTaskOneCustomizeServiceMapper.getSql2(materialCategoryId, useridWrapper.param); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("用户userid:")).append(Buildins.function().toString(useridWrapper.param)).append(Buildins.function().toString(",任务一状态查询结果：")).append(Buildins.function().toString(JacksonUtils.toJson(complete))).toString()));
                if ((Buildins.function().length(complete).compareTo(0L) > 0)) {
                    status.param = Buildins.function().listHead(complete); 
                } else {
                    status.param = TaskProgressStatusEnum.FIELD_0; 
                } 

                if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                    taskHead = Buildins.function().listHead(list); 
                    taskHead.userId = useridWrapper.param; 
                    taskHead.taskId = taskIdInt.param; 
                    taskHead.status = status.param; 
                    taskHead.materialConfigId = Buildins.function().convert(head.param.materialConfigId, String.class); 
                    taskHead.materialId = Buildins.function().convert(head.param.materialCategoryId, String.class); 

                } else {
                    taskHead = Buildins.function().newWithInitiation(new SoundUserSubtaskEntity(), _bean1 -> {
    _bean1.userId = useridWrapper.param; 
    _bean1.taskId = taskIdInt.param; 
    _bean1.status = status.param; 
    _bean1.materialConfigId = Buildins.function().convert(head.param.materialConfigId, String.class); 
    _bean1.materialId = Buildins.function().convert(head.param.materialCategoryId, String.class); 
} ); 
                } 

                soundUserSubtaskEntityService.createOrUpdate(taskHead, null);
                if ((Buildins.function().equals(status.param, TaskProgressStatusEnum.FIELD_2))) {
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("用户userid:")).append(Buildins.function().toString(useridWrapper.param)).append(Buildins.function().toString(",自动解锁下一任务ID为：")).append(Buildins.function().toString(taskIdInt.param)).toString()));
                    unlockNextTaskCustomizeService.unlockNextTask(useridWrapper.param, taskIdInt.param);
                    setSoundRewardNewCustomizeService.setSoundRewardNew(taskIdInt.param, useridWrapper.param, Buildins.function().convert(head.param.materialConfigId, String.class));
                } else {
                } 

            } else {
            } 

        } else {
        } 

        return ;
    } 

}
