package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844; 
import com.defaulttenant.soundbridges.service.entities.LCAPDepartmentService; 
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
public class LCAPUpdateDepartmentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDeptCustomizeService lCAPGetDeptCustomizeService;

    @Autowired
    private LCAPGetDeptsCustomizeService lCAPGetDeptsCustomizeService;

    @Autowired
    private LCAPGetSecondParentDeptCustomizeService lCAPGetSecondParentDeptCustomizeService;

    @Autowired
    private LCAPDepartmentService lCAPDepartmentService;

    @Autowired
    private LCAPGetChildDeptsCustomizeService lCAPGetChildDeptsCustomizeService;

    @Autowired
    private LCAPGetDeptUsersCustomizeService lCAPGetDeptUsersCustomizeService;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public void lCAPUpdateDepartment(LCAPDepartment department, String oldDeptId, String oldParentDeptId) {
        List<LCAPDepartment> childDepts = new ArrayList<>();
        List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> mappingList = new ArrayList<>();
        List<LCAPUserDeptMapping> updateMapping = new ArrayList<>();
        LCAPDepartment preDept = new LCAPDepartment();
        LCAPDepartment updatePreDept = new LCAPDepartment();
        List<LCAPDepartment> childAllList = new ArrayList<>();
        List<String> childAllDeptId = new ArrayList<>();
        if (Buildins.function().hasValue(department.id)) {
            if ((Buildins.function().equals(oldDeptId, department.parentDeptId))) {
                department.parentDeptId = oldParentDeptId; 
            } else {
            } 

            preDept = lCAPGetDeptCustomizeService.lCAPGetDept(department.parentDeptId); 
            childAllList = lCAPGetDeptsCustomizeService.lCAPGetDepts(oldDeptId).list; 
            if (Buildins.function().hasValue(childAllList)) {
                childAllDeptId = Buildins.function().listTransform(childAllList, (item) -> item.deptId); 
            } else {
            } 

            if (Buildins.function().contains(childAllDeptId, preDept.deptId)) {
                updatePreDept = lCAPGetSecondParentDeptCustomizeService.lCAPGetSecondParentDept(preDept.deptId, oldDeptId); 
                updatePreDept.parentDeptId = oldParentDeptId; 
                lCAPDepartmentService.update(updatePreDept, Arrays.asList("id", "parentDeptId"));
            } else {
            } 

            lCAPDepartmentService.update(department, null);
            if ((Buildins.function().equals(oldDeptId, department.deptId))) {
                return ;
            } else {
            } 

            childDepts = lCAPGetChildDeptsCustomizeService.lCAPGetChildDepts(oldDeptId).list; 
            if (Buildins.function().hasValue(childDepts)) {
                for (Long index = 0L; index < childDepts.size(); index++) {
                    LCAPDepartment item = childDepts.get(index.intValue());
                    item.parentDeptId = department.deptId; 
                } 

                lCAPDepartmentService.batchUpdate(childDepts, Arrays.asList("id", "parentDeptId"));
            } else {
            } 

            mappingList = lCAPGetDeptUsersCustomizeService.lCAPGetDeptUsers(oldDeptId, 1L, 999999999L).list; 
            if (Buildins.function().hasValue(mappingList)) {
                updateMapping = Buildins.function().listTransform(mappingList, (item) -> item.lCAPUserDeptMapping); 
                for (Long index = 0L; index < updateMapping.size(); index++) {
                    LCAPUserDeptMapping item = updateMapping.get(index.intValue());
                    item.deptId = department.deptId; 
                } 

                lCAPUserDeptMappingService.batchUpdate(updateMapping, Arrays.asList("id", "deptId"));
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
