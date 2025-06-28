package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E968FE724CCB8A09F4B61C06FD779FA5; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.repository.LCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 

@Service
public class LCAPGetColumnRuleByDataPermissionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper lCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper;

    public List<LCAPColumnRule> lCAPGetColumnRuleByDataPermissionId(Long dataPermissionId) {
        List<AnonymousStructure_E968FE724CCB8A09F4B61C06FD779FA5> search = new ArrayList<>();
        List<LCAPColumnRule> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(dataPermissionId)) {
            search = lCAPGetColumnRuleByDataPermissionIdCustomizeServiceMapper.getAnonymousStructure_E968FE724CCB8A09F4B61C06FD779FA5(dataPermissionId); 
            if (CommonFunctionUtil.hasValue(search)) {
                result = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPColumnRule); 
            } else {
                result = CommonFunctionUtil.New(List.class); 
            } 

        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        return result;
    } 

}
