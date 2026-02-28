package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.AgreementEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A501752A1C2F645BA7520C74160048B3; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.repository.LoadPrivacyTableView_1CustomizeServiceMapper; 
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
public class LoadPrivacyTableView_1CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LoadPrivacyTableView_1CustomizeServiceMapper loadPrivacyTableView_1CustomizeServiceMapper;

    public AnonymousStructure_A501752A1C2F645BA7520C74160048B3 loadPrivacyTableView_1(Long page, Long size, String sort, String order, AgreementEntity filter) {
        AnonymousStructure_A501752A1C2F645BA7520C74160048B3 result = new AnonymousStructure_A501752A1C2F645BA7520C74160048B3();
        result = Buildins.function().createListPage(loadPrivacyTableView_1CustomizeServiceMapper.getAnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E(filter, page, size, getTableField("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E", sort), order), loadPrivacyTableView_1CustomizeServiceMapper.countAnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E(filter, page, size, getTableField("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E", sort), order).intValue(), AnonymousStructure_A501752A1C2F645BA7520C74160048B3.class); 
        return result;
    } 

    private Map<String, Map<String, String>> orderByParamToColumnMap = new HashMap();

    public LoadPrivacyTableView_1CustomizeService() {
        orderByParamToColumnMap.put("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E", new HashMap());
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.id", "`agreement`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.createdTime", "`agreement`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.updatedTime", "`agreement`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.createdBy", "`agreement`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.updatedBy", "`agreement`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.userAgent", "`agreement`.`user_agent`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.privacyAgreement", "`agreement`.`privacy_agreement`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.privacyAbstract", "`agreement`.`privacy_abstract`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.personalInformationList", "`agreement`.`personal_information_list`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.thirdPartyInformationList", "`agreement`.`third_party_information_list`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.btnVideoOrAudio", "`agreement`.`btn_video_or_audio`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("agreement.childrenPrivacy", "`agreement`.`children_privacy`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("id", "`agreement`.`id`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("createdTime", "`agreement`.`created_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("updatedTime", "`agreement`.`updated_time`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("createdBy", "`agreement`.`created_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("updatedBy", "`agreement`.`updated_by`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("userAgent", "`agreement`.`user_agent`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("privacyAgreement", "`agreement`.`privacy_agreement`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("privacyAbstract", "`agreement`.`privacy_abstract`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("personalInformationList", "`agreement`.`personal_information_list`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("thirdPartyInformationList", "`agreement`.`third_party_information_list`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("btnVideoOrAudio", "`agreement`.`btn_video_or_audio`");
        orderByParamToColumnMap.get("AnonymousStructure_F382DA60A95E87FFE314C78D4DEBC60E").put("childrenPrivacy", "`agreement`.`children_privacy`");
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
