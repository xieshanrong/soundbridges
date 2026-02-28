package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E5994FA37CC5E886496A953F474F4C81; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.repository.LCAPBatchRemoveDeptUserCustomizeServiceMapper; 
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
public class LCAPBatchRemoveDeptUserCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPBatchRemoveDeptUserCustomizeServiceMapper lCAPBatchRemoveDeptUserCustomizeServiceMapper;

    @Autowired
    private LCAPGetDeptListCustomizeService lCAPGetDeptListCustomizeService;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public String lCAPBatchRemoveDeptUser(List<String> userIds, String deptId) {
        List<LCAPUserDeptMapping> removeMap = new ArrayList<>();
        List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> temp = new ArrayList<>();
        String rootDeptId = "";
        List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> temp2 = new ArrayList<>();
        List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> userRootList = new ArrayList<>();
        List<LCAPUserDeptMapping> addEntity = new ArrayList<>();
        List<Long> removeDeptMap = new ArrayList<>();
        List<String> userIdList = new ArrayList<>();
        List<String> userResult = new ArrayList<>();
        String result = "";
        if (Buildins.function().hasValue(userIds, deptId)) {
            temp = lCAPBatchRemoveDeptUserCustomizeServiceMapper.getAnonymousStructure_E5994FA37CC5E886496A953F474F4C81(userIds, deptId); 
            if (Buildins.function().hasValue(temp)) {
                removeMap = Buildins.function().listTransform(temp, (item) -> item.lCAPUserDeptMapping); 
                temp2 = lCAPGetDeptListCustomizeService.lCAPGetDeptList(); 
                if (Buildins.function().hasValue(temp2)) {
                    rootDeptId = Buildins.function().listHead(temp2).lCAPDepartment.deptId; 
                    userIdList = Buildins.function().listTransform(removeMap, (item) -> item.userId); 
                    userRootList = lCAPBatchRemoveDeptUserCustomizeServiceMapper.getAnonymousStructure_E5994FA37CC5E886496A953F474F4C811(rootDeptId, userIdList); 
                    if (Buildins.function().hasValue(userRootList)) {
                        userResult = Buildins.function().listTransform(userRootList, (item) -> item.lCAPUserDeptMapping.userId); 
                    } else {
                    } 

                    for (Long index = 0L; index < removeMap.size(); index++) {
                        LCAPUserDeptMapping item = removeMap.get(index.intValue());
                        if (Buildins.function().contains(userResult, item.userId)) {
                            if ((Buildins.function().notEquals(deptId, rootDeptId))) {
                                Buildins.function().add(removeDeptMap, Buildins.function().clone(item.id));
                            } else {
                            } 

                        } else {
                            item.deptId = rootDeptId; 
                            item.isDeptLeader = 0L; 
                            Buildins.function().add(addEntity, Buildins.function().clone(item));
                        } 

                    } 

                    if (Buildins.function().hasValue(addEntity)) {
                        lCAPUserDeptMappingService.batchUpdate(addEntity, Arrays.asList("id", "deptId", "isDeptLeader"));
                    } else {
                    } 

                    if (Buildins.function().hasValue(removeDeptMap)) {
                        lCAPUserDeptMappingService.batchDelete(removeDeptMap);
                    } else {
                    } 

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
