package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D43D8CE920DD89DE4392C9C1EF2F8D84; 
import com.defaulttenant.soundbridges.repository.GetActivityDisplayByUserIdNewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetActivityDisplayByUserIdNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetActivityDisplayByUserIdNewCustomizeServiceMapper getActivityDisplayByUserIdNewCustomizeServiceMapper;

    @Autowired
    private NewGenerateCateAndContentCustomizeService newGenerateCateAndContentCustomizeService;

    @Autowired
    private UnlockTaskTwoCustomizeService unlockTaskTwoCustomizeService;

    public List<Map<String, Object>> getActivityDisplayByUserIdNew() {
        Map<String, List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D>> groupByList = new HashMap<>();
        String userid = "";
        List<SoundTaskConfigEntity> taskList = new ArrayList<>();
        List<SoundTaskDetailConfigEntity> details = new ArrayList<>();
        List<Map<String, Object>> list = new ArrayList<>();
        LambdaParamWrapper<List<AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1>> newMaterialList = new LambdaParamWrapper<>(new ArrayList<>());
        Map<String, Object> newMap = new HashMap<>();
        Long id = 0L;
        List<String> taskStatus = new ArrayList<>();
        AnonymousStructure_D43D8CE920DD89DE4392C9C1EF2F8D84 readNum = new AnonymousStructure_D43D8CE920DD89DE4392C9C1EF2F8D84();
        Long activityId = 0L;
        List<Long> shareList = new ArrayList<>();
        String headStatus = "";
        List<String> threeTaskStatusList = new ArrayList<>();
        List<String> firstStatus = new ArrayList<>();
        String st = "";
        List<String> taskOnePromptStatus = new ArrayList<>();
        List<Map<String, Object>> result = new ArrayList<>();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        activityId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("followActivityId"), Long.class); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("登录活动页任务清单userid：")).append(Buildins.function().toString(userid)).toString()));
        firstStatus = getActivityDisplayByUserIdNewCustomizeServiceMapper.getSql1(userid); 
        if ((Buildins.function().length(firstStatus).compareTo(0L) > 0)) {
            st = Buildins.function().listHead(firstStatus); 
            if ((Buildins.function().equals(st, "0"))) {
                newGenerateCateAndContentCustomizeService.newGenerateCateAndContent();
                unlockTaskTwoCustomizeService.unlockTaskTwo();
            } else {
            } 

        } else {
        } 

        taskList = Buildins.function().listTransform(getActivityDisplayByUserIdNewCustomizeServiceMapper.getAnonymousStructure_09225BA22E511F711273769FF96852D8(activityId), (item1) -> item1.soundTaskConfig); 
        for (Long index = 0L; index < taskList.size(); index++) {
            SoundTaskConfigEntity item = taskList.get(index.intValue());
            Buildins.function().clear(newMaterialList.param, "deep");
            id = item.id; 
            details = Buildins.function().listTransform(getActivityDisplayByUserIdNewCustomizeServiceMapper.getAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(item), (item1) -> item1.soundTaskDetailConfig); 
{
                IsUseEnumEnum _it0 = item.isPersonal;
                if (Buildins.function().equals(_it0, IsUseEnumEnum.FIELD_1)) {
                    newMaterialList.param = getActivityDisplayByUserIdNewCustomizeServiceMapper.getSql2(id, userid); 
                    readNum = getActivityDisplayByUserIdNewCustomizeServiceMapper.getSql3(userid); 
                    taskStatus = getActivityDisplayByUserIdNewCustomizeServiceMapper.getSql4(id, userid); 
                    taskOnePromptStatus = getActivityDisplayByUserIdNewCustomizeServiceMapper.getSql5(id, userid); 
                    headStatus = Buildins.function().listHead(taskStatus); 
                } else if (Buildins.function().equals(_it0, IsUseEnumEnum.FIELD_0)) {
                    newMaterialList.param = getActivityDisplayByUserIdNewCustomizeServiceMapper.getSql6(id, userid); 
                    threeTaskStatusList = getActivityDisplayByUserIdNewCustomizeServiceMapper.getSql7(id, userid); 
                } else {
                } 

            } 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("登录活动页任务清单userid：")).append(Buildins.function().toString(userid)).append(Buildins.function().toString("，")).append(Buildins.function().toString(JacksonUtils.toJson(newMaterialList.param))).toString()));
            newMap = Buildins.function().newWithInitiation(new HashMap<String, Object>(), _map1 -> {
    _map1.put("materialList", Buildins.function().clone(newMaterialList.param));
} ); 
            for (Long index1 = 0L; index1 < details.size(); index1++) {
                SoundTaskDetailConfigEntity item1 = details.get(index1.intValue());
                Buildins.function().mapPut(newMap, item1.taskCode, item1.taskText);
            } 

            Buildins.function().mapPut(newMap, "id", new BigDecimal(id));
            if ((Buildins.function().length(taskStatus).compareTo(0L) > 0)) {
                Buildins.function().mapPut(newMap, "taskStatus", Buildins.function().listHead(taskStatus));
            } else {
            } 

            if ((Buildins.function().length(taskOnePromptStatus).compareTo(0L) > 0)) {
                Buildins.function().mapPut(newMap, "taskOnePromptStatus", Buildins.function().listHead(taskOnePromptStatus));
            } else {
            } 

            if ((Buildins.function().length(threeTaskStatusList).compareTo(0L) > 0)) {
                Buildins.function().mapPut(newMap, "threeTaskStatus", Buildins.function().listHead(threeTaskStatusList));
            } else {
            } 

            Buildins.function().mapPut(newMap, "title", item.taskTitle);
            Buildins.function().mapPut(newMap, "pic", item.pic);
            Buildins.function().mapPut(newMap, "totalAmount", item.totalAmount);
            Buildins.function().mapPut(newMap, "order", new BigDecimal(item.sortOrder));
            if (Buildins.function().hasValue(readNum)) {
                Buildins.function().mapPut(newMap, "totalCount", new BigDecimal(readNum.totalCount));
                Buildins.function().mapPut(newMap, "readCount", new BigDecimal(readNum.readCount));
            } else {
            } 

            Buildins.function().add(list, Buildins.function().clone(newMap));
        } 

        result = list; 
        return result;
    } 

}
