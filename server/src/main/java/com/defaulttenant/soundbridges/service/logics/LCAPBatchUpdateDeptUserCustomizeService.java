package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E5994FA37CC5E886496A953F474F4C81; 
import com.defaulttenant.soundbridges.repository.LCAPBatchUpdateDeptUserCustomizeServiceMapper; 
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
public class LCAPBatchUpdateDeptUserCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPBatchUpdateDeptUserCustomizeServiceMapper lCAPBatchUpdateDeptUserCustomizeServiceMapper;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public String lCAPBatchUpdateDeptUser(List<String> userIds, String deptId, String oldDeptId) {
        List<LCAPUserDeptMapping> userDeptMapList = new ArrayList<>();
        List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> userDeptMapListTemp = new ArrayList<>();
        List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> newUserDeptMapList = new ArrayList<>();
        List<LCAPUserDeptMapping> updateMapList = new ArrayList<>();
        List<Long> removeDeptMap = new ArrayList<>();
        List<String> userIdList = new ArrayList<>();
        List<String> userResult = new ArrayList<>();
        String result = "";
        if (Buildins.function().hasValue(userIds, deptId, oldDeptId)) {
            userDeptMapListTemp = lCAPBatchUpdateDeptUserCustomizeServiceMapper.getAnonymousStructure_E5994FA37CC5E886496A953F474F4C81(oldDeptId, userIds); 
            if (Buildins.function().hasValue(userDeptMapListTemp)) {
                userDeptMapList = Buildins.function().listTransform(userDeptMapListTemp, (item) -> item.lCAPUserDeptMapping); 
                userIdList = Buildins.function().listTransform(userDeptMapList, (item) -> item.userId); 
                newUserDeptMapList = lCAPBatchUpdateDeptUserCustomizeServiceMapper.getAnonymousStructure_E5994FA37CC5E886496A953F474F4C811(userIdList, deptId); 
                if (Buildins.function().hasValue(newUserDeptMapList)) {
                    userResult = Buildins.function().listTransform(newUserDeptMapList, (item) -> item.lCAPUserDeptMapping.userId); 
                } else {
                } 

                for (Long index = 0L; index < userDeptMapList.size(); index++) {
                    LCAPUserDeptMapping item = userDeptMapList.get(index.intValue());
                    if (Buildins.function().contains(userResult, item.userId)) {
                        if ((Buildins.function().notEquals(deptId, oldDeptId))) {
                            Buildins.function().add(removeDeptMap, Buildins.function().clone(item.id));
                        } else {
                        } 

                    } else {
                        item.deptId = deptId; 
                        item.isDeptLeader = 0L; 
                        Buildins.function().add(updateMapList, Buildins.function().clone(item));
                    } 

                } 

                if (Buildins.function().hasValue(updateMapList)) {
                    lCAPUserDeptMappingService.batchUpdate(updateMapList, Arrays.asList("id", "deptId", "isDeptLeader"));
                } else {
                } 

                if (Buildins.function().hasValue(removeDeptMap)) {
                    lCAPUserDeptMappingService.batchDelete(removeDeptMap);
                } else {
                } 

            } else {
                result = "本部门所选用户已不存在"; 
            } 

        } else {
        } 

        return result;
    } 

}
