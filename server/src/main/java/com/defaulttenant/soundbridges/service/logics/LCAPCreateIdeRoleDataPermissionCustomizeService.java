package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.domain.structure.LCAPDataMetaStructureStructure; 
import com.defaulttenant.soundbridges.repository.LCAPCreateIdeRoleDataPermissionCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPColumnRuleService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityPropertyStructure; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicPropertyStructure; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPCreateIdeRoleDataPermissionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPCreateIdeRoleDataPermissionCustomizeServiceMapper lCAPCreateIdeRoleDataPermissionCustomizeServiceMapper;

    @Autowired
    private LCAPLoadDataMetaManagementCustomizeService lCAPLoadDataMetaManagementCustomizeService;

    @Autowired
    private LCAPGetDataPermissionByResourceNameCustomizeService lCAPGetDataPermissionByResourceNameCustomizeService;

    @Autowired
    private LCAPCreateDataPermissionCustomizeService lCAPCreateDataPermissionCustomizeService;

    @Autowired
    private LCAPColumnRuleService lCAPColumnRuleService;

    public Long lCAPCreateIdeRoleDataPermission() {
        List<Long> roleIdList = new ArrayList<>();
        List<LCAPDataMetaStructureStructure> dataResult = new ArrayList<>();
        LCAPDataPermission dataPermission = new LCAPDataPermission();
        LCAPDataPermission dataCreate = new LCAPDataPermission();
        LCAPColumnRule columnRule = new LCAPColumnRule();
        List<LCAPColumnRule> columnRuleList = new ArrayList<>();
        LCAPDataMetaStructureStructure dataHead = new LCAPDataMetaStructureStructure();
        Long result = 0L;
        roleIdList = lCAPCreateIdeRoleDataPermissionCustomizeServiceMapper.getLong(); 
        if (Buildins.function().hasValue(roleIdList)) {
            dataResult = lCAPLoadDataMetaManagementCustomizeService.lCAPLoadDataMetaManagement("entity", "", true); 
            Buildins.function().addAll(dataResult, lCAPLoadDataMetaManagementCustomizeService.lCAPLoadDataMetaManagement("logic", "", true));
            if (Buildins.function().hasValue(dataResult)) {
                dataHead = Buildins.function().listHead(dataResult); 
            } else {
                dataHead = Buildins.function().New(LCAPDataMetaStructureStructure.class); 
            } 

            for (Long index = 0L; index < roleIdList.size(); index++) {
                Long item = roleIdList.get(index.intValue());
                dataPermission = lCAPGetDataPermissionByResourceNameCustomizeService.lCAPGetDataPermissionByResourceName(dataHead.dataName, dataHead.dataType, item); 
                if (Buildins.function().hasValue(dataPermission.id)) {
                } else {
                    for (Long index1 = 0L; index1 < dataResult.size(); index1++) {
                        LCAPDataMetaStructureStructure item1 = dataResult.get(index1.intValue());
                        Buildins.function().clear(dataCreate, "shallow");
                        dataCreate.relation = "and"; 
                        dataCreate.rowRuleType = "all"; 
                        dataCreate.roleId = item; 
                        dataCreate.resourceName = item1.dataName; 
                        dataCreate.resourceType = item1.dataType; 

                        dataCreate = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataCreate); 
                        Buildins.function().clear(columnRule, "shallow");
                        if ((Buildins.function().equals(item1.dataType, "entity"))) {
                            for (Long index2 = 0L; index2 < item1.entityProperties.size(); index2++) {
                                EntityPropertyStructure item2 = item1.entityProperties.get(index2.intValue());
                                columnRule.columnRuleType = "readWrite"; 
                                columnRule.dataPermissionId = dataCreate.id; 
                                columnRule.propertyName = item2.propertyName; 

                                Buildins.function().add(columnRuleList, Buildins.function().clone(columnRule));
                            } 

                        } else {
                            for (Long index2 = 0L; index2 < item1.logicProperties.size(); index2++) {
                                LogicPropertyStructure item2 = item1.logicProperties.get(index2.intValue());
                                columnRule.columnRuleType = "read"; 
                                columnRule.dataPermissionId = dataCreate.id; 
                                columnRule.propertyName = item2.propertyName; 

                                Buildins.function().add(columnRuleList, Buildins.function().clone(columnRule));
                            } 

                        } 

                    } 

                } 

            } 

            if (Buildins.function().hasValue(columnRuleList)) {
                lCAPColumnRuleService.batchCreate(columnRuleList);
            } else {
            } 

            result = 200L; 
        } else {
        } 

        return result;
    } 

}
