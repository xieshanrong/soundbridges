package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import java.util.ArrayList; 
import java.util.LinkedHashMap; 
import java.util.List; 
import com.defaulttenant.soundbridges.repository.LCAPGetRoleNameListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Map; 
import org.slf4j.Logger; 
import java.lang.reflect.Field; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_70791B893F53C2EFB9E501591763B020; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import org.springframework.util.ReflectionUtils; 

@Service
public class LCAPGetRoleNameListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetRoleNameListCustomizeServiceMapper lCAPGetRoleNameListCustomizeServiceMapper;

    public List<String> lCAPGetRoleNameList(String roleName) {
        if (roleName == null) {
            roleName = ""; 
        } 

        List<AnonymousStructure_70791B893F53C2EFB9E501591763B020> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        search = lCAPGetRoleNameListCustomizeServiceMapper.getAnonymousStructure_70791B893F53C2EFB9E501591763B020(); 
        if (CommonFunctionUtil.hasValue(search)) {
            result = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPRole.name); 
        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        result = CommonFunctionUtil.listTransform(result, (item) -> CommonFunctionUtil.toLower(item)); 
        if (CommonFunctionUtil.hasValue(roleName)) {
            if (CommonFunctionUtil.contains(result, CommonFunctionUtil.toLower(roleName))) {
                CommonFunctionUtil.add(result, roleName);
            } else {
            } 

        } else {
        } 

        CommonFunctionUtil.listDistinct(result);
        return result;
    } 

    public Map<String, Object> LCAPGetRoleNameListValidateDefaultValue(Object ext) throws Exception {
        Map<String, Object> elements = new HashMap<>();
        try {
            Field roleName = ReflectionUtils.findField(ext.getClass(), "roleName");
            if (roleName != null) {
                ReflectionUtils.makeAccessible(roleName);
                if (ReflectionUtils.getField(roleName, ext) == null) {
                    ReflectionUtils.setField(roleName, ext, "");
                } 

                elements.put("roleName", roleName.get(ext));
            } 

        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set default value error", e);
            throw e; 
        } 
        return elements;
    } 

    public Map<String, Object> LCAPGetRoleNameListValidateRestDefaultValue(String roleName) throws Exception {
        Map<String, Object> elements = new LinkedHashMap<>();
        try {
            if (roleName == null) {
                roleName = ""; 
            } 

            elements.put("roleName", roleName);
        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set rest default value error", e);
            throw e; 
        } 
        return elements;
    } 

}
