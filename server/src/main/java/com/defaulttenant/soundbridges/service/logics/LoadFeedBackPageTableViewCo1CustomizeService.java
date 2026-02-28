package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.FeedBackEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5718DCEDF97D75F62E4C05B695757BF7; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_91DDAE98405A8AC0139A689F9958421E; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.UrlDecodeDemoService; 
import com.defaulttenant.soundbridges.repository.LoadFeedBackPageTableViewCo1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadFeedBackPageTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadFeedBackPageTableViewCo1CustomizeServiceMapper loadFeedBackPageTableViewCo1CustomizeServiceMapper;

    @Autowired
    private UrlDecodeDemoService urlDecodeDemoService;

    public AnonymousStructure_5718DCEDF97D75F62E4C05B695757BF7 loadFeedBackPageTableViewCo1(Long page, Long size, String sort, String order, FeedBackEntity filter) {
        List<AnonymousStructure_91DDAE98405A8AC0139A689F9958421E> feedBackList = new ArrayList<>();
        AnonymousStructure_5718DCEDF97D75F62E4C05B695757BF7 result = new AnonymousStructure_5718DCEDF97D75F62E4C05B695757BF7();
        feedBackList = loadFeedBackPageTableViewCo1CustomizeServiceMapper.getAnonymousStructure_91DDAE98405A8AC0139A689F9958421E(filter, getTableField("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E", sort), order); 
        for (Long index = 0L; index < feedBackList.size(); index++) {
            AnonymousStructure_91DDAE98405A8AC0139A689F9958421E item = feedBackList.get(index.intValue());
            item.feedBack.opinion = urlDecodeDemoService.urlDecodeDemo(item.feedBack.opinion); 
        } 

        result = Buildins.function().paginateList(feedBackList, page, size, AnonymousStructure_5718DCEDF97D75F62E4C05B695757BF7.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadFeedBackPageTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.id", "`feed_back`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.createdTime", "`feed_back`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.updatedTime", "`feed_back`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.createdBy", "`feed_back`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.updatedBy", "`feed_back`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.userId", "`feed_back`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.questionType", "`feed_back`.`question_type`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.opinion", "`feed_back`.`opinion`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("feedBack.img", "`feed_back`.`img`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("id", "`feed_back`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("createdTime", "`feed_back`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("updatedTime", "`feed_back`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("createdBy", "`feed_back`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("updatedBy", "`feed_back`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("userId", "`feed_back`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("questionType", "`feed_back`.`question_type`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("opinion", "`feed_back`.`opinion`");
        orderByParamToColumnMap.get("AnonymousStructure_91DDAE98405A8AC0139A689F9958421E").put("img", "`feed_back`.`img`");
    } 

    private String getTableField(String structureName, String propertyName) {
        if (null == structureName || null == propertyName || null == orderByParamToColumnMap.get(structureName) || "".equals(propertyName)) {
            return null;
        } 

        if (null == orderByParamToColumnMap.get(structureName).get(propertyName)) {
            throw new HttpCodeException(404, "排序参数{" + propertyName + "}不存在"); 
        } 

        return orderByParamToColumnMap.get(structureName).get(propertyName);
    } 

    private <T> T getObjectTableField(String structureName, T obj, List<String> fieldNames) {
        try {
            T cloneObj = Buildins.function().clone(obj); 
            for (String fieldRef : fieldNames) {
                String[] fieldNameSplit = fieldRef.split("\\."); 
                Field field = obj.getClass().getDeclaredField(fieldNameSplit[0]); 
                Object fieldObject = cloneObj; 
                for (int fieldIndex = 1; fieldIndex < fieldNameSplit.length; fieldIndex++) {
                    fieldObject = field.get(fieldObject); 
                    field = field.getType().getDeclaredField(fieldNameSplit[fieldIndex]); 
                } 
                field.set(fieldObject, getTableField(structureName, String.valueOf(field.get(fieldObject))));
            } 
            return cloneObj;
        } catch (Exception e) {
            throw new HttpCodeException("500", e); 
        } 
    } 

}
