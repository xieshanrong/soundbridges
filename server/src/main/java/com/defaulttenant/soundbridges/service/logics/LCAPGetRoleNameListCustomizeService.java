package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_46AD55010541A3F74DAF15343A168E9E; 
import com.defaulttenant.soundbridges.repository.LCAPGetRoleNameListCustomizeServiceMapper; 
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
public class LCAPGetRoleNameListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetRoleNameListCustomizeServiceMapper lCAPGetRoleNameListCustomizeServiceMapper;

    public List<String> lCAPGetRoleNameList(String roleName) {
        if (roleName == null) {
            roleName = ""; 
        } 

        List<AnonymousStructure_46AD55010541A3F74DAF15343A168E9E> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        search = lCAPGetRoleNameListCustomizeServiceMapper.getAnonymousStructure_46AD55010541A3F74DAF15343A168E9E(); 
        if (Buildins.function().hasValue(search)) {
            result = Buildins.function().listTransform(search, (item) -> item.lCAPRole.name); 
        } else {
            result = Buildins.function().New(List.class); 
        } 

        result = Buildins.function().listTransform(result, (item) -> Buildins.function().toLower(item)); 
        if (Buildins.function().hasValue(roleName)) {
            if (Buildins.function().contains(result, Buildins.function().toLower(roleName))) {
                Buildins.function().add(result, roleName);
            } else {
            } 

        } else {
        } 

        Buildins.function().listDistinct(result);
        return result;
    } 

    public void LCAPGetRoleNameListValidateDefaultValue(Object ext) throws Exception {
        try {
            Field roleName = ReflectionUtils.findField(ext.getClass(), "roleName");
            if (roleName != null) {
                ReflectionUtils.makeAccessible(roleName);
                if (ReflectionUtils.getField(roleName, ext) == null) {
                    ReflectionUtils.setField(roleName, ext, "");
                } 

            } 

        } catch (Exception e) {
            LCAP_LOGGER.error("validate rule set default value error", e);
            throw e; 
        } 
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
