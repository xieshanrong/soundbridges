package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_50BD4ABEFC50B2E9F29E486DDB8C03D5; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6A327733266B36A105D4C97608CF014B; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7C426F848C99F16B6AE600332D24A7E9; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF; 
import com.defaulttenant.soundbridges.repository.GetCateContent_ytCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.util.ArrayList; 
import java.util.LinkedHashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 
import org.springframework.util.ReflectionUtils; 

@Service
public class GetCateContent_ytCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetCateContent_ytCustomizeServiceMapper getCateContent_ytCustomizeServiceMapper;

    public List<AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB> getCateContent_yt(Long categoryId, String activityType) {
        if (activityType == null) {
            activityType = "0"; 
        } 

        List<AnonymousStructure_50BD4ABEFC50B2E9F29E486DDB8C03D5> list = new ArrayList<>();
        String userId = "";
        List<AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF> activitiesAndMaterials = new ArrayList<>();
        List<Long> readingMaterialCategoryIdList = new ArrayList<>();
        List<AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB> result = new ArrayList<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getCateContent_yt---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",categoryId:")).append(Buildins.function().toString(categoryId)).append(Buildins.function().toString(".activityType:")).append(Buildins.function().toString(activityType)).toString()));
        userId = GlobalContext.getSessionVariable().currentUser.userId; 
        if ((Buildins.function().hasValue(activityType) && (Buildins.function().equals(activityType, "1")))) {
            activitiesAndMaterials = getCateContent_ytCustomizeServiceMapper.getAnonymousStructure_C28EA652552D149CCF9D0156E3E130EF(GlobalContext.getSessionVariable().currentUser); 
            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getCateContent_yt---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",activitiesAndMaterials:")).append(Buildins.function().toString(activitiesAndMaterials)).toString()));
            if (Buildins.function().hasValue(activitiesAndMaterials)) {
                for (Long index = 0L; index < activitiesAndMaterials.size(); index++) {
                    AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF item = activitiesAndMaterials.get(index.intValue());
                    Buildins.function().add(readingMaterialCategoryIdList, item.readingMaterialCategory.id);
                } 

                list = getCateContent_ytCustomizeServiceMapper.getSql1(GlobalContext.getSessionVariable().currentUser, readingMaterialCategoryIdList); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getCateContent_yt---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",list:")).append(Buildins.function().toString(list)).toString()));
            } else {
            } 

        } else {
            list = getCateContent_ytCustomizeServiceMapper.getSql2(userId, categoryId); 
        } 

        for (Long index = 0L; index < list.size(); index++) {
            LambdaParamWrapper<AnonymousStructure_50BD4ABEFC50B2E9F29E486DDB8C03D5> item = new LambdaParamWrapper<>(list.get(index.intValue()));
            Buildins.function().add(result, Buildins.function().newWithInitiation(new AnonymousStructure_6CCBA04E19AACFE3111EFEC947CAC3CB(), _bean1 -> {
    _bean1.materialDetail = Buildins.function().newWithInitiation(new AnonymousStructure_6A327733266B36A105D4C97608CF014B(), _bean2 -> {
    _bean2.updatedTime = item.param.updated_timeupdated_time; 
    _bean2.category_id = item.param.categoryId; 
    _bean2.id = item.param.materialDetailId; 
    _bean2.content = item.param.content; 
    _bean2.pinyin = item.param.pinyin; 
} ); 
    _bean1.materialRecordFrequency = Buildins.function().newWithInitiation(new AnonymousStructure_7C426F848C99F16B6AE600332D24A7E9(), _bean2 -> {
    _bean2.id = item.param.materialRecordFrequencyId; 
    _bean2.frequency = item.param.frequency; 
    _bean2.userId = item.param.userId; 
    _bean2.recordDuration = item.param.recordDuration; 
    _bean2.updatedTime = item.param.updatedTime; 
    _bean2.highestScore = item.param.highestScore; 
    _bean2.reread = item.param.reread; 
} ); 
} ));
        } 

        return result;
    } 

    public void getCateContent_ytValidateDefaultValue(Object ext) throws Exception {
        try {
            Field activityType = ReflectionUtils.findField(ext.getClass(), "activityType");
            if (activityType != null) {
                ReflectionUtils.makeAccessible(activityType);
                if (ReflectionUtils.getField(activityType, ext) == null) {
                    ReflectionUtils.setField(activityType, ext, "0");
                } 

            } 

        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set default value error", e);
            throw e; 
        } 
    } 

    public Map<String, Object> getCateContent_ytValidateRestDefaultValue(Long categoryId, String activityType) throws Exception {
        Map<String, Object> elements = new LinkedHashMap<>();
        try {
            elements.put("categoryId", categoryId);
            if (activityType == null) {
                activityType = "0"; 
            } 

            elements.put("activityType", activityType);
        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set rest default value error", e);
            throw e; 
        } 
        return elements;
    } 

}
