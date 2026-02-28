package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77958136444F8791AC740F17B78E0844; 
import com.defaulttenant.soundbridges.repository.LCAPLoadDeptSetLeaderSelectCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPLoadDeptSetLeaderSelectCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadDeptSetLeaderSelectCustomizeServiceMapper lCAPLoadDeptSetLeaderSelectCustomizeServiceMapper;

    public AnonymousStructure_77958136444F8791AC740F17B78E0844 lCAPLoadDeptSetLeaderSelect(Long page, Long size, String deptId, String filter) {
        AnonymousStructure_77958136444F8791AC740F17B78E0844 result = new AnonymousStructure_77958136444F8791AC740F17B78E0844();
        result = Buildins.function().createListPage(lCAPLoadDeptSetLeaderSelectCustomizeServiceMapper.getAnonymousStructure_A4435D91E046C17D35D7B07D19FAA844(filter, page, size, deptId), lCAPLoadDeptSetLeaderSelectCustomizeServiceMapper.countAnonymousStructure_A4435D91E046C17D35D7B07D19FAA844(filter, page, size, deptId).intValue(), AnonymousStructure_77958136444F8791AC740F17B78E0844.class); 
        return result;
    } 

}
