package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C320F64FFAC1D657E9089ED51D519363; 
import com.defaulttenant.soundbridges.repository.LCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRowRuleItem; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetRowRuleByDataPermissionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper lCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper;

    public List<LCAPRowRuleItem> lCAPGetRowRuleByDataPermissionId(Long dataPermissionId) {
        List<AnonymousStructure_C320F64FFAC1D657E9089ED51D519363> search = new ArrayList<>();
        List<LCAPRowRuleItem> result = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(dataPermissionId)) {
            search = lCAPGetRowRuleByDataPermissionIdCustomizeServiceMapper.getAnonymousStructure_C320F64FFAC1D657E9089ED51D519363(dataPermissionId); 
            if (CommonFunctionUtil.hasValue(search)) {
                result = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPRowRuleItem); 
            } else {
                result = CommonFunctionUtil.New(List.class); 
            } 

        } else {
            result = CommonFunctionUtil.New(List.class); 
        } 

        return result;
    } 

}
