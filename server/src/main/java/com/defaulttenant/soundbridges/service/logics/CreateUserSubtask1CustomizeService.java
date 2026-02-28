package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_08E655DBF3434AAAB88E2E4AED5CA76C; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import com.defaulttenant.soundbridges.repository.CreateUserSubtask1CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundUserSubtaskEntityService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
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
public class CreateUserSubtask1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private CreateUserSubtask1CustomizeServiceMapper createUserSubtask1CustomizeServiceMapper;

    @Autowired
    private SoundUserSubtaskEntityService soundUserSubtaskEntityService;

    @Autowired
    private AutomaticTrainingCustomizeService automaticTrainingCustomizeService;

    public StandardReturnStructure createUserSubtask1(TaskProgressStatusEnum status, Long taskId, String materialId, String userid) {
        LambdaParamWrapper<TaskProgressStatusEnum> statusWrapper = new LambdaParamWrapper<>(status);
        LambdaParamWrapper<Long> taskIdWrapper = new LambdaParamWrapper<>(taskId);
        LambdaParamWrapper<String> materialIdWrapper = new LambdaParamWrapper<>(materialId);
        LambdaParamWrapper<String> useridWrapper = new LambdaParamWrapper<>(userid);
        SoundUserSubtaskEntity po = new SoundUserSubtaskEntity();
        List<SoundUserSubtaskEntity> list = new ArrayList<>();
        List<AnonymousStructure_6F63874E5254098CE6BE239F4764C933> materialConfigList = new ArrayList<>();
        Long materialIdInt = 0L;
        AnonymousStructure_6F63874E5254098CE6BE239F4764C933 head = new AnonymousStructure_6F63874E5254098CE6BE239F4764C933();
        Long materialConfigId = 0L;
        SoundUserSubtaskEntity subtaskHead = new SoundUserSubtaskEntity();
        List<SoundMaterialConfigEntity> configList = new ArrayList<>();
        SoundMaterialConfigEntity configHead = new SoundMaterialConfigEntity();
        SoundUserSubtaskEntity soundHead = new SoundUserSubtaskEntity();
        List<AnonymousStructure_08E655DBF3434AAAB88E2E4AED5CA76C> byList = new ArrayList<>();
        StandardReturnStructure result = new StandardReturnStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新任务状态userid为：")).append(Buildins.function().toString(useridWrapper.param)).append(Buildins.function().toString("，任务ID为：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，材料ID为：")).append(Buildins.function().toString(materialIdWrapper.param)).append(Buildins.function().toString("，状态为：")).append(Buildins.function().toString(statusWrapper.param)).toString()));
        if (((!Buildins.function().hasValue(taskIdWrapper.param)) && Buildins.function().hasValue(materialIdWrapper.param))) {
            byList = Buildins.function().listTransform(createUserSubtask1CustomizeServiceMapper.getAnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903(materialIdWrapper.param, useridWrapper.param), (item) -> item.soundUserSubtask); 
            if ((Buildins.function().length(byList).compareTo(0L) > 0)) {
                taskIdWrapper.param = Buildins.function().listHead(byList).taskId; 
            } else {
            } 

        } else {
        } 

        if (Buildins.function().hasValue(taskIdWrapper.param)) {
            list = Buildins.function().listTransform(createUserSubtask1CustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(materialIdWrapper.param, useridWrapper.param, taskIdWrapper.param), (item) -> item.soundUserSubtask); 
            result.code = "0"; 
            result.msg = "成功"; 

{
                TaskProgressStatusEnum _it0 = statusWrapper.param;
                if (Buildins.function().equals(_it0, TaskProgressStatusEnum.FIELD_0) || Buildins.function().equals(_it0, TaskProgressStatusEnum.FIELD_1)) {
                    if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                        soundHead = Buildins.function().listHead(list); 
                        if ((Buildins.function().equals(soundHead.status, TaskProgressStatusEnum.FIELD_2))) {
                            result.code = "1"; 
                            result.msg = "该材料已完成"; 

                        } else {
                            soundHead.status = statusWrapper.param; 
                            soundUserSubtaskEntityService.update(soundHead, Arrays.asList("id", "updatedTime", "updatedBy", "status"));
                        } 

                    } else {
                        if (Buildins.function().hasValue(materialIdWrapper.param)) {
                            materialIdInt = Buildins.function().convert(materialIdWrapper.param, Long.class); 
                            materialConfigList = createUserSubtask1CustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(materialIdInt); 
                            if ((Buildins.function().length(materialConfigList).compareTo(0L) > 0)) {
                                head = Buildins.function().listHead(materialConfigList); 
                                if (Buildins.function().hasValue(head.readingMaterialCategory.materialConfigId)) {
                                    materialConfigId = head.readingMaterialCategory.materialConfigId; 
                                } else {
                                } 

                            } else {
                            } 

                        } else {
                            configList = Buildins.function().listTransform(createUserSubtask1CustomizeServiceMapper.getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(taskIdWrapper.param), (item) -> item.soundMaterialConfig); 
                            if ((Buildins.function().length(configList).compareTo(0L) > 0)) {
                                configHead = Buildins.function().listHead(configList); 
                                materialConfigId = configHead.id; 
                            } else {
                            } 

                        } 

                        Buildins.function().clear(po, "deep");
                        po = Buildins.function().newWithInitiation(new SoundUserSubtaskEntity(), _bean1 -> {
    _bean1.taskId = taskIdWrapper.param; 
    _bean1.userId = useridWrapper.param; 
    _bean1.status = statusWrapper.param; 
    _bean1.materialId = materialIdWrapper.param; 
} ); 
                        if (Buildins.function().hasValue(materialConfigId)) {
                            po.materialConfigId = Buildins.function().convert(materialConfigId, String.class); 
                        } else {
                        } 

                        soundUserSubtaskEntityService.create(po);
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("看看新增：")).append(Buildins.function().toString(JacksonUtils.toJson(po))).toString()));
                        result.code = "0"; 
                        result.msg = "成功"; 

                    } 

                } else if (Buildins.function().equals(_it0, TaskProgressStatusEnum.FIELD_2)) {
                    if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                        subtaskHead = Buildins.function().listHead(list); 
                        subtaskHead.status = statusWrapper.param; 
                        soundUserSubtaskEntityService.update(subtaskHead, Arrays.asList("id", "updatedTime", "updatedBy", "status"));
                        result.code = "0"; 
                        result.msg = "成功"; 

                    } else {
                        result.code = "1"; 
                        result.msg = "未有进行中的数据！"; 

                    } 

                    automaticTrainingCustomizeService.automaticTraining(useridWrapper.param);
                } else {
                } 

            } 
        } else {
            result.code = "1"; 
            result.msg = "任务ID不能未空"; 

        } 

        return result;
    } 

}
