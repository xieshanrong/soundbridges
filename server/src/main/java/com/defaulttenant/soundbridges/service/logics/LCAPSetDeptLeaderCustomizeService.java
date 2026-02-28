package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E5994FA37CC5E886496A953F474F4C81; 
import com.defaulttenant.soundbridges.repository.LCAPSetDeptLeaderCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPSetDeptLeaderCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPSetDeptLeaderCustomizeServiceMapper lCAPSetDeptLeaderCustomizeServiceMapper;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public void lCAPSetDeptLeader(String deptId, String userId) {
        LambdaParamWrapper<String> userIdWrapper = new LambdaParamWrapper<>(userId);
        List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> userList = new ArrayList<>();
        LCAPUserDeptMapping updateMapping = new LCAPUserDeptMapping();
        if (Buildins.function().hasValue(deptId, userIdWrapper.param)) {
            userList = lCAPSetDeptLeaderCustomizeServiceMapper.getAnonymousStructure_E5994FA37CC5E886496A953F474F4C81(deptId); 
            for (Long index = 0L; index < userList.size(); index++) {
                AnonymousStructure_E5994FA37CC5E886496A953F474F4C81 item = userList.get(index.intValue());
                if ((Buildins.function().equals(item.lCAPUserDeptMapping.isDeptLeader, 1L))) {
                    item.lCAPUserDeptMapping.isDeptLeader = 0L; 
                } else {
                } 

            } 

            if (Buildins.function().hasValue(userList)) {
                lCAPUserDeptMappingService.batchUpdate(Buildins.function().listTransform(userList, (item) -> item.lCAPUserDeptMapping), Arrays.asList("id", "isDeptLeader"));
                updateMapping = Buildins.function().listFind(userList, (item) -> (Buildins.function().equals(item.lCAPUserDeptMapping.userId, userIdWrapper.param))).lCAPUserDeptMapping; 
                updateMapping.isDeptLeader = 1L; 
                if (Buildins.function().hasValue(updateMapping.id)) {
                    lCAPUserDeptMappingService.update(updateMapping, Arrays.asList("id", "isDeptLeader"));
                } else {
                } 

            } else {
            } 

        } else {
        } 

        return ;
    } 

}
