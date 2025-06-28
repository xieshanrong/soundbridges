package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.LCAPDataMetaStructureStructure; 
import org.slf4j.Logger; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityPropertyStructure; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicPropertyStructure; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.LCAPCreateIdeRoleDataPermissionCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPColumnRuleService; 
import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 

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
        if (CommonFunctionUtil.hasValue(roleIdList)) {
            dataResult = lCAPLoadDataMetaManagementCustomizeService.lCAPLoadDataMetaManagement("entity", "", true); 
            CommonFunctionUtil.addAll(dataResult, lCAPLoadDataMetaManagementCustomizeService.lCAPLoadDataMetaManagement("logic", "", true));
            if (CommonFunctionUtil.hasValue(dataResult)) {
                dataHead = CommonFunctionUtil.listHead(dataResult); 
            } else {
                dataHead = CommonFunctionUtil.New(LCAPDataMetaStructureStructure.class); 
            } 

            for (Long index = 0L; index < roleIdList.size(); index++) {
                Long item = roleIdList.get(index.intValue());
                dataPermission = lCAPGetDataPermissionByResourceNameCustomizeService.lCAPGetDataPermissionByResourceName(dataHead.dataName, dataHead.dataType, item); 
                if (CommonFunctionUtil.hasValue(dataPermission.id)) {
                } else {
                    for (Long index1 = 0L; index1 < dataResult.size(); index1++) {
                        LCAPDataMetaStructureStructure item1 = dataResult.get(index1.intValue());
                        CommonFunctionUtil.clear(dataCreate, "shallow");
                        dataCreate.relation = "and"; 
                        dataCreate.rowRuleType = "all"; 
                        dataCreate.roleId = item; 
                        dataCreate.resourceName = item1.dataName; 
                        dataCreate.resourceType = item1.dataType; 

                        dataCreate = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataCreate); 
                        CommonFunctionUtil.clear(columnRule, "shallow");
                        if ((CommonFunctionUtil.equals(item1.dataType, "entity"))) {
                            for (Long index2 = 0L; index2 < item1.entityProperties.size(); index2++) {
                                EntityPropertyStructure item2 = item1.entityProperties.get(index2.intValue());
                                columnRule.columnRuleType = "readWrite"; 
                                columnRule.dataPermissionId = dataCreate.id; 
                                columnRule.propertyName = item2.propertyName; 

                                CommonFunctionUtil.add(columnRuleList, CommonFunctionUtil.clone(columnRule));
                            } 

                        } else {
                            for (Long index2 = 0L; index2 < item1.logicProperties.size(); index2++) {
                                LogicPropertyStructure item2 = item1.logicProperties.get(index2.intValue());
                                columnRule.columnRuleType = "read"; 
                                columnRule.dataPermissionId = dataCreate.id; 
                                columnRule.propertyName = item2.propertyName; 

                                CommonFunctionUtil.add(columnRuleList, CommonFunctionUtil.clone(columnRule));
                            } 

                        } 

                    } 

                } 

            } 

            if (CommonFunctionUtil.hasValue(columnRuleList)) {
                lCAPColumnRuleService.batchCreate(columnRuleList);
            } else {
            } 

            result = 200L; 
        } else {
        } 

        return result;
    } 

}
