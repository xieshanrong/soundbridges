package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainWorstCasesEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5BD6634EDDB5DFC0437F1973E75C42C6; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadReportResultsMainWorstCasesTableViewCo1CustomizeServiceMapper; 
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
public class LoadReportResultsMainWorstCasesTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadReportResultsMainWorstCasesTableViewCo1CustomizeServiceMapper loadReportResultsMainWorstCasesTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_5BD6634EDDB5DFC0437F1973E75C42C6 loadReportResultsMainWorstCasesTableViewCo1(Long page, Long size, String sort, String order, ReportResultsMainWorstCasesEntity filter) {
        AnonymousStructure_5BD6634EDDB5DFC0437F1973E75C42C6 result = new AnonymousStructure_5BD6634EDDB5DFC0437F1973E75C42C6();
        result = Buildins.function().createListPage(loadReportResultsMainWorstCasesTableViewCo1CustomizeServiceMapper.getAnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5(filter, page, size, getTableField("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5", sort), order), loadReportResultsMainWorstCasesTableViewCo1CustomizeServiceMapper.countAnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5(filter, page, size, getTableField("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5", sort), order).intValue(), AnonymousStructure_5BD6634EDDB5DFC0437F1973E75C42C6.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadReportResultsMainWorstCasesTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.id", "`report_results_main_worst_cases`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.createdTime", "`report_results_main_worst_cases`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.updatedTime", "`report_results_main_worst_cases`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.createdBy", "`report_results_main_worst_cases`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.updatedBy", "`report_results_main_worst_cases`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.reportResultsMainId", "`report_results_main_worst_cases`.`report_results_main_id`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.dimension", "`report_results_main_worst_cases`.`dimension`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.description", "`report_results_main_worst_cases`.`description`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.score", "`report_results_main_worst_cases`.`score`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.char1", "`report_results_main_worst_cases`.`char1`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.target", "`report_results_main_worst_cases`.`target`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.recognized", "`report_results_main_worst_cases`.`recognized`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.file1", "`report_results_main_worst_cases`.`file1`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.text", "`report_results_main_worst_cases`.`text`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.recognized_text", "`report_results_main_worst_cases`.`recognized_text`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.char_index", "`report_results_main_worst_cases`.`char_index`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.voiceEvaluationDetailedId", "`report_results_main_worst_cases`.`voice_evaluation_detailed_id`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainWorstCases.descriptionAI", "`report_results_main_worst_cases`.`description_a_i`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("id", "`report_results_main_worst_cases`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("createdTime", "`report_results_main_worst_cases`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("updatedTime", "`report_results_main_worst_cases`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("createdBy", "`report_results_main_worst_cases`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("updatedBy", "`report_results_main_worst_cases`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("reportResultsMainId", "`report_results_main_worst_cases`.`report_results_main_id`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("dimension", "`report_results_main_worst_cases`.`dimension`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("description", "`report_results_main_worst_cases`.`description`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("score", "`report_results_main_worst_cases`.`score`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("char1", "`report_results_main_worst_cases`.`char1`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("target", "`report_results_main_worst_cases`.`target`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("recognized", "`report_results_main_worst_cases`.`recognized`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("file1", "`report_results_main_worst_cases`.`file1`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("text", "`report_results_main_worst_cases`.`text`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("recognized_text", "`report_results_main_worst_cases`.`recognized_text`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("char_index", "`report_results_main_worst_cases`.`char_index`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("voiceEvaluationDetailedId", "`report_results_main_worst_cases`.`voice_evaluation_detailed_id`");
        orderByParamToColumnMap.get("AnonymousStructure_40DA0810AE9DE7B6385FF8D294F397D5").put("descriptionAI", "`report_results_main_worst_cases`.`description_a_i`");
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
