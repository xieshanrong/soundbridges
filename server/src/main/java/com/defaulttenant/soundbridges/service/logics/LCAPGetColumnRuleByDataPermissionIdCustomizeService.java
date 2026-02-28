package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0593BF7CA7998A6F451E86A1812E1BD8; 
import com.defaulttenant.soundbridges.repository.LCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetColumnRuleByDataPermissionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper lCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper;

    public List<LCAPColumnRule> lCAPGetColumnRuleByDataPermissionId(Long dataPermissionId) {
        List<AnonymousStructure_0593BF7CA7998A6F451E86A1812E1BD8> search = new ArrayList<>();
        List<LCAPColumnRule> result = new ArrayList<>();
        if (Buildins.function().hasValue(dataPermissionId)) {
            search = lCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper.getAnonymousStructure_0593BF7CA7998A6F451E86A1812E1BD8(dataPermissionId); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listTransform(search, (item) -> item.lCAPColumnRule); 
            } else {
                result = Buildins.function().New(List.class); 
            } 

        } else {
            result = Buildins.function().New(List.class); 
        } 

        return result;
    } 

}
