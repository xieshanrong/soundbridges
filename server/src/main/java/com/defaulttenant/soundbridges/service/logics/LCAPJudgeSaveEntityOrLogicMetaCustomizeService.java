package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import java.util.List; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityStructure; 
import com.defaulttenant.soundbridges.service.entities.LCAPEntityMetaService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicStructure; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.repository.LCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.service.entities.LCAPLogicMetaService; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityPropertyStructure; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_70791B893F53C2EFB9E501591763B020; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F596B746DC08704D55A3AF5333D966BF; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicPropertyStructure; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.service.entities.LCAPColumnRuleService; 
import com.defaulttenant.soundbridges.domain.entities.LCAPLogicMeta; 
import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 

@Service
public class LCAPJudgeSaveEntityOrLogicMetaCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadRoleManagementTableViewCustomizeService lCAPLoadRoleManagementTableViewCustomizeService;

    @Autowired
    private LCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper lCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper;

    @Autowired
    private LCAPGetDataPermissionByResourceNameCustomizeService lCAPGetDataPermissionByResourceNameCustomizeService;

    @Autowired
    private LCAPCreateDataPermissionCustomizeService lCAPCreateDataPermissionCustomizeService;

    @Autowired
    private LCAPGetColumnRuleByDataPermissionIdCustomizeService lCAPGetColumnRuleByDataPermissionIdCustomizeService;

    @Autowired
    private LCAPEntityMetaService lCAPEntityMetaService;

    @Autowired
    private LCAPColumnRuleService lCAPColumnRuleService;

    @Autowired
    private LCAPLogicMetaService lCAPLogicMetaService;

    public void lCAPJudgeSaveEntityOrLogicMeta(List<EntityStructure> saveEntityList, List<String> saveEntityOrLogicNameList, List<LogicStructure> saveLogicList, Boolean isEntityMeta) {
        List<AnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC> entityMetaList = new ArrayList<>();
        LCAPEntityMeta saveEntityMeta = new LCAPEntityMeta();
        List<LCAPEntityMeta> saveEntityMetaList = new ArrayList<>();
        List<String> entityOrLogicNameList = new ArrayList<>();
        List<AnonymousStructure_F596B746DC08704D55A3AF5333D966BF> logicMetaList = new ArrayList<>();
        LCAPLogicMeta saveLogicMeta = new LCAPLogicMeta();
        List<LCAPLogicMeta> saveLogicMetaList = new ArrayList<>();
        LCAPEntityMeta updateEntityMeta = new LCAPEntityMeta();
        List<LCAPEntityMeta> updateEntityMetaList = new ArrayList<>();
        LCAPLogicMeta updateLogicMeta = new LCAPLogicMeta();
        List<LCAPLogicMeta> updateLogicMetaList = new ArrayList<>();
        List<String> nameList = new ArrayList<>();
        List<AnonymousStructure_70791B893F53C2EFB9E501591763B020> roleList = new ArrayList<>();
        LCAPDataPermission dataPermission = new LCAPDataPermission();
        LCAPColumnRule columnRule = new LCAPColumnRule();
        List<LCAPColumnRule> columnRuleList = new ArrayList<>();
        List<String> exitcolumnNameList = new ArrayList<>();
        List<LCAPColumnRule> createColumnRuleList = new ArrayList<>();
        List<String> saveColumnNameList = new ArrayList<>();
        List<Long> deleteColumnRuleIdList = new ArrayList<>();
        roleList = lCAPLoadRoleManagementTableViewCustomizeService.lCAPLoadRoleManagementTableView(1L, 999999999L, null, null, null).list; 
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("所有角色：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(roleList))).toString()));
        if (isEntityMeta) {
            entityMetaList = lCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper.getAnonymousStructure_7E0E3711C8F04CD2E91C507B336679CC(saveEntityOrLogicNameList); 
            if (CommonFunctionUtil.hasValue(entityMetaList)) {
                LCAP_LOGGER.info(CommonFunctionUtil.toString("有的实体元数据不变，没有的新增"));
                entityOrLogicNameList = CommonFunctionUtil.listTransform(entityMetaList, (item) -> item.lCAPEntityMeta.entityName); 
                for (Long index = 0L; index < saveEntityList.size(); index++) {
                    LambdaParamWrapper<EntityStructure> item = new LambdaParamWrapper<>(saveEntityList.get(index.intValue()));
                    if (CommonFunctionUtil.contains(entityOrLogicNameList, item.param.entityName)) {
                        updateEntityMeta = CommonFunctionUtil.listFind(entityMetaList, (item1) -> (CommonFunctionUtil.equals(item1.lCAPEntityMeta.entityName, item.param.entityName))).lCAPEntityMeta; 
                        updateEntityMeta.entityDescription = item.param.entityDescription; 
                        updateEntityMeta.entityName = item.param.entityName; 
                        updateEntityMeta.tableName = item.param.tableName; 
                        updateEntityMeta.properties = item.param.properties; 

                        for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                            AnonymousStructure_70791B893F53C2EFB9E501591763B020 item1 = roleList.get(index1.intValue());
                            CommonFunctionUtil.clear(dataPermission, "shallow");
                            CommonFunctionUtil.clear(columnRuleList, "shallow");
                            CommonFunctionUtil.clear(exitcolumnNameList, "shallow");
                            CommonFunctionUtil.clear(saveColumnNameList, "shallow");
                            dataPermission = lCAPGetDataPermissionByResourceNameCustomizeService.lCAPGetDataPermissionByResourceName(updateEntityMeta.entityName, "entity", item1.lCAPRole.id); 
                            if (CommonFunctionUtil.hasValue(dataPermission.id)) {
                            } else {
                                dataPermission.relation = "and"; 
                                dataPermission.rowRuleType = "all"; 
                                dataPermission.resourceType = "entity"; 
                                dataPermission.roleId = item1.lCAPRole.id; 
                                dataPermission.resourceName = item.param.entityName; 

                                dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                            } 

                            columnRuleList = lCAPGetColumnRuleByDataPermissionIdCustomizeService.lCAPGetColumnRuleByDataPermissionId(dataPermission.id); 
                            if (CommonFunctionUtil.hasValue(columnRuleList)) {
                                exitcolumnNameList = CommonFunctionUtil.listTransform(columnRuleList, (item2) -> item2.propertyName); 
                            } else {
                            } 

                            for (Long index2 = 0L; index2 < updateEntityMeta.properties.size(); index2++) {
                                EntityPropertyStructure item2 = updateEntityMeta.properties.get(index2.intValue());
                                CommonFunctionUtil.clear(columnRule, "shallow");
                                if (CommonFunctionUtil.contains(exitcolumnNameList, item2.propertyName)) {
                                } else {
                                    columnRule.dataPermissionId = dataPermission.id; 
                                    columnRule.propertyName = item2.propertyName; 
                                    columnRule.columnRuleType = "readWrite"; 

                                    CommonFunctionUtil.add(createColumnRuleList, CommonFunctionUtil.clone(columnRule));
                                } 

                            } 

                            if (CommonFunctionUtil.hasValue(updateEntityMeta.properties)) {
                                saveColumnNameList = CommonFunctionUtil.listTransform(updateEntityMeta.properties, (item2) -> item2.propertyName); 
                            } else {
                            } 

                            for (Long index2 = 0L; index2 < columnRuleList.size(); index2++) {
                                LCAPColumnRule item2 = columnRuleList.get(index2.intValue());
                                if (CommonFunctionUtil.contains(saveColumnNameList, item2.propertyName)) {
                                } else {
                                    CommonFunctionUtil.add(deleteColumnRuleIdList, CommonFunctionUtil.clone(item2.id));
                                } 

                            } 

                        } 

                        if (CommonFunctionUtil.hasValue(updateEntityMeta.id)) {
                            CommonFunctionUtil.add(updateEntityMetaList, CommonFunctionUtil.clone(updateEntityMeta));
                        } else {
                        } 

                    } else {
                        saveEntityMeta.entityDescription = item.param.entityDescription; 
                        saveEntityMeta.entityName = item.param.entityName; 
                        saveEntityMeta.properties = item.param.properties; 
                        saveEntityMeta.tableName = item.param.tableName; 

                        for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                            AnonymousStructure_70791B893F53C2EFB9E501591763B020 item1 = roleList.get(index1.intValue());
                            CommonFunctionUtil.clear(dataPermission, "shallow");
                            dataPermission.relation = "and"; 
                            dataPermission.rowRuleType = "all"; 
                            dataPermission.resourceType = "entity"; 
                            dataPermission.roleId = item1.lCAPRole.id; 
                            dataPermission.resourceName = item.param.entityName; 

                            dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                            for (Long index2 = 0L; index2 < item.param.properties.size(); index2++) {
                                EntityPropertyStructure item2 = item.param.properties.get(index2.intValue());
                                CommonFunctionUtil.clear(columnRule, "shallow");
                                columnRule.propertyName = item2.propertyName; 
                                columnRule.dataPermissionId = dataPermission.id; 
                                columnRule.columnRuleType = "readWrite"; 

                                CommonFunctionUtil.add(createColumnRuleList, CommonFunctionUtil.clone(columnRule));
                            } 

                        } 

                        CommonFunctionUtil.add(saveEntityMetaList, CommonFunctionUtil.clone(saveEntityMeta));
                    } 

                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("保存的实体元数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(saveEntityMetaList))).toString()));
                if (CommonFunctionUtil.hasValue(saveEntityMetaList)) {
                    lCAPEntityMetaService.batchCreate(saveEntityMetaList);
                } else {
                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("更新的实体元数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(updateEntityMetaList))).toString()));
                if (CommonFunctionUtil.hasValue(updateEntityMetaList)) {
                    lCAPEntityMetaService.batchUpdate(updateEntityMetaList, null);
                } else {
                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("删除的实体列权限数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(deleteColumnRuleIdList))).toString()));
                if (CommonFunctionUtil.hasValue(deleteColumnRuleIdList)) {
                    lCAPColumnRuleService.batchDelete(deleteColumnRuleIdList);
                } else {
                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("保存的实体列权限数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(createColumnRuleList))).toString()));
                if (CommonFunctionUtil.hasValue(createColumnRuleList)) {
                    lCAPColumnRuleService.batchCreate(createColumnRuleList);
                } else {
                } 

            } else {
                LCAP_LOGGER.info(CommonFunctionUtil.toString("无实体元数据，全部新增"));
                for (Long index = 0L; index < saveEntityList.size(); index++) {
                    LambdaParamWrapper<EntityStructure> item = new LambdaParamWrapper<>(saveEntityList.get(index.intValue()));
                    saveEntityMeta.entityDescription = item.param.entityDescription; 
                    saveEntityMeta.entityName = item.param.entityName; 
                    saveEntityMeta.properties = item.param.properties; 
                    saveEntityMeta.tableName = item.param.tableName; 

                    for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                        AnonymousStructure_70791B893F53C2EFB9E501591763B020 item1 = roleList.get(index1.intValue());
                        CommonFunctionUtil.clear(dataPermission, "shallow");
                        dataPermission.relation = "and"; 
                        dataPermission.rowRuleType = "all"; 
                        dataPermission.resourceType = "entity"; 
                        dataPermission.roleId = item1.lCAPRole.id; 
                        dataPermission.resourceName = item.param.entityName; 

                        dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                        for (Long index2 = 0L; index2 < item.param.properties.size(); index2++) {
                            EntityPropertyStructure item2 = item.param.properties.get(index2.intValue());
                            CommonFunctionUtil.clear(columnRule, "shallow");
                            columnRule.propertyName = item2.propertyName; 
                            columnRule.dataPermissionId = dataPermission.id; 
                            columnRule.columnRuleType = "readWrite"; 

                            CommonFunctionUtil.add(createColumnRuleList, CommonFunctionUtil.clone(columnRule));
                        } 

                    } 

                    CommonFunctionUtil.add(saveEntityMetaList, CommonFunctionUtil.clone(saveEntityMeta));
                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("实体元数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(saveEntityMetaList))).toString()));
                if (CommonFunctionUtil.hasValue(saveEntityMetaList)) {
                    lCAPEntityMetaService.batchCreate(saveEntityMetaList);
                } else {
                } 

                if (CommonFunctionUtil.hasValue(createColumnRuleList)) {
                    lCAPColumnRuleService.batchCreate(createColumnRuleList);
                } else {
                } 

            } 

        } else {
            logicMetaList = lCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper.getAnonymousStructure_F596B746DC08704D55A3AF5333D966BF(saveEntityOrLogicNameList); 
            if (CommonFunctionUtil.hasValue(logicMetaList)) {
                LCAP_LOGGER.info(CommonFunctionUtil.toString("有的逻辑元数据不变，没有的新增"));
                entityOrLogicNameList = CommonFunctionUtil.listTransform(logicMetaList, (item) -> item.lCAPLogicMeta.logicName); 
                for (Long index = 0L; index < saveLogicList.size(); index++) {
                    LambdaParamWrapper<LogicStructure> item = new LambdaParamWrapper<>(saveLogicList.get(index.intValue()));
                    if (CommonFunctionUtil.contains(entityOrLogicNameList, item.param.logicName)) {
                        updateLogicMeta = CommonFunctionUtil.listFind(logicMetaList, (item1) -> (CommonFunctionUtil.equals(item1.lCAPLogicMeta.logicName, item.param.logicName))).lCAPLogicMeta; 
                        updateLogicMeta.logicDescription = item.param.logicDescription; 
                        updateLogicMeta.logicName = item.param.logicName; 
                        updateLogicMeta.returnShape = item.param.returnShape; 
                        updateLogicMeta.isSimple = (((CommonFunctionUtil.equals(item.param.returnShape, "void")) || (CommonFunctionUtil.equals(item.param.returnShape, "simpleValue"))) || ((CommonFunctionUtil.equals(item.param.returnShape, "listOfSimpleValues")) || (CommonFunctionUtil.equals(item.param.returnShape, "pageOfSimpleValues")))); 

                        CommonFunctionUtil.clear(updateLogicMeta.properties, "shallow");
                        for (Long index1 = 0L; index1 < item.param.properties.size(); index1++) {
                            LogicPropertyStructure item1 = item.param.properties.get(index1.intValue());
                            CommonFunctionUtil.clear(nameList, "shallow");
                            nameList = CommonFunctionUtil.split(item1.propertyName, ".", false); 
                            if (((CommonFunctionUtil.indexOf(item1.propertyName, "[]", 0L, true).compareTo(0L) < 0) && (CommonFunctionUtil.length(nameList).compareTo(2L) <= 0))) {
                                CommonFunctionUtil.add(updateLogicMeta.properties, item1);
                            } else {
                            } 

                        } 

                        for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                            AnonymousStructure_70791B893F53C2EFB9E501591763B020 item1 = roleList.get(index1.intValue());
                            CommonFunctionUtil.clear(dataPermission, "shallow");
                            CommonFunctionUtil.clear(columnRuleList, "shallow");
                            CommonFunctionUtil.clear(exitcolumnNameList, "shallow");
                            CommonFunctionUtil.clear(saveColumnNameList, "shallow");
                            dataPermission = lCAPGetDataPermissionByResourceNameCustomizeService.lCAPGetDataPermissionByResourceName(updateLogicMeta.logicName, "logic", item1.lCAPRole.id); 
                            if (CommonFunctionUtil.hasValue(dataPermission.id)) {
                            } else {
                                dataPermission.relation = "and"; 
                                dataPermission.rowRuleType = "all"; 
                                dataPermission.resourceType = "logic"; 
                                dataPermission.roleId = item1.lCAPRole.id; 
                                dataPermission.resourceName = item.param.logicName; 

                                dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                            } 

                            columnRuleList = lCAPGetColumnRuleByDataPermissionIdCustomizeService.lCAPGetColumnRuleByDataPermissionId(dataPermission.id); 
                            if (CommonFunctionUtil.hasValue(columnRuleList)) {
                                exitcolumnNameList = CommonFunctionUtil.listTransform(columnRuleList, (item2) -> item2.propertyName); 
                            } else {
                            } 

                            for (Long index2 = 0L; index2 < updateLogicMeta.properties.size(); index2++) {
                                LogicPropertyStructure item2 = updateLogicMeta.properties.get(index2.intValue());
                                CommonFunctionUtil.clear(columnRule, "shallow");
                                if (CommonFunctionUtil.contains(exitcolumnNameList, item2.propertyName)) {
                                } else {
                                    columnRule.dataPermissionId = dataPermission.id; 
                                    columnRule.propertyName = item2.propertyName; 
                                    columnRule.columnRuleType = "read"; 

                                    CommonFunctionUtil.add(createColumnRuleList, CommonFunctionUtil.clone(columnRule));
                                } 

                            } 

                            if (CommonFunctionUtil.hasValue(updateLogicMeta.properties)) {
                                saveColumnNameList = CommonFunctionUtil.listTransform(updateLogicMeta.properties, (item2) -> item2.propertyName); 
                            } else {
                            } 

                            for (Long index2 = 0L; index2 < columnRuleList.size(); index2++) {
                                LCAPColumnRule item2 = columnRuleList.get(index2.intValue());
                                if (CommonFunctionUtil.contains(saveColumnNameList, item2.propertyName)) {
                                } else {
                                    CommonFunctionUtil.add(deleteColumnRuleIdList, CommonFunctionUtil.clone(item2.id));
                                } 

                            } 

                        } 

                        if (CommonFunctionUtil.hasValue(updateLogicMeta.id)) {
                            CommonFunctionUtil.add(updateLogicMetaList, CommonFunctionUtil.clone(updateLogicMeta));
                        } else {
                        } 

                    } else {
                        CommonFunctionUtil.clear(saveLogicMeta.properties, "shallow");
                        saveLogicMeta.logicDescription = item.param.logicDescription; 
                        saveLogicMeta.logicName = item.param.logicName; 
                        saveLogicMeta.returnShape = item.param.returnShape; 
                        saveLogicMeta.isSimple = (((CommonFunctionUtil.equals(item.param.returnShape, "void")) || (CommonFunctionUtil.equals(item.param.returnShape, "simpleValue"))) || ((CommonFunctionUtil.equals(item.param.returnShape, "listOfSimpleValues")) || (CommonFunctionUtil.equals(item.param.returnShape, "pageOfSimpleValues")))); 

                        for (Long index1 = 0L; index1 < item.param.properties.size(); index1++) {
                            LogicPropertyStructure item1 = item.param.properties.get(index1.intValue());
                            CommonFunctionUtil.clear(nameList, "shallow");
                            nameList = CommonFunctionUtil.split(item1.propertyName, ".", false); 
                            if (((CommonFunctionUtil.indexOf(item1.propertyName, "[]", 0L, true).compareTo(0L) < 0) && (CommonFunctionUtil.length(nameList).compareTo(2L) <= 0))) {
                                CommonFunctionUtil.add(saveLogicMeta.properties, item1);
                            } else {
                            } 

                        } 

                        for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                            AnonymousStructure_70791B893F53C2EFB9E501591763B020 item1 = roleList.get(index1.intValue());
                            CommonFunctionUtil.clear(dataPermission, "shallow");
                            dataPermission.relation = "and"; 
                            dataPermission.rowRuleType = "all"; 
                            dataPermission.resourceType = "logic"; 
                            dataPermission.roleId = item1.lCAPRole.id; 
                            dataPermission.resourceName = item.param.logicName; 

                            dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                            for (Long index2 = 0L; index2 < saveLogicMeta.properties.size(); index2++) {
                                LogicPropertyStructure item2 = saveLogicMeta.properties.get(index2.intValue());
                                CommonFunctionUtil.clear(columnRule, "shallow");
                                columnRule.propertyName = item2.propertyName; 
                                columnRule.dataPermissionId = dataPermission.id; 
                                columnRule.columnRuleType = "read"; 

                                CommonFunctionUtil.add(createColumnRuleList, CommonFunctionUtil.clone(columnRule));
                            } 

                        } 

                        CommonFunctionUtil.add(saveLogicMetaList, CommonFunctionUtil.clone(saveLogicMeta));
                    } 

                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("保存的逻辑元数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(saveLogicMetaList))).toString()));
                if (CommonFunctionUtil.hasValue(saveLogicMetaList)) {
                    lCAPLogicMetaService.batchCreate(saveLogicMetaList);
                } else {
                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("更新的逻辑元数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(updateLogicMetaList))).toString()));
                if (CommonFunctionUtil.hasValue(updateLogicMetaList)) {
                    lCAPLogicMetaService.batchUpdate(updateLogicMetaList, null);
                } else {
                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("删除的逻辑列权限数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(deleteColumnRuleIdList))).toString()));
                if (CommonFunctionUtil.hasValue(deleteColumnRuleIdList)) {
                    lCAPColumnRuleService.batchDelete(deleteColumnRuleIdList);
                } else {
                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("保存的逻辑列权限数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(createColumnRuleList))).toString()));
                if (CommonFunctionUtil.hasValue(createColumnRuleList)) {
                    lCAPColumnRuleService.batchCreate(createColumnRuleList);
                } else {
                } 

            } else {
                LCAP_LOGGER.info(CommonFunctionUtil.toString("无逻辑元数据，全部新增"));
                for (Long index = 0L; index < saveLogicList.size(); index++) {
                    LambdaParamWrapper<LogicStructure> item = new LambdaParamWrapper<>(saveLogicList.get(index.intValue()));
                    CommonFunctionUtil.clear(saveLogicMeta.properties, "shallow");
                    saveLogicMeta.logicDescription = item.param.logicDescription; 
                    saveLogicMeta.logicName = item.param.logicName; 
                    saveLogicMeta.returnShape = item.param.returnShape; 
                    saveLogicMeta.isSimple = (((CommonFunctionUtil.equals(item.param.returnShape, "void")) || (CommonFunctionUtil.equals(item.param.returnShape, "simpleValue"))) || ((CommonFunctionUtil.equals(item.param.returnShape, "listOfSimpleValues")) || (CommonFunctionUtil.equals(item.param.returnShape, "pageOfSimpleValues")))); 

                    for (Long index1 = 0L; index1 < item.param.properties.size(); index1++) {
                        LogicPropertyStructure item1 = item.param.properties.get(index1.intValue());
                        CommonFunctionUtil.clear(nameList, "shallow");
                        nameList = CommonFunctionUtil.split(item1.propertyName, ".", false); 
                        if (((CommonFunctionUtil.indexOf(item1.propertyName, "[]", 0L, true).compareTo(0L) < 0) && (CommonFunctionUtil.length(nameList).compareTo(2L) <= 0))) {
                            CommonFunctionUtil.add(saveLogicMeta.properties, item1);
                        } else {
                        } 

                    } 

                    for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                        AnonymousStructure_70791B893F53C2EFB9E501591763B020 item1 = roleList.get(index1.intValue());
                        CommonFunctionUtil.clear(dataPermission, "shallow");
                        dataPermission.relation = "and"; 
                        dataPermission.rowRuleType = "all"; 
                        dataPermission.roleId = item1.lCAPRole.id; 
                        dataPermission.resourceType = "logic"; 
                        dataPermission.resourceName = item.param.logicName; 

                        dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                        for (Long index2 = 0L; index2 < saveLogicMeta.properties.size(); index2++) {
                            LogicPropertyStructure item2 = saveLogicMeta.properties.get(index2.intValue());
                            CommonFunctionUtil.clear(columnRule, "shallow");
                            columnRule.propertyName = item2.propertyName; 
                            columnRule.dataPermissionId = dataPermission.id; 
                            columnRule.columnRuleType = "read"; 

                            CommonFunctionUtil.add(createColumnRuleList, CommonFunctionUtil.clone(columnRule));
                        } 

                    } 

                    CommonFunctionUtil.add(saveLogicMetaList, CommonFunctionUtil.clone(saveLogicMeta));
                } 

                LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("逻辑元数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(saveLogicMetaList))).toString()));
                if (CommonFunctionUtil.hasValue(saveLogicMetaList)) {
                    lCAPLogicMetaService.batchCreate(saveLogicMetaList);
                } else {
                } 

                if (CommonFunctionUtil.hasValue(createColumnRuleList)) {
                    lCAPColumnRuleService.batchCreate(createColumnRuleList);
                } else {
                } 

            } 

        } 

        return ;
    } 

}
