package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundMaterialConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.StandardReturnStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_08E655DBF3434AAAB88E2E4AED5CA76C; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6F63874E5254098CE6BE239F4764C933; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C22C904A8FAD5510B2E71E3D009F89D8; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE; 
import com.defaulttenant.soundbridges.repository.CreateUserSubtaskCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SoundUserSubtaskEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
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
public class CreateUserSubtaskCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private CreateUserSubtaskCustomizeServiceMapper createUserSubtaskCustomizeServiceMapper;

    @Autowired
    private SoundUserSubtaskEntityService soundUserSubtaskEntityService;

    @Autowired
    private GetDictIntegerValueCustomizeService getDictIntegerValueCustomizeService;

    @Autowired
    private AutomaticTrainingCustomizeService automaticTrainingCustomizeService;

    @Autowired
    private CreateUserSubtaskNewCustomizeService createUserSubtaskNewCustomizeService;

    public StandardReturnStructure createUserSubtask(TaskProgressStatusEnum status, Long taskId, String materialId) {
        LambdaParamWrapper<TaskProgressStatusEnum> statusWrapper = new LambdaParamWrapper<>(status);
        LambdaParamWrapper<Long> taskIdWrapper = new LambdaParamWrapper<>(taskId);
        LambdaParamWrapper<String> materialIdWrapper = new LambdaParamWrapper<>(materialId);
        LambdaParamWrapper<String> userid = new LambdaParamWrapper<>("");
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
        String activityTwoTaskId = "";
        List<AnonymousStructure_C22C904A8FAD5510B2E71E3D009F89D8> checkList = new ArrayList<>();
        Long readTaskId = 0L;
        List<AnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE> sqlHasReread = new ArrayList<>();
        List<Boolean> completeList = new ArrayList<>();
        Boolean completeStatus = false;
        Long qualifiedNum = 0L;
        SoundUserSubtaskEntity SoundUserSubtask = new SoundUserSubtaskEntity();
        Long taskOneStatus = 0L;
        Long shareStatus = 0L;
        Long rewardList = 0L;
        Long taskSentencesCompleted70 = 0L;
        StandardReturnStructure result = new StandardReturnStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--start：taskId：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，materialId：")).append(Buildins.function().toString(materialIdWrapper.param)).append(Buildins.function().toString("，status：")).append(Buildins.function().toString(statusWrapper.param)).toString()));
        userid.param = GlobalContext.getSessionVariable().currentUser.userId; 
        activityTwoTaskId = naslConfigurationComponent.getCustomConfig("ActivityTwoTaskId"); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--userid：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，taskId：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，材料ID为：")).append(Buildins.function().toString(materialIdWrapper.param)).append(Buildins.function().toString("，状态为：")).append(Buildins.function().toString(statusWrapper.param)).append(Buildins.function().toString("，任务二ID为：")).append(Buildins.function().toString(activityTwoTaskId)).toString()));
        if (((Buildins.function().equals(activityTwoTaskId, Buildins.function().convert(taskIdWrapper.param, String.class))) && (Buildins.function().equals(statusWrapper.param, TaskProgressStatusEnum.FIELD_2)))) {
            LCAP_LOGGER.info(Buildins.function().toString("任务2完成"));
            checkList = createUserSubtaskCustomizeServiceMapper.getAnonymousStructure_C22C904A8FAD5510B2E71E3D009F89D8(userid.param); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--checkList：")).append(Buildins.function().toString(checkList)).toString()));
            if ((Buildins.function().length(checkList).compareTo(2L) >= 0)) {
            } else {
                result.code = "1"; 
                result.msg = "上一任务未完成"; 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新任务状态userid为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，任务ID为：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，材料ID为：")).append(Buildins.function().toString(materialIdWrapper.param)).append(Buildins.function().toString("，状态为：")).append(Buildins.function().toString(statusWrapper.param)).append(Buildins.function().toString("，返回结果为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
                return result;
            } 

        } else {
            LCAP_LOGGER.info(Buildins.function().toString("活动1完成"));
        } 

        if (((!Buildins.function().hasValue(taskIdWrapper.param)) && Buildins.function().hasValue(materialIdWrapper.param))) {
            byList = Buildins.function().listTransform(createUserSubtaskCustomizeServiceMapper.getAnonymousStructure_3902280CB54C9A0D6AEB966B85E2B903(materialIdWrapper.param, userid.param), (item) -> item.soundUserSubtask); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--byList：")).append(Buildins.function().toString(byList)).toString()));
            if ((Buildins.function().length(byList).compareTo(0L) > 0)) {
                taskIdWrapper.param = Buildins.function().listHead(byList).taskId; 
            } else {
            } 

        } else {
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--taskList：")).append(Buildins.function().toString(taskIdWrapper.param)).toString()));
        if (Buildins.function().hasValue(taskIdWrapper.param)) {
            list = Buildins.function().listTransform(createUserSubtaskCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F4(materialIdWrapper.param, userid.param, taskIdWrapper.param), (item) -> item.soundUserSubtask); 
            result.code = "0"; 
            result.msg = "成功"; 

            materialIdInt = Buildins.function().convert(materialIdWrapper.param, Long.class); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--list：")).append(Buildins.function().toString(list)).append(Buildins.function().toString("，materialIdInt：")).append(Buildins.function().toString(materialIdInt)).toString()));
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
                            result.code = "0"; 
                            result.msg = "成功"; 

                        } 

                    } else {
                        if (Buildins.function().hasValue(materialIdWrapper.param)) {
                            materialConfigList = createUserSubtaskCustomizeServiceMapper.getAnonymousStructure_6F63874E5254098CE6BE239F4764C933(materialIdInt); 
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--materialConfigList：")).append(Buildins.function().toString(materialConfigList)).toString()));
                            if ((Buildins.function().length(materialConfigList).compareTo(0L) > 0)) {
                                head = Buildins.function().listHead(materialConfigList); 
                                if (Buildins.function().hasValue(head.readingMaterialCategory.materialConfigId)) {
                                    materialConfigId = head.readingMaterialCategory.materialConfigId; 
                                } else {
                                } 

                            } else {
                            } 

                        } else {
                            configList = Buildins.function().listTransform(createUserSubtaskCustomizeServiceMapper.getAnonymousStructure_4A79BD5DCBAC67FECE049F898BC1F9EE(taskIdWrapper.param), (item) -> item.soundMaterialConfig); 
                            if ((Buildins.function().length(configList).compareTo(0L) > 0)) {
                                configHead = Buildins.function().listHead(configList); 
                                materialConfigId = configHead.id; 
                            } else {
                            } 

                        } 

                        Buildins.function().clear(po, "deep");
                        po = Buildins.function().newWithInitiation(new SoundUserSubtaskEntity(), _bean1 -> {
    _bean1.taskId = taskIdWrapper.param; 
    _bean1.userId = userid.param; 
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
                    readTaskId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("ActivityOneTaskId"), Long.class); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--readTaskId：")).append(Buildins.function().toString(readTaskId)).toString()));
                    if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--readTaskId：")).append(Buildins.function().toString(readTaskId)).append(Buildins.function().toString("，taskId：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，activityTwoTaskId：")).append(Buildins.function().toString(activityTwoTaskId)).toString()));
                        if ((Buildins.function().equals(taskIdWrapper.param, readTaskId))) {
                            SoundUserSubtask = Buildins.function().get(list, 0L); 
                            sqlHasReread = createUserSubtaskCustomizeServiceMapper.getAnonymousStructure_F9B144BDAB6C4712D26C54A69A1D6CEE(materialIdInt, GlobalContext.getSessionVariable().currentUser); 
                            qualifiedNum = getDictIntegerValueCustomizeService.getDictIntegerValue(new StringBuilder().append(Buildins.function().toString(SoundUserSubtask.materialConfigId)).toString(), "rereadQualified", 0L); 
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--sqlHasReread：")).append(Buildins.function().toString(sqlHasReread)).append(Buildins.function().toString("，qualifiedNum：")).append(Buildins.function().toString(qualifiedNum)).toString()));
                            if ((Buildins.function().length(sqlHasReread).compareTo(qualifiedNum) >= 0)) {
                                result.code = "1"; 
                                result.msg = "当前任务存在需要重读内容，重读数量不合格，请重读！"; 

                                return result;
                            } else {
                                completeList = createUserSubtaskCustomizeServiceMapper.getSql1(materialIdInt); 
                                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--completeList：")).append(Buildins.function().toString(completeList)).toString()));
                                if ((Buildins.function().length(completeList).compareTo(0L) > 0)) {
                                    completeStatus = Buildins.function().listHead(completeList); 
                                    if (completeStatus) {
                                    } else {
                                        result.code = "1"; 
                                        result.msg = "当前任务未完成跟读，请继续跟读！"; 

                                        return result;
                                    } 

                                } else {
                                    result.code = "1"; 
                                    result.msg = "当前任务未完成跟读，请继续跟读！"; 

                                    return result;
                                } 

                            } 

                        } else {
                            if ((Buildins.function().equals(taskIdWrapper.param, Buildins.function().convert(activityTwoTaskId, Long.class)))) {
                                shareStatus = createUserSubtaskCustomizeServiceMapper.getSql2(userid.param); 
                                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--shareStatus：")).append(Buildins.function().toString(shareStatus)).toString()));
                                if ((Buildins.function().equals(shareStatus, 1L))) {
                                } else {
                                    result.code = "1"; 
                                    result.msg = "未分享不能完成任务，请先去分享！"; 

                                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新任务状态userid为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，任务ID为：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，材料ID为：")).append(Buildins.function().toString(materialIdWrapper.param)).append(Buildins.function().toString("，状态为：")).append(Buildins.function().toString(statusWrapper.param)).append(Buildins.function().toString("，返回结果为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
                                    return result;
                                } 

                            } else {
                            } 

                        } 

                        subtaskHead = Buildins.function().listHead(list); 
                        subtaskHead.status = statusWrapper.param; 
                        soundUserSubtaskEntityService.update(subtaskHead, Arrays.asList("id", "updatedTime", "updatedBy", "status"));
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--subtaskHeadStatus：")).append(Buildins.function().toString(subtaskHead.status)).toString()));
                        result.code = "0"; 
                        result.msg = "成功"; 

                    } else {
                        result.code = "1"; 
                        result.msg = "未有进行中的数据！"; 

                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新任务状态userid为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，任务ID为：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，材料ID为：")).append(Buildins.function().toString(materialIdWrapper.param)).append(Buildins.function().toString("，状态为：")).append(Buildins.function().toString(statusWrapper.param)).append(Buildins.function().toString("，返回结果为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
                        return result;
                    } 

                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--taskId：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，readTaskId：")).append(Buildins.function().toString(readTaskId)).toString()));
                    if ((Buildins.function().equals(taskIdWrapper.param, readTaskId))) {
                        taskOneStatus = createUserSubtaskCustomizeServiceMapper.getSql3(userid.param); 
                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--taskOneStatus：")).append(Buildins.function().toString(taskOneStatus)).toString()));
                        if ((Buildins.function().equals(taskOneStatus, 1L))) {
                            automaticTrainingCustomizeService.automaticTraining(userid.param);
                        } else {
                            rewardList = createUserSubtaskCustomizeServiceMapper.getSql4(userid.param); 
                            taskSentencesCompleted70 = Buildins.function().length(createUserSubtaskCustomizeServiceMapper.getAnonymousStructure_2E83916DE0BEEAFB961C4F36025342F41(userid.param)); 
                            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--userId：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，rewardList：")).append(Buildins.function().toString(rewardList)).append(Buildins.function().toString("，taskSentencesCompleted70：")).append(Buildins.function().toString(taskSentencesCompleted70)).append(Buildins.function().toString("，activityTwoTaskId：")).append(Buildins.function().toString(activityTwoTaskId)).toString()));
                            if (((Buildins.function().equals(rewardList, 1L)) && (Buildins.function().equals(taskSentencesCompleted70, 1L)))) {
                                createUserSubtaskNewCustomizeService.createUserSubtaskNew(TaskProgressStatusEnum.FIELD_1, Buildins.function().convert(activityTwoTaskId, Long.class), null, userid.param);
                                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("createUserSubtask--userId：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，activityTwoTaskId：")).append(Buildins.function().toString(activityTwoTaskId)).append(Buildins.function().toString("。createUserSubtask--finished")).toString()));
                            } else {
                            } 

                        } 

                    } else {
                    } 

                } else {
                } 

            } 
        } else {
            result.code = "1"; 
            result.msg = "任务ID不能未空"; 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新任务状态userid为：")).append(Buildins.function().toString(userid.param)).append(Buildins.function().toString("，任务ID为：")).append(Buildins.function().toString(taskIdWrapper.param)).append(Buildins.function().toString("，材料ID为：")).append(Buildins.function().toString(materialIdWrapper.param)).append(Buildins.function().toString("，状态为：")).append(Buildins.function().toString(statusWrapper.param)).append(Buildins.function().toString("，返回结果为：")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        } 

        return result;
    } 

}
