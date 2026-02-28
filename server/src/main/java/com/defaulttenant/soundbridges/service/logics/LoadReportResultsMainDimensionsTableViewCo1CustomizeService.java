package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ReportResultsMainDimensionsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_72EA901A2605EDF881CF53AA4DD7B3D8; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadReportResultsMainDimensionsTableViewCo1CustomizeServiceMapper; 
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
public class LoadReportResultsMainDimensionsTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadReportResultsMainDimensionsTableViewCo1CustomizeServiceMapper loadReportResultsMainDimensionsTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_72EA901A2605EDF881CF53AA4DD7B3D8 loadReportResultsMainDimensionsTableViewCo1(Long page, Long size, String sort, String order, ReportResultsMainDimensionsEntity filter) {
        AnonymousStructure_72EA901A2605EDF881CF53AA4DD7B3D8 result = new AnonymousStructure_72EA901A2605EDF881CF53AA4DD7B3D8();
        result = Buildins.function().createListPage(loadReportResultsMainDimensionsTableViewCo1CustomizeServiceMapper.getAnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E(filter, page, size, getTableField("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E", sort), order), loadReportResultsMainDimensionsTableViewCo1CustomizeServiceMapper.countAnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E(filter, page, size, getTableField("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E", sort), order).intValue(), AnonymousStructure_72EA901A2605EDF881CF53AA4DD7B3D8.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadReportResultsMainDimensionsTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.id", "`report_results_main_dimensions`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.createdTime", "`report_results_main_dimensions`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.updatedTime", "`report_results_main_dimensions`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.createdBy", "`report_results_main_dimensions`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.updatedBy", "`report_results_main_dimensions`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.reportResultsMainId", "`report_results_main_dimensions`.`report_results_main_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.normal_count", "`report_results_main_dimensions`.`normal_count`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.normal_avg_score", "`report_results_main_dimensions`.`normal_avg_score`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.deformation_count", "`report_results_main_dimensions`.`deformation_count`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.deformation_avg_score", "`report_results_main_dimensions`.`deformation_avg_score`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.problem_ratio", "`report_results_main_dimensions`.`problem_ratio`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.sort", "`report_results_main_dimensions`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainDimensions.dimension", "`report_results_main_dimensions`.`dimension`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("id", "`report_results_main_dimensions`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("createdTime", "`report_results_main_dimensions`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("updatedTime", "`report_results_main_dimensions`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("createdBy", "`report_results_main_dimensions`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("updatedBy", "`report_results_main_dimensions`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("reportResultsMainId", "`report_results_main_dimensions`.`report_results_main_id`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("normal_count", "`report_results_main_dimensions`.`normal_count`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("normal_avg_score", "`report_results_main_dimensions`.`normal_avg_score`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("deformation_count", "`report_results_main_dimensions`.`deformation_count`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("deformation_avg_score", "`report_results_main_dimensions`.`deformation_avg_score`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("problem_ratio", "`report_results_main_dimensions`.`problem_ratio`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("sort", "`report_results_main_dimensions`.`sort`");
        orderByParamToColumnMap.get("AnonymousStructure_6FA40D55ACB22CE3E4A3D9591B9FAE0E").put("dimension", "`report_results_main_dimensions`.`dimension`");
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
