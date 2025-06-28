package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.repository.LCAPLoadDeptSetLeaderSelectCustomizeServiceMapper; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPLoadDeptSetLeaderSelectCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadDeptSetLeaderSelectCustomizeServiceMapper lCAPLoadDeptSetLeaderSelectCustomizeServiceMapper;

    public AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E lCAPLoadDeptSetLeaderSelect(Long page, Long size, String deptId, String filter) {
        AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E result = new AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E();
        result = CommonFunctionUtil.createListPage(lCAPLoadDeptSetLeaderSelectCustomizeServiceMapper.getAnonymousStructure_9C0F38CE0B1F4B46D348B17C9BB990AA(filter, page, size, deptId), lCAPLoadDeptSetLeaderSelectCustomizeServiceMapper.countAnonymousStructure_9C0F38CE0B1F4B46D348B17C9BB990AA(filter, page, size, deptId).intValue(), AnonymousStructure_C477D5E68C0A882A877BCEEA4EA2DE1E.class); 
        return result;
    } 

}
