package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844; 
import com.defaulttenant.soundbridges.repository.LCAPGetDeptIdByUserIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetDeptIdByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDeptIdByUserIdCustomizeServiceMapper lCAPGetDeptIdByUserIdCustomizeServiceMapper;

    public List<String> lCAPGetDeptIdByUserId(String userId) {
        List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> search = new ArrayList<>();
        List<String> result = new ArrayList<>();
        if (Buildins.function().hasValue(userId)) {
            search = lCAPGetDeptIdByUserIdCustomizeServiceMapper.getAnonymousStructure_A4435D91E046C17D35D7B07D19FAA844(userId); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listTransform(search, (item) -> item.lCAPUserDeptMapping.deptId); 
            } else {
                result = Buildins.function().New(List.class); 
            } 

        } else {
            result = Buildins.function().New(List.class); 
        } 

        return result;
    } 

}
