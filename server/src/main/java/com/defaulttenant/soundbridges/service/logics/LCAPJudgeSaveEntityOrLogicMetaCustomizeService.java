package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPColumnRule; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.domain.entities.LCAPEntityMeta; 
import com.defaulttenant.soundbridges.domain.entities.LCAPLogicMeta; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0695500381F1AB551742491037C6E904; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_46AD55010541A3F74DAF15343A168E9E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45; 
import com.defaulttenant.soundbridges.repository.LCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPColumnRuleService; 
import com.defaulttenant.soundbridges.service.entities.LCAPEntityMetaService; 
import com.defaulttenant.soundbridges.service.entities.LCAPLogicMetaService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityPropertyStructure; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityStructure; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicPropertyStructure; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicStructure; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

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
        List<AnonymousStructure_0695500381F1AB551742491037C6E904> entityMetaList = new ArrayList<>();
        LCAPEntityMeta saveEntityMeta = new LCAPEntityMeta();
        List<LCAPEntityMeta> saveEntityMetaList = new ArrayList<>();
        List<String> entityOrLogicNameList = new ArrayList<>();
        List<AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45> logicMetaList = new ArrayList<>();
        LCAPLogicMeta saveLogicMeta = new LCAPLogicMeta();
        List<LCAPLogicMeta> saveLogicMetaList = new ArrayList<>();
        LCAPEntityMeta updateEntityMeta = new LCAPEntityMeta();
        List<LCAPEntityMeta> updateEntityMetaList = new ArrayList<>();
        LCAPLogicMeta updateLogicMeta = new LCAPLogicMeta();
        List<LCAPLogicMeta> updateLogicMetaList = new ArrayList<>();
        List<String> nameList = new ArrayList<>();
        List<AnonymousStructure_46AD55010541A3F74DAF15343A168E9E> roleList = new ArrayList<>();
        LCAPDataPermission dataPermission = new LCAPDataPermission();
        LCAPColumnRule columnRule = new LCAPColumnRule();
        List<LCAPColumnRule> columnRuleList = new ArrayList<>();
        List<String> exitcolumnNameList = new ArrayList<>();
        List<LCAPColumnRule> createColumnRuleList = new ArrayList<>();
        List<String> saveColumnNameList = new ArrayList<>();
        List<Long> deleteColumnRuleIdList = new ArrayList<>();
        roleList = lCAPLoadRoleManagementTableViewCustomizeService.lCAPLoadRoleManagementTableView(1L, 999999999L, null, null, null).list; 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("所有角色：")).append(Buildins.function().toString(JacksonUtils.toJson(roleList))).toString()));
        if (isEntityMeta) {
            entityMetaList = lCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper.getAnonymousStructure_0695500381F1AB551742491037C6E904(saveEntityOrLogicNameList); 
            if (Buildins.function().hasValue(entityMetaList)) {
                LCAP_LOGGER.info(Buildins.function().toString("有的实体元数据不变，没有的新增"));
                entityOrLogicNameList = Buildins.function().listTransform(entityMetaList, (item) -> item.lCAPEntityMeta.entityName); 
                for (Long index = 0L; index < saveEntityList.size(); index++) {
                    LambdaParamWrapper<EntityStructure> item = new LambdaParamWrapper<>(saveEntityList.get(index.intValue()));
                    if (Buildins.function().contains(entityOrLogicNameList, item.param.entityName)) {
                        updateEntityMeta = Buildins.function().listFind(entityMetaList, (item1) -> (Buildins.function().equals(item1.lCAPEntityMeta.entityName, item.param.entityName))).lCAPEntityMeta; 
                        updateEntityMeta.entityDescription = item.param.entityDescription; 
                        updateEntityMeta.entityName = item.param.entityName; 
                        updateEntityMeta.tableName = item.param.tableName; 
                        updateEntityMeta.properties = item.param.properties; 

                        for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                            AnonymousStructure_46AD55010541A3F74DAF15343A168E9E item1 = roleList.get(index1.intValue());
                            Buildins.function().clear(dataPermission, "shallow");
                            Buildins.function().clear(columnRuleList, "shallow");
                            Buildins.function().clear(exitcolumnNameList, "shallow");
                            Buildins.function().clear(saveColumnNameList, "shallow");
                            dataPermission = lCAPGetDataPermissionByResourceNameCustomizeService.lCAPGetDataPermissionByResourceName(updateEntityMeta.entityName, "entity", item1.lCAPRole.id); 
                            if (Buildins.function().hasValue(dataPermission.id)) {
                            } else {
                                dataPermission.relation = "and"; 
                                dataPermission.rowRuleType = "all"; 
                                dataPermission.resourceType = "entity"; 
                                dataPermission.roleId = item1.lCAPRole.id; 
                                dataPermission.resourceName = item.param.entityName; 

                                dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                            } 

                            columnRuleList = lCAPGetColumnRuleByDataPermissionIdCustomizeService.lCAPGetColumnRuleByDataPermissionId(dataPermission.id); 
                            if (Buildins.function().hasValue(columnRuleList)) {
                                exitcolumnNameList = Buildins.function().listTransform(columnRuleList, (item2) -> item2.propertyName); 
                            } else {
                            } 

                            for (Long index2 = 0L; index2 < updateEntityMeta.properties.size(); index2++) {
                                EntityPropertyStructure item2 = updateEntityMeta.properties.get(index2.intValue());
                                Buildins.function().clear(columnRule, "shallow");
                                if (Buildins.function().contains(exitcolumnNameList, item2.propertyName)) {
                                } else {
                                    columnRule.dataPermissionId = dataPermission.id; 
                                    columnRule.propertyName = item2.propertyName; 
                                    columnRule.columnRuleType = "readWrite"; 

                                    Buildins.function().add(createColumnRuleList, Buildins.function().clone(columnRule));
                                } 

                            } 

                            if (Buildins.function().hasValue(updateEntityMeta.properties)) {
                                saveColumnNameList = Buildins.function().listTransform(updateEntityMeta.properties, (item2) -> item2.propertyName); 
                            } else {
                            } 

                            for (Long index2 = 0L; index2 < columnRuleList.size(); index2++) {
                                LCAPColumnRule item2 = columnRuleList.get(index2.intValue());
                                if (Buildins.function().contains(saveColumnNameList, item2.propertyName)) {
                                } else {
                                    Buildins.function().add(deleteColumnRuleIdList, Buildins.function().clone(item2.id));
                                } 

                            } 

                        } 

                        if (Buildins.function().hasValue(updateEntityMeta.id)) {
                            Buildins.function().add(updateEntityMetaList, Buildins.function().clone(updateEntityMeta));
                        } else {
                        } 

                    } else {
                        saveEntityMeta.entityDescription = item.param.entityDescription; 
                        saveEntityMeta.entityName = item.param.entityName; 
                        saveEntityMeta.properties = item.param.properties; 
                        saveEntityMeta.tableName = item.param.tableName; 

                        for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                            AnonymousStructure_46AD55010541A3F74DAF15343A168E9E item1 = roleList.get(index1.intValue());
                            Buildins.function().clear(dataPermission, "shallow");
                            dataPermission.relation = "and"; 
                            dataPermission.rowRuleType = "all"; 
                            dataPermission.resourceType = "entity"; 
                            dataPermission.roleId = item1.lCAPRole.id; 
                            dataPermission.resourceName = item.param.entityName; 

                            dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                            for (Long index2 = 0L; index2 < item.param.properties.size(); index2++) {
                                EntityPropertyStructure item2 = item.param.properties.get(index2.intValue());
                                Buildins.function().clear(columnRule, "shallow");
                                columnRule.propertyName = item2.propertyName; 
                                columnRule.dataPermissionId = dataPermission.id; 
                                columnRule.columnRuleType = "readWrite"; 

                                Buildins.function().add(createColumnRuleList, Buildins.function().clone(columnRule));
                            } 

                        } 

                        Buildins.function().add(saveEntityMetaList, Buildins.function().clone(saveEntityMeta));
                    } 

                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("保存的实体元数据：")).append(Buildins.function().toString(JacksonUtils.toJson(saveEntityMetaList))).toString()));
                if (Buildins.function().hasValue(saveEntityMetaList)) {
                    lCAPEntityMetaService.batchCreate(saveEntityMetaList);
                } else {
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新的实体元数据：")).append(Buildins.function().toString(JacksonUtils.toJson(updateEntityMetaList))).toString()));
                if (Buildins.function().hasValue(updateEntityMetaList)) {
                    lCAPEntityMetaService.batchUpdate(updateEntityMetaList, null);
                } else {
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("删除的实体列权限数据：")).append(Buildins.function().toString(JacksonUtils.toJson(deleteColumnRuleIdList))).toString()));
                if (Buildins.function().hasValue(deleteColumnRuleIdList)) {
                    lCAPColumnRuleService.batchDelete(deleteColumnRuleIdList);
                } else {
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("保存的实体列权限数据：")).append(Buildins.function().toString(JacksonUtils.toJson(createColumnRuleList))).toString()));
                if (Buildins.function().hasValue(createColumnRuleList)) {
                    lCAPColumnRuleService.batchCreate(createColumnRuleList);
                } else {
                } 

            } else {
                LCAP_LOGGER.info(Buildins.function().toString("无实体元数据，全部新增"));
                for (Long index = 0L; index < saveEntityList.size(); index++) {
                    EntityStructure item = saveEntityList.get(index.intValue());
                    saveEntityMeta.entityDescription = item.entityDescription; 
                    saveEntityMeta.entityName = item.entityName; 
                    saveEntityMeta.properties = item.properties; 
                    saveEntityMeta.tableName = item.tableName; 

                    for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                        AnonymousStructure_46AD55010541A3F74DAF15343A168E9E item1 = roleList.get(index1.intValue());
                        Buildins.function().clear(dataPermission, "shallow");
                        dataPermission.relation = "and"; 
                        dataPermission.rowRuleType = "all"; 
                        dataPermission.resourceType = "entity"; 
                        dataPermission.roleId = item1.lCAPRole.id; 
                        dataPermission.resourceName = item.entityName; 

                        dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                        for (Long index2 = 0L; index2 < item.properties.size(); index2++) {
                            EntityPropertyStructure item2 = item.properties.get(index2.intValue());
                            Buildins.function().clear(columnRule, "shallow");
                            columnRule.propertyName = item2.propertyName; 
                            columnRule.dataPermissionId = dataPermission.id; 
                            columnRule.columnRuleType = "readWrite"; 

                            Buildins.function().add(createColumnRuleList, Buildins.function().clone(columnRule));
                        } 

                    } 

                    Buildins.function().add(saveEntityMetaList, Buildins.function().clone(saveEntityMeta));
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("实体元数据：")).append(Buildins.function().toString(JacksonUtils.toJson(saveEntityMetaList))).toString()));
                if (Buildins.function().hasValue(saveEntityMetaList)) {
                    lCAPEntityMetaService.batchCreate(saveEntityMetaList);
                } else {
                } 

                if (Buildins.function().hasValue(createColumnRuleList)) {
                    lCAPColumnRuleService.batchCreate(createColumnRuleList);
                } else {
                } 

            } 

        } else {
            logicMetaList = lCAPJudgeSaveEntityOrLogicMetaCustomizeServiceMapper.getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B45(saveEntityOrLogicNameList); 
            if (Buildins.function().hasValue(logicMetaList)) {
                LCAP_LOGGER.info(Buildins.function().toString("有的逻辑元数据不变，没有的新增"));
                entityOrLogicNameList = Buildins.function().listTransform(logicMetaList, (item) -> item.lCAPLogicMeta.logicName); 
                for (Long index = 0L; index < saveLogicList.size(); index++) {
                    LambdaParamWrapper<LogicStructure> item = new LambdaParamWrapper<>(saveLogicList.get(index.intValue()));
                    if (Buildins.function().contains(entityOrLogicNameList, item.param.logicName)) {
                        updateLogicMeta = Buildins.function().listFind(logicMetaList, (item1) -> (Buildins.function().equals(item1.lCAPLogicMeta.logicName, item.param.logicName))).lCAPLogicMeta; 
                        updateLogicMeta.logicDescription = item.param.logicDescription; 
                        updateLogicMeta.logicName = item.param.logicName; 
                        updateLogicMeta.returnShape = item.param.returnShape; 
                        updateLogicMeta.isSimple = (((Buildins.function().equals(item.param.returnShape, "void")) || (Buildins.function().equals(item.param.returnShape, "simpleValue"))) || ((Buildins.function().equals(item.param.returnShape, "listOfSimpleValues")) || (Buildins.function().equals(item.param.returnShape, "pageOfSimpleValues")))); 

                        Buildins.function().clear(updateLogicMeta.properties, "shallow");
                        for (Long index1 = 0L; index1 < item.param.properties.size(); index1++) {
                            LogicPropertyStructure item1 = item.param.properties.get(index1.intValue());
                            Buildins.function().clear(nameList, "shallow");
                            nameList = Buildins.function().split(item1.propertyName, ".", false); 
                            if (((Buildins.function().indexOf(item1.propertyName, "[]", 0L, true).compareTo(0L) < 0) && (Buildins.function().length(nameList).compareTo(2L) <= 0))) {
                                Buildins.function().add(updateLogicMeta.properties, item1);
                            } else {
                            } 

                        } 

                        for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                            AnonymousStructure_46AD55010541A3F74DAF15343A168E9E item1 = roleList.get(index1.intValue());
                            Buildins.function().clear(dataPermission, "shallow");
                            Buildins.function().clear(columnRuleList, "shallow");
                            Buildins.function().clear(exitcolumnNameList, "shallow");
                            Buildins.function().clear(saveColumnNameList, "shallow");
                            dataPermission = lCAPGetDataPermissionByResourceNameCustomizeService.lCAPGetDataPermissionByResourceName(updateLogicMeta.logicName, "logic", item1.lCAPRole.id); 
                            if (Buildins.function().hasValue(dataPermission.id)) {
                            } else {
                                dataPermission.relation = "and"; 
                                dataPermission.rowRuleType = "all"; 
                                dataPermission.resourceType = "logic"; 
                                dataPermission.roleId = item1.lCAPRole.id; 
                                dataPermission.resourceName = item.param.logicName; 

                                dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                            } 

                            columnRuleList = lCAPGetColumnRuleByDataPermissionIdCustomizeService.lCAPGetColumnRuleByDataPermissionId(dataPermission.id); 
                            if (Buildins.function().hasValue(columnRuleList)) {
                                exitcolumnNameList = Buildins.function().listTransform(columnRuleList, (item2) -> item2.propertyName); 
                            } else {
                            } 

                            for (Long index2 = 0L; index2 < updateLogicMeta.properties.size(); index2++) {
                                LogicPropertyStructure item2 = updateLogicMeta.properties.get(index2.intValue());
                                Buildins.function().clear(columnRule, "shallow");
                                if (Buildins.function().contains(exitcolumnNameList, item2.propertyName)) {
                                } else {
                                    columnRule.dataPermissionId = dataPermission.id; 
                                    columnRule.propertyName = item2.propertyName; 
                                    columnRule.columnRuleType = "read"; 

                                    Buildins.function().add(createColumnRuleList, Buildins.function().clone(columnRule));
                                } 

                            } 

                            if (Buildins.function().hasValue(updateLogicMeta.properties)) {
                                saveColumnNameList = Buildins.function().listTransform(updateLogicMeta.properties, (item2) -> item2.propertyName); 
                            } else {
                            } 

                            for (Long index2 = 0L; index2 < columnRuleList.size(); index2++) {
                                LCAPColumnRule item2 = columnRuleList.get(index2.intValue());
                                if (Buildins.function().contains(saveColumnNameList, item2.propertyName)) {
                                } else {
                                    Buildins.function().add(deleteColumnRuleIdList, Buildins.function().clone(item2.id));
                                } 

                            } 

                        } 

                        if (Buildins.function().hasValue(updateLogicMeta.id)) {
                            Buildins.function().add(updateLogicMetaList, Buildins.function().clone(updateLogicMeta));
                        } else {
                        } 

                    } else {
                        Buildins.function().clear(saveLogicMeta.properties, "shallow");
                        saveLogicMeta.logicDescription = item.param.logicDescription; 
                        saveLogicMeta.logicName = item.param.logicName; 
                        saveLogicMeta.returnShape = item.param.returnShape; 
                        saveLogicMeta.isSimple = (((Buildins.function().equals(item.param.returnShape, "void")) || (Buildins.function().equals(item.param.returnShape, "simpleValue"))) || ((Buildins.function().equals(item.param.returnShape, "listOfSimpleValues")) || (Buildins.function().equals(item.param.returnShape, "pageOfSimpleValues")))); 

                        for (Long index1 = 0L; index1 < item.param.properties.size(); index1++) {
                            LogicPropertyStructure item1 = item.param.properties.get(index1.intValue());
                            Buildins.function().clear(nameList, "shallow");
                            nameList = Buildins.function().split(item1.propertyName, ".", false); 
                            if (((Buildins.function().indexOf(item1.propertyName, "[]", 0L, true).compareTo(0L) < 0) && (Buildins.function().length(nameList).compareTo(2L) <= 0))) {
                                Buildins.function().add(saveLogicMeta.properties, item1);
                            } else {
                            } 

                        } 

                        for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                            AnonymousStructure_46AD55010541A3F74DAF15343A168E9E item1 = roleList.get(index1.intValue());
                            Buildins.function().clear(dataPermission, "shallow");
                            dataPermission.relation = "and"; 
                            dataPermission.rowRuleType = "all"; 
                            dataPermission.resourceType = "logic"; 
                            dataPermission.roleId = item1.lCAPRole.id; 
                            dataPermission.resourceName = item.param.logicName; 

                            dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                            for (Long index2 = 0L; index2 < saveLogicMeta.properties.size(); index2++) {
                                LogicPropertyStructure item2 = saveLogicMeta.properties.get(index2.intValue());
                                Buildins.function().clear(columnRule, "shallow");
                                columnRule.propertyName = item2.propertyName; 
                                columnRule.dataPermissionId = dataPermission.id; 
                                columnRule.columnRuleType = "read"; 

                                Buildins.function().add(createColumnRuleList, Buildins.function().clone(columnRule));
                            } 

                        } 

                        Buildins.function().add(saveLogicMetaList, Buildins.function().clone(saveLogicMeta));
                    } 

                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("保存的逻辑元数据：")).append(Buildins.function().toString(JacksonUtils.toJson(saveLogicMetaList))).toString()));
                if (Buildins.function().hasValue(saveLogicMetaList)) {
                    lCAPLogicMetaService.batchCreate(saveLogicMetaList);
                } else {
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("更新的逻辑元数据：")).append(Buildins.function().toString(JacksonUtils.toJson(updateLogicMetaList))).toString()));
                if (Buildins.function().hasValue(updateLogicMetaList)) {
                    lCAPLogicMetaService.batchUpdate(updateLogicMetaList, null);
                } else {
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("删除的逻辑列权限数据：")).append(Buildins.function().toString(JacksonUtils.toJson(deleteColumnRuleIdList))).toString()));
                if (Buildins.function().hasValue(deleteColumnRuleIdList)) {
                    lCAPColumnRuleService.batchDelete(deleteColumnRuleIdList);
                } else {
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("保存的逻辑列权限数据：")).append(Buildins.function().toString(JacksonUtils.toJson(createColumnRuleList))).toString()));
                if (Buildins.function().hasValue(createColumnRuleList)) {
                    lCAPColumnRuleService.batchCreate(createColumnRuleList);
                } else {
                } 

            } else {
                LCAP_LOGGER.info(Buildins.function().toString("无逻辑元数据，全部新增"));
                for (Long index = 0L; index < saveLogicList.size(); index++) {
                    LogicStructure item = saveLogicList.get(index.intValue());
                    Buildins.function().clear(saveLogicMeta.properties, "shallow");
                    saveLogicMeta.logicDescription = item.logicDescription; 
                    saveLogicMeta.logicName = item.logicName; 
                    saveLogicMeta.returnShape = item.returnShape; 
                    saveLogicMeta.isSimple = (((Buildins.function().equals(item.returnShape, "void")) || (Buildins.function().equals(item.returnShape, "simpleValue"))) || ((Buildins.function().equals(item.returnShape, "listOfSimpleValues")) || (Buildins.function().equals(item.returnShape, "pageOfSimpleValues")))); 

                    for (Long index1 = 0L; index1 < item.properties.size(); index1++) {
                        LogicPropertyStructure item1 = item.properties.get(index1.intValue());
                        Buildins.function().clear(nameList, "shallow");
                        nameList = Buildins.function().split(item1.propertyName, ".", false); 
                        if (((Buildins.function().indexOf(item1.propertyName, "[]", 0L, true).compareTo(0L) < 0) && (Buildins.function().length(nameList).compareTo(2L) <= 0))) {
                            Buildins.function().add(saveLogicMeta.properties, item1);
                        } else {
                        } 

                    } 

                    for (Long index1 = 0L; index1 < roleList.size(); index1++) {
                        AnonymousStructure_46AD55010541A3F74DAF15343A168E9E item1 = roleList.get(index1.intValue());
                        Buildins.function().clear(dataPermission, "shallow");
                        dataPermission.relation = "and"; 
                        dataPermission.rowRuleType = "all"; 
                        dataPermission.roleId = item1.lCAPRole.id; 
                        dataPermission.resourceType = "logic"; 
                        dataPermission.resourceName = item.logicName; 

                        dataPermission = lCAPCreateDataPermissionCustomizeService.lCAPCreateDataPermission(dataPermission); 
                        for (Long index2 = 0L; index2 < saveLogicMeta.properties.size(); index2++) {
                            LogicPropertyStructure item2 = saveLogicMeta.properties.get(index2.intValue());
                            Buildins.function().clear(columnRule, "shallow");
                            columnRule.propertyName = item2.propertyName; 
                            columnRule.dataPermissionId = dataPermission.id; 
                            columnRule.columnRuleType = "read"; 

                            Buildins.function().add(createColumnRuleList, Buildins.function().clone(columnRule));
                        } 

                    } 

                    Buildins.function().add(saveLogicMetaList, Buildins.function().clone(saveLogicMeta));
                } 

                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("逻辑元数据：")).append(Buildins.function().toString(JacksonUtils.toJson(saveLogicMetaList))).toString()));
                if (Buildins.function().hasValue(saveLogicMetaList)) {
                    lCAPLogicMetaService.batchCreate(saveLogicMetaList);
                } else {
                } 

                if (Buildins.function().hasValue(createColumnRuleList)) {
                    lCAPColumnRuleService.batchCreate(createColumnRuleList);
                } else {
                } 

            } 

        } 

        return ;
    } 

}
