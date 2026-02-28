package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.ActivityStatisticsEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4CE4A75C00CD57D1FFC5E3C3FEA02431; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadActivityStatisticsPageTableViewCo1CustomizeServiceMapper; 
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
public class LoadActivityStatisticsPageTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadActivityStatisticsPageTableViewCo1CustomizeServiceMapper loadActivityStatisticsPageTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_4CE4A75C00CD57D1FFC5E3C3FEA02431 loadActivityStatisticsPageTableViewCo1(Long page, Long size, String sort, String order, ActivityStatisticsEntity filter) {
        AnonymousStructure_4CE4A75C00CD57D1FFC5E3C3FEA02431 result = new AnonymousStructure_4CE4A75C00CD57D1FFC5E3C3FEA02431();
        result = Buildins.function().createListPage(loadActivityStatisticsPageTableViewCo1CustomizeServiceMapper.getAnonymousStructure_DB11DB070E59CA3CF50863F28883D060(filter, page, size, getTableField("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060", sort), order), loadActivityStatisticsPageTableViewCo1CustomizeServiceMapper.countAnonymousStructure_DB11DB070E59CA3CF50863F28883D060(filter, page, size, getTableField("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060", sort), order).intValue(), AnonymousStructure_4CE4A75C00CD57D1FFC5E3C3FEA02431.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadActivityStatisticsPageTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.id", "`activity_statistics`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.createdTime", "`activity_statistics`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.updatedTime", "`activity_statistics`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.createdBy", "`activity_statistics`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.updatedBy", "`activity_statistics`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.statisticDate", "`activity_statistics`.`statistic_date`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.statisticsBeginTime", "`activity_statistics`.`statistics_begin_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.statisticsEndTime", "`activity_statistics`.`statistics_end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.activityParticipantNum", "`activity_statistics`.`activity_participant_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.completedNum20", "`activity_statistics`.`completed_num20`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.rewardsIssuedCount8", "`activity_statistics`.`rewards_issued_count8`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.completedNum70", "`activity_statistics`.`completed_num70`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.rewardsIssuedCount20", "`activity_statistics`.`rewards_issued_count20`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.completedNum170", "`activity_statistics`.`completed_num170`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.rewardsIssuedCount40", "`activity_statistics`.`rewards_issued_count40`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.modelTrainingStartNum", "`activity_statistics`.`model_training_start_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.modelTrainingCompletedNum", "`activity_statistics`.`model_training_completed_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.taskOnlockNum2", "`activity_statistics`.`task_onlock_num2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.taskCompletedNum2", "`activity_statistics`.`task_completed_num2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.taskRewardIssuedCount2", "`activity_statistics`.`task_reward_issued_count2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingGenerationUserNum", "`activity_statistics`.`blessing_generation_user_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingGenerationCount", "`activity_statistics`.`blessing_generation_count`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingShareUserNum", "`activity_statistics`.`blessing_share_user_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingShareCount", "`activity_statistics`.`blessing_share_count`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingCheckCount", "`activity_statistics`.`blessing_check_count`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.inviterUserNum", "`activity_statistics`.`inviter_user_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.invitationSentCount", "`activity_statistics`.`invitation_sent_count`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.inviterRegisteredNum", "`activity_statistics`.`inviter_registered_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.inviterUnfinishedNum", "`activity_statistics`.`inviter_unfinished_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.inviterFinishedNum", "`activity_statistics`.`inviter_finished_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.inviterRewardCount10", "`activity_statistics`.`inviter_reward_count10`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.activityStatisticsType", "`activity_statistics`.`activity_statistics_type`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempGenerateCount1", "`activity_statistics`.`blessing_temp_generate_count1`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempShareCount1", "`activity_statistics`.`blessing_temp_share_count1`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempGenerateCount2", "`activity_statistics`.`blessing_temp_generate_count2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempShareCount2", "`activity_statistics`.`blessing_temp_share_count2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempGenerateCount3", "`activity_statistics`.`blessing_temp_generate_count3`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempShareCount3", "`activity_statistics`.`blessing_temp_share_count3`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempGenerateCoun4", "`activity_statistics`.`blessing_temp_generate_coun4`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempShareCount4", "`activity_statistics`.`blessing_temp_share_count4`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempGenerateCount5", "`activity_statistics`.`blessing_temp_generate_count5`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempShareCount5", "`activity_statistics`.`blessing_temp_share_count5`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempGenerateCount6", "`activity_statistics`.`blessing_temp_generate_count6`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempShareCount6", "`activity_statistics`.`blessing_temp_share_count6`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempGenerateCount7", "`activity_statistics`.`blessing_temp_generate_count7`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempShareCount7", "`activity_statistics`.`blessing_temp_share_count7`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempGenerateCount8", "`activity_statistics`.`blessing_temp_generate_count8`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatistics.blessingTempShareCount8", "`activity_statistics`.`blessing_temp_share_count8`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("id", "`activity_statistics`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("createdTime", "`activity_statistics`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("updatedTime", "`activity_statistics`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("createdBy", "`activity_statistics`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("updatedBy", "`activity_statistics`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("statisticDate", "`activity_statistics`.`statistic_date`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("statisticsBeginTime", "`activity_statistics`.`statistics_begin_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("statisticsEndTime", "`activity_statistics`.`statistics_end_time`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityParticipantNum", "`activity_statistics`.`activity_participant_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("completedNum20", "`activity_statistics`.`completed_num20`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("rewardsIssuedCount8", "`activity_statistics`.`rewards_issued_count8`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("completedNum70", "`activity_statistics`.`completed_num70`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("rewardsIssuedCount20", "`activity_statistics`.`rewards_issued_count20`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("completedNum170", "`activity_statistics`.`completed_num170`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("rewardsIssuedCount40", "`activity_statistics`.`rewards_issued_count40`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("modelTrainingStartNum", "`activity_statistics`.`model_training_start_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("modelTrainingCompletedNum", "`activity_statistics`.`model_training_completed_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("taskOnlockNum2", "`activity_statistics`.`task_onlock_num2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("taskCompletedNum2", "`activity_statistics`.`task_completed_num2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("taskRewardIssuedCount2", "`activity_statistics`.`task_reward_issued_count2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingGenerationUserNum", "`activity_statistics`.`blessing_generation_user_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingGenerationCount", "`activity_statistics`.`blessing_generation_count`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingShareUserNum", "`activity_statistics`.`blessing_share_user_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingShareCount", "`activity_statistics`.`blessing_share_count`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingCheckCount", "`activity_statistics`.`blessing_check_count`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("inviterUserNum", "`activity_statistics`.`inviter_user_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("invitationSentCount", "`activity_statistics`.`invitation_sent_count`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("inviterRegisteredNum", "`activity_statistics`.`inviter_registered_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("inviterUnfinishedNum", "`activity_statistics`.`inviter_unfinished_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("inviterFinishedNum", "`activity_statistics`.`inviter_finished_num`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("inviterRewardCount10", "`activity_statistics`.`inviter_reward_count10`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("activityStatisticsType", "`activity_statistics`.`activity_statistics_type`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempGenerateCount1", "`activity_statistics`.`blessing_temp_generate_count1`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempShareCount1", "`activity_statistics`.`blessing_temp_share_count1`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempGenerateCount2", "`activity_statistics`.`blessing_temp_generate_count2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempShareCount2", "`activity_statistics`.`blessing_temp_share_count2`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempGenerateCount3", "`activity_statistics`.`blessing_temp_generate_count3`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempShareCount3", "`activity_statistics`.`blessing_temp_share_count3`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempGenerateCoun4", "`activity_statistics`.`blessing_temp_generate_coun4`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempShareCount4", "`activity_statistics`.`blessing_temp_share_count4`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempGenerateCount5", "`activity_statistics`.`blessing_temp_generate_count5`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempShareCount5", "`activity_statistics`.`blessing_temp_share_count5`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempGenerateCount6", "`activity_statistics`.`blessing_temp_generate_count6`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempShareCount6", "`activity_statistics`.`blessing_temp_share_count6`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempGenerateCount7", "`activity_statistics`.`blessing_temp_generate_count7`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempShareCount7", "`activity_statistics`.`blessing_temp_share_count7`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempGenerateCount8", "`activity_statistics`.`blessing_temp_generate_count8`");
        orderByParamToColumnMap.get("AnonymousStructure_DB11DB070E59CA3CF50863F28883D060").put("blessingTempShareCount8", "`activity_statistics`.`blessing_temp_share_count8`");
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
