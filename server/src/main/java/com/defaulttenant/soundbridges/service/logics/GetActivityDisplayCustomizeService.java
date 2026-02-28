package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundTaskDetailConfigEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D; 
import com.defaulttenant.soundbridges.repository.GetActivityDisplayCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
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
public class GetActivityDisplayCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetActivityDisplayCustomizeServiceMapper getActivityDisplayCustomizeServiceMapper;

    public List<Map<String, Object>> getActivityDisplay() {
        List<AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32> activityList = new ArrayList<>();
        List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D> list = new ArrayList<>();
        Map<String, List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D>> groupByList = new HashMap<>();
        List<String> keyList = new ArrayList<>();
        List<AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D> variable1 = new ArrayList<>();
        List<SoundTaskDetailConfigEntity> detailConfigList = new ArrayList<>();
        Map<String, Object> detailMap = new HashMap<>();
        AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D variable2 = new AnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D();
        Long activityId = 0L;
        List<Map<String, Object>> result = new ArrayList<>();
        activityId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("followActivityId"), Long.class); 
        activityList = getActivityDisplayCustomizeServiceMapper.getAnonymousStructure_209C26CB6D7D2328C933E2D41C590C32(activityId); 
        for (Long index = 0L; index < activityList.size(); index++) {
            AnonymousStructure_209C26CB6D7D2328C933E2D41C590C32 item = activityList.get(index.intValue());
            list = getActivityDisplayCustomizeServiceMapper.getAnonymousStructure_7AEE9C28D2D048A9C8BFB41386DB5A9D(item); 
            groupByList = Buildins.function().listGroupBy(list, (item1) -> item1.soundTaskConfig.taskTitle); 
            keyList = Buildins.function().mapKeys(groupByList); 
            for (Long index1 = 0L; index1 < keyList.size(); index1++) {
                String item1 = keyList.get(index1.intValue());
                variable1 = Buildins.function().mapGet(groupByList, item1); 
                detailConfigList = Buildins.function().listTransform(variable1, (item2) -> item2.soundTaskDetailConfig); 
                detailMap = Buildins.function().listToMap(detailConfigList, (item2) -> item2.taskCode, (item2) -> item2.taskText); 
                Buildins.function().mapPut(detailMap, "title", item1);
                variable2 = Buildins.function().get(variable1, 0L); 
                Buildins.function().mapPut(detailMap, "pic", variable2.soundTaskConfig.pic);
                Buildins.function().mapPut(detailMap, "totalAmount", variable2.soundTaskConfig.totalAmount);
                Buildins.function().mapPut(detailMap, "order", new BigDecimal(variable2.soundTaskConfig.sortOrder));
                Buildins.function().add(result, Buildins.function().clone(detailMap));
            } 

        } 

        return result;
    } 

}
