package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8204A5604FF5F60A0FA405EF1FFC2BE9; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D604088C3096F8F6545B2990C573BF7C; 
import com.defaulttenant.soundbridges.repository.GetTaskProgressCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.fasterxml.jackson.core.type.TypeReference; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetTaskProgressCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private GetTaskProgressCustomizeServiceMapper getTaskProgressCustomizeServiceMapper;

    public List<Map<String, Object>> getTaskProgress() {
        String userid = "";
        List<AnonymousStructure_8204A5604FF5F60A0FA405EF1FFC2BE9> taskList = new ArrayList<>();
        LambdaParamWrapper<List<AnonymousStructure_D604088C3096F8F6545B2990C573BF7C>> childList = new LambdaParamWrapper<>(new ArrayList<>());
        Long taskId = 0L;
        String itemStr = "";
        Map<String, String> newMap = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();
        List<String> keys = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        Long activityId = 0L;
        List<Map<String, Object>> result = new ArrayList<>();
        userid = GlobalContext.getSessionVariable().currentUser.userId; 
        activityId = Buildins.function().convert(naslConfigurationComponent.getCustomConfig("followActivityId"), Long.class); 
        taskList = getTaskProgressCustomizeServiceMapper.getSql1(activityId, userid); 
        for (Long index = 0L; index < taskList.size(); index++) {
            AnonymousStructure_8204A5604FF5F60A0FA405EF1FFC2BE9 item = taskList.get(index.intValue());
            Buildins.function().clear(map, "deep");
            taskId = item.taskId; 
            itemStr = JacksonUtils.toJson(item); 
            newMap = JacksonUtils.fromJson(itemStr, new TypeReference<Map<String, String>>() {
} ); 
            keys = Buildins.function().mapKeys(newMap); 
            if ((item.total.compareTo(1L) > 0)) {
                childList.param = getTaskProgressCustomizeServiceMapper.getSql2(userid, taskId); 
                map = Buildins.function().newWithInitiation(new HashMap<String, Object>(), _map1 -> {
    _map1.put("child", childList.param);
} ); 
            } else {
            } 

            for (Long index1 = 0L; index1 < keys.size(); index1++) {
                String item1 = keys.get(index1.intValue());
                Buildins.function().mapPut(map, item1, Buildins.function().mapGet(newMap, item1));
            } 

            Buildins.function().add(list, Buildins.function().clone(map));
        } 

        result = list; 
        return result;
    } 

}
