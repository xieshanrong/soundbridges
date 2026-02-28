package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRowRuleItem; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_5F1DD1C3B0E1DB1BBA0CC0C1C8E542C5; 
import com.defaulttenant.soundbridges.repository.LCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetRowRuleByDataPermissionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper lCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper;

    public List<LCAPRowRuleItem> lCAPGetRowRuleByDataPermissionId(Long dataPermissionId) {
        List<AnonymousStructure_5F1DD1C3B0E1DB1BBA0CC0C1C8E542C5> search = new ArrayList<>();
        List<LCAPRowRuleItem> result = new ArrayList<>();
        if (Buildins.function().hasValue(dataPermissionId)) {
            search = lCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper.getAnonymousStructure_5F1DD1C3B0E1DB1BBA0CC0C1C8E542C5(dataPermissionId); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listTransform(search, (item) -> item.lCAPRowRuleItem); 
            } else {
                result = Buildins.function().New(List.class); 
            } 

        } else {
            result = Buildins.function().New(List.class); 
        } 

        return result;
    } 

}
