package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E5994FA37CC5E886496A953F474F4C81; 
import com.defaulttenant.soundbridges.repository.LCAPCancelDeptLeaderCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPCancelDeptLeaderCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPCancelDeptLeaderCustomizeServiceMapper lCAPCancelDeptLeaderCustomizeServiceMapper;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public void lCAPCancelDeptLeader(String deptId, String userId) {
        List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> userList = new ArrayList<>();
        LCAPUserDeptMapping updateMapping = new LCAPUserDeptMapping();
        if (Buildins.function().hasValue(deptId, userId)) {
            userList = lCAPCancelDeptLeaderCustomizeServiceMapper.getAnonymousStructure_E5994FA37CC5E886496A953F474F4C81(deptId, userId); 
            if (Buildins.function().hasValue(userList)) {
                updateMapping = Buildins.function().listHead(userList).lCAPUserDeptMapping; 
                updateMapping.isDeptLeader = 0L; 
                lCAPUserDeptMappingService.update(updateMapping, Arrays.asList("id", "isDeptLeader"));
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
