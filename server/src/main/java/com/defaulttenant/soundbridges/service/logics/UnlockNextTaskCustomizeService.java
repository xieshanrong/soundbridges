package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressStatusEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_BD601310C4A0C35E745EB9868281F485; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FE74AAFE79DAC896980169FEA0A228A6; 
import com.defaulttenant.soundbridges.repository.UnlockNextTaskCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class UnlockNextTaskCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private UnlockNextTaskCustomizeServiceMapper unlockNextTaskCustomizeServiceMapper;

    @Autowired
    private CreateUserSubtaskNewCustomizeService createUserSubtaskNewCustomizeService;

    public void unlockNextTask(String userid, Long taskId) {
        List<AnonymousStructure_FE74AAFE79DAC896980169FEA0A228A6> list = new ArrayList<>();
        List<AnonymousStructure_BD601310C4A0C35E745EB9868281F485> nextTaskList = new ArrayList<>();
        String materialId = "";
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("用户userid:")).append(Buildins.function().toString(userid)).append(Buildins.function().toString(",自动解锁任务ID为：")).append(Buildins.function().toString(taskId)).toString()));
        if (Buildins.function().hasValue(taskId)) {
            list = Buildins.function().listTransform(unlockNextTaskCustomizeServiceMapper.getAnonymousStructure_9A772202F3E9E0A21CBA4A703CFD7A32(userid, taskId), (item) -> item.soundUserSubtask); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                if ((Buildins.function().length(list).compareTo(1L) > 0)) {
                } else {
                    nextTaskList = unlockNextTaskCustomizeServiceMapper.getSql1(userid, taskId); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询任务列表：")).append(Buildins.function().toString(JacksonUtils.toJson(nextTaskList))).toString()));
                    for (Long index = 0L; index < nextTaskList.size(); index++) {
                        AnonymousStructure_BD601310C4A0C35E745EB9868281F485 item = nextTaskList.get(index.intValue());
                        if (Buildins.function().hasValue(item.materialId)) {
                            materialId = Buildins.function().convert(item.materialId, String.class); 
                        } else {
                            materialId = ""; 
                        } 

                        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("新增任务：")).append(Buildins.function().toString(JacksonUtils.toJson(nextTaskList))).append(Buildins.function().toString("，materialId为：")).append(Buildins.function().toString(materialId)).toString()));
                        createUserSubtaskNewCustomizeService.createUserSubtaskNew(TaskProgressStatusEnum.FIELD_1, item.id, materialId, userid);
                    } 

                } 

            } else {
            } 

        } else {
        } 

        return ;
    } 

}
