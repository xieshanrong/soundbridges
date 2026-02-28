package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.InviterRecordEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3C30D9C75AD78D133DDA019B6CA4F5AB; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadInviterRecordTableViewCo1CustomizeServiceMapper; 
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
public class LoadInviterRecordTableViewCo1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadInviterRecordTableViewCo1CustomizeServiceMapper loadInviterRecordTableViewCo1CustomizeServiceMapper;

    public AnonymousStructure_3C30D9C75AD78D133DDA019B6CA4F5AB loadInviterRecordTableViewCo1(Long page, Long size, String sort, String order, InviterRecordEntity filter) {
        AnonymousStructure_3C30D9C75AD78D133DDA019B6CA4F5AB result = new AnonymousStructure_3C30D9C75AD78D133DDA019B6CA4F5AB();
        result = Buildins.function().createListPage(loadInviterRecordTableViewCo1CustomizeServiceMapper.getAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(filter, page, size, getTableField("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3", sort), order), loadInviterRecordTableViewCo1CustomizeServiceMapper.countAnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3(filter, page, size, getTableField("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3", sort), order).intValue(), AnonymousStructure_3C30D9C75AD78D133DDA019B6CA4F5AB.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadInviterRecordTableViewCo1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.id", "`inviter_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.createdTime", "`inviter_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.updatedTime", "`inviter_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.createdBy", "`inviter_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.updatedBy", "`inviter_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.inviterUserId", "`inviter_record`.`inviter_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.inviteeUserId", "`inviter_record`.`invitee_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.code", "`inviter_record`.`code`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.isAnthClaim", "`inviter_record`.`is_anth_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseOneResults", "`inviter_record`.`phase_one_results`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseOneClaim", "`inviter_record`.`phase_one_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseTwoResults", "`inviter_record`.`phase_two_results`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseTwoClaim", "`inviter_record`.`phase_two_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseThreeResults", "`inviter_record`.`phase_three_results`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseThreeClaim", "`inviter_record`.`phase_three_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseOneId", "`inviter_record`.`phase_one_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseTwoId", "`inviter_record`.`phase_two_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseThreeId", "`inviter_record`.`phase_three_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.taskId", "`inviter_record`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseFourResults", "`inviter_record`.`phase_four_results`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseFourIdClaim", "`inviter_record`.`phase_four_id_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.phaseTaskId", "`inviter_record`.`phase_task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterRecord.isUpperLimit", "`inviter_record`.`is_upper_limit`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("id", "`inviter_record`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("createdTime", "`inviter_record`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("updatedTime", "`inviter_record`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("createdBy", "`inviter_record`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("updatedBy", "`inviter_record`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviterUserId", "`inviter_record`.`inviter_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("inviteeUserId", "`inviter_record`.`invitee_user_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("code", "`inviter_record`.`code`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("isAnthClaim", "`inviter_record`.`is_anth_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseOneResults", "`inviter_record`.`phase_one_results`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseOneClaim", "`inviter_record`.`phase_one_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseTwoResults", "`inviter_record`.`phase_two_results`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseTwoClaim", "`inviter_record`.`phase_two_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseThreeResults", "`inviter_record`.`phase_three_results`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseThreeClaim", "`inviter_record`.`phase_three_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseOneId", "`inviter_record`.`phase_one_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseTwoId", "`inviter_record`.`phase_two_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseThreeId", "`inviter_record`.`phase_three_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("taskId", "`inviter_record`.`task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseFourResults", "`inviter_record`.`phase_four_results`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseFourIdClaim", "`inviter_record`.`phase_four_id_claim`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("phaseTaskId", "`inviter_record`.`phase_task_id`");
        orderByParamToColumnMap.get("AnonymousStructure_9604225319833AFB7CAFF872C6F6DEE3").put("isUpperLimit", "`inviter_record`.`is_upper_limit`");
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
