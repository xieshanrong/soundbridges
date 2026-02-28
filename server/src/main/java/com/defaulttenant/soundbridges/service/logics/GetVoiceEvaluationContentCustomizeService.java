package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.MaterialDetailEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF; 
import com.defaulttenant.soundbridges.repository.GetVoiceEvaluationContentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.LinkedHashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 
import org.springframework.util.ReflectionUtils; 

@Service
public class GetVoiceEvaluationContentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVoiceEvaluationContentCustomizeServiceMapper getVoiceEvaluationContentCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    public Map<String, Object> getVoiceEvaluationContent(String materialTypeId, String activityType) {
        if (activityType == null) {
            activityType = "0"; 
        } 

        Long ReadingMaterialCategoryId = 0L;
        List<AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E> MaterialDetailList = new ArrayList<>();
        MaterialDetailEntity MaterialDetail = new MaterialDetailEntity();
        Long state = 0L;
        String errorSign = "";
        String batchUpdateList = "";
        List<AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF> activitiesAndMaterials = new ArrayList<>();
        List<Long> readingMaterialCategoryIdList = new ArrayList<>();
        List<Long> readingMaterialCategoryIdList1 = new ArrayList<>();
        Map<String, Object> result = new HashMap<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getVoiceEvaluationContent---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",materialTypeId:")).append(Buildins.function().toString(materialTypeId)).toString()));
        if (Buildins.function().hasValue(materialTypeId)) {
            ReadingMaterialCategoryId = getVoiceEvaluationContentCustomizeServiceMapper.getSql1(GlobalContext.getSessionVariable().currentUser, materialTypeId); 
        } else {
            ReadingMaterialCategoryId = Buildins.function().fromString(naslConfigurationComponent.getCustomConfig("task1MaterialId"), Long.class); 
        } 

        if (Buildins.function().hasValue(ReadingMaterialCategoryId)) {
        } else {
            Buildins.function().mapPut(result, "code", "-2");
            Buildins.function().mapPut(result, "msg", "查无跟读材料Id数据,入参错误！");
            return result;
        } 

        if ((Buildins.function().hasValue(activityType) && (Buildins.function().equals(activityType, "1")))) {
            activitiesAndMaterials = getVoiceEvaluationContentCustomizeServiceMapper.getAnonymousStructure_C28EA652552D149CCF9D0156E3E130EF(GlobalContext.getSessionVariable().currentUser); 
            if (Buildins.function().hasValue(activitiesAndMaterials)) {
                for (Long index = 0L; index < activitiesAndMaterials.size(); index++) {
                    AnonymousStructure_C28EA652552D149CCF9D0156E3E130EF item = activitiesAndMaterials.get(index.intValue());
                    Buildins.function().add(readingMaterialCategoryIdList, item.readingMaterialCategory.id);
                } 

                MaterialDetailList = getVoiceEvaluationContentCustomizeServiceMapper.getSql2(GlobalContext.getSessionVariable().currentUser, readingMaterialCategoryIdList); 
            } else {
            } 

        } else {
            MaterialDetailList = getVoiceEvaluationContentCustomizeServiceMapper.getSql3(GlobalContext.getSessionVariable().currentUser, ReadingMaterialCategoryId); 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getVoiceEvaluationContent---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString(",ReadingMaterialCategoryId :")).append(Buildins.function().toString(ReadingMaterialCategoryId)).append(Buildins.function().toString(",MaterialDetailList:")).append(Buildins.function().toString(MaterialDetailList)).toString()));
        if (((Buildins.function().notEquals(MaterialDetailList, null)) && (Buildins.function().length(MaterialDetailList).compareTo(0L) > 0))) {
            for (Long index = 0L; index < MaterialDetailList.size(); index++) {
                AnonymousStructure_8B6CA316711A3CA5994DD42DC56E475E item = MaterialDetailList.get(index.intValue());
                if (Buildins.function().hasValue(item.cid)) {
                } else {
                    state = index; 
                    MaterialDetail.materialName = item.materialName; 
                    MaterialDetail.category_id = item.category_id; 
                    MaterialDetail.content = item.content; 
                    MaterialDetail.pinyin = item.pinyin; 
                    MaterialDetail.createdTime = item.bcreatedTime; 
                    MaterialDetail.id = item.bid; 

                    if (Buildins.function().hasValue(item.cid)) {
                        errorSign = "1"; 
                    } else {
                    } 

                    break; 
                } 

            } 

            LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString(" getVoiceEvaluationContent---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，MaterialDetail:")).append(Buildins.function().toString(MaterialDetail)).toString()));
            if (((Buildins.function().equals(MaterialDetail, null)) || (Buildins.function().equals(MaterialDetail.id, null)))) {
                Buildins.function().mapPut(result, "code", new BigDecimal(2L));
                Buildins.function().mapPut(result, "msg", "已经读完整本材料！");
                Buildins.function().mapPut(result, "readingMaterialCategoryId", new BigDecimal(ReadingMaterialCategoryId));
            } else {
{
                    String _it0 = errorSign;
                    if (Buildins.function().equals(_it0, "2")) {
                        Buildins.function().mapPut(result, "code", new BigDecimal(3L));
                        Buildins.function().mapPut(result, "msg", "音频质量问题:静音过多需要重读，或发音质量过低需要重读");
                    } else {
                        if ((Buildins.function().equals(state, 0L))) {
                            Buildins.function().mapPut(result, "code", new BigDecimal(0L));
                            Buildins.function().mapPut(result, "msg", "材料未开始读");
                        } else {
                            Buildins.function().mapPut(result, "code", new BigDecimal(1L));
                            Buildins.function().mapPut(result, "msg", "材料跟读中");
                        } 

                    } 

                } 
                Buildins.function().mapPut(result, "materialDetailId", new BigDecimal(MaterialDetail.id));
                Buildins.function().mapPut(result, "readingMaterialCategoryId", new BigDecimal(ReadingMaterialCategoryId));
            } 

        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "查无数据！");
            return result;
        } 

        return result;
    } 

    public void getVoiceEvaluationContentValidateDefaultValue(Object ext) throws Exception {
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

    public Map<String, Object> getVoiceEvaluationContentValidateRestDefaultValue(String materialTypeId, String activityType) throws Exception {
        Map<String, Object> elements = new LinkedHashMap<>();
        try {
            elements.put("materialTypeId", materialTypeId);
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
