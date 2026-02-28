package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4FB1C550F4EB79CD4253C3FD98EFE309; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadReportResultsMainTableViewCo1CustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.lang.reflect.Field; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadReportResultsMainTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadReportResultsMainTableViewCo1CustomizeServiceMapper loadReportResultsMainTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_4FB1C550F4EB79CD4253C3FD98EFE309 loadReportResultsMainTableViewCo1(Long page, Long size, String sort, String order, ReportResultsMainEntity filter) {
        AnonymousStructure_4FB1C550F4EB79CD4253C3FD98EFE309 result = new AnonymousStructure_4FB1C550F4EB79CD4253C3FD98EFE309();
        result = Buildins.function().createListPage(loadReportResultsMainTableViewCo1CustomizeServiceMapper.getAnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1(filter, page, size, getTableField("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1", sort), order), loadReportResultsMainTableViewCo1CustomizeServiceMapper.countAnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1(filter, page, size, getTableField("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1", sort), order).intValue(), AnonymousStructure_4FB1C550F4EB79CD4253C3FD98EFE309.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadReportResultsMainTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.id", "`report_results_main`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.createdTime", "`report_results_main`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.updatedTime", "`report_results_main`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.createdBy", "`report_results_main`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.updatedBy", "`report_results_main`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.status", "`report_results_main`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.total_chars", "`report_results_main`.`total_chars`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.type", "`report_results_main`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.user_id", "`report_results_main`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.readingMaterialCategoryId", "`report_results_main`.`reading_material_category_id`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.name", "`report_results_main`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportResultsMain.reportScore", "`report_results_main`.`report_score`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("id", "`report_results_main`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("createdTime", "`report_results_main`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("updatedTime", "`report_results_main`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("createdBy", "`report_results_main`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("updatedBy", "`report_results_main`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("status", "`report_results_main`.`status`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("total_chars", "`report_results_main`.`total_chars`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("type", "`report_results_main`.`type`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("user_id", "`report_results_main`.`user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("readingMaterialCategoryId", "`report_results_main`.`reading_material_category_id`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("name", "`report_results_main`.`name`");
        orderByParamToColumnMap.get("AnonymousStructure_EF54AFB596DC040FB9C1E3658EC463C1").put("reportScore", "`report_results_main`.`report_score`");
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
