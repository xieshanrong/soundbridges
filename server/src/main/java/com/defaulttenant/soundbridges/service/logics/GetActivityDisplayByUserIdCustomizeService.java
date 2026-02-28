package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundActivityEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskConfigEntity; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.IsUseEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D; 
import com.defaulttenant.soundbridges.repository.GetActivityDisplayByUserIdCustomizeServiceMapper; 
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
public class GetActivityDisplayByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetActivityDisplayByUserIdCustomizeServiceMapper getActivityDisplayByUserIdCustomizeServiceMapper;

    public List<Map<String, Object>> getActivityDisplayByUserId() {
        List<SoundActivityEntity> activityList = new ArrayList<>();
        Map<String, List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D>> groupByList = new HashMap<>();
        String userid = "";
        List<SoundTaskConfigEntity> taskList = new ArrayList<>();
        List<SoundTaskDetailConfigEntity> details = new ArrayList<>();
        SoundActivityEntity head = new SoundActivityEntity();
        List<Map<String, Object>> list = new ArrayList<>();
        LambdaParamWrapper<List<AnonymousStructure_450EF74AA94BEA80E42E1BC965CA39A1>> newMaterialList = new LambdaParamWrapper<>(new ArrayList<>());
        Map<String, Object> newMap = new HashMap<>();
        Long id = 0L;
        List<String> taskStatus = new ArrayList<>();
        List<Map<String, Object>> result = new ArrayList<>();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("登录活动页任务清单userid：")).append(Buildins.function().toString(userid)).toString()));
        activityList = Buildins.function().listTransform(getActivityDisplayByUserIdCustomizeServiceMapper.getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(), (item) -> item.soundActivity); 
        if ((Buildins.function().length(activityList).compareTo(0L) > 0)) {
            head = Buildins.function().get(activityList, 0L); 
            taskList = Buildins.function().listTransform(getActivityDisplayByUserIdCustomizeServiceMapper.getAnonymousStructure_09225BA22E511F711273769FF96852D8(head), (item1) -> item1.soundTaskConfig); 
        } else {
        } 

        for (Long index = 0L; index < taskList.size(); index++) {
            SoundTaskConfigEntity item = taskList.get(index.intValue());
            Buildins.function().clear(newMaterialList.param, "deep");
            id = item.id; 
            taskStatus = getActivityDisplayByUserIdCustomizeServiceMapper.getSql1(id, userid); 
            details = Buildins.function().listTransform(getActivityDisplayByUserIdCustomizeServiceMapper.getAnonymousStructure_9166C3AC04B619CF2E1D62BCBD315991(item), (item1) -> item1.soundTaskDetailConfig); 
{
                IsUseEnumEnum _it0 = item.isPersonal;
                if (Buildins.function().equals(_it0, IsUseEnumEnum.FIELD_1)) {
                    newMaterialList.param = getActivityDisplayByUserIdCustomizeServiceMapper.getSql2(id, userid); 
                } else if (Buildins.function().equals(_it0, IsUseEnumEnum.FIELD_0)) {
                    newMaterialList.param = getActivityDisplayByUserIdCustomizeServiceMapper.getSql3(id, userid); 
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
            Buildins.function().mapPut(newMap, "taskStatus", Buildins.function().listHead(taskStatus));
            Buildins.function().mapPut(newMap, "title", item.taskTitle);
            Buildins.function().mapPut(newMap, "pic", item.pic);
            Buildins.function().mapPut(newMap, "totalAmount", item.totalAmount);
            Buildins.function().mapPut(newMap, "order", new BigDecimal(item.sortOrder));
            Buildins.function().add(list, Buildins.function().clone(newMap));
        } 

        result = list; 
        return result;
    } 

}
