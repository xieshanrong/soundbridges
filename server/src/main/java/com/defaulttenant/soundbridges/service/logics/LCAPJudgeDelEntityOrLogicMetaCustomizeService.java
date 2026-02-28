package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0695500381F1AB551742491037C6E904; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45; 
import com.defaulttenant.soundbridges.repository.LCAPJudgeDelEntityOrLogicMetaCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter.Property; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.IdentifierQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.matching.InQueryFilter; 
import com.defaulttenant.soundbridges.service.entities.LCAPColumnRuleService; 
import com.defaulttenant.soundbridges.service.entities.LCAPDataPermissionService; 
import com.defaulttenant.soundbridges.service.entities.LCAPEntityMetaService; 
import com.defaulttenant.soundbridges.service.entities.LCAPLogicMetaService; 
import com.defaulttenant.soundbridges.service.entities.LCAPRowRuleItemService; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPJudgeDelEntityOrLogicMetaCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPJudgeDelEntityOrLogicMetaCustomizeServiceMapper lCAPJudgeDelEntityOrLogicMetaCustomizeServiceMapper;

    @Autowired
    private LCAPEntityMetaService lCAPEntityMetaService;

    @Autowired
    private LCAPDataPermissionService lCAPDataPermissionService;

    @Autowired
    private LCAPColumnRuleService lCAPColumnRuleService;

    @Autowired
    private LCAPRowRuleItemService lCAPRowRuleItemService;

    @Autowired
    private LCAPLogicMetaService lCAPLogicMetaService;

    public void lCAPJudgeDelEntityOrLogicMeta(List<String> saveEntityOrLogicNameList, Boolean isEntityMeta) {
        List<AnonymousStructure_0695500381F1AB551742491037C6E904> entityMetaList = new ArrayList<>();
        List<Long> delEntityOrLogicMetaList = new ArrayList<>();
        List<Long> delDataPerList = new ArrayList<>();
        List<String> entityOrLogicNameList = new ArrayList<>();
        List<AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE> dataPerNameList = new ArrayList<>();
        List<AnonymousStructure_AE56CB94A33179D0A9EED126A5544B45> logicMetaList = new ArrayList<>();
        if (isEntityMeta) {
            entityMetaList = lCAPJudgeDelEntityOrLogicMetaCustomizeServiceMapper.getAnonymousStructure_0695500381F1AB551742491037C6E904(saveEntityOrLogicNameList); 
            if (Buildins.function().hasValue(entityMetaList)) {
                LCAP_LOGGER.info(Buildins.function().toString("删除关闭的实体元数据和数据权限"));
                entityOrLogicNameList = Buildins.function().listTransform(entityMetaList, (item) -> item.lCAPEntityMeta.entityName); 
                delEntityOrLogicMetaList = Buildins.function().listTransform(entityMetaList, (item) -> item.lCAPEntityMeta.id); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("删除实体元数据")).append(Buildins.function().toString(JacksonUtils.toJson(delEntityOrLogicMetaList))).toString()));
                lCAPEntityMetaService.batchDelete(delEntityOrLogicMetaList);
                dataPerNameList = lCAPJudgeDelEntityOrLogicMetaCustomizeServiceMapper.getAnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE(entityOrLogicNameList); 
                if (Buildins.function().hasValue(dataPerNameList)) {
                    delDataPerList = Buildins.function().listTransform(dataPerNameList, (item) -> item.lCAPDataPermission.id); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("删除数据权限")).append(Buildins.function().toString(JacksonUtils.toJson(delDataPerList))).toString()));
                    lCAPDataPermissionService.batchDelete(delDataPerList);
                    lCAPColumnRuleService.deleteBy(new InQueryFilter().left(new ColumnQueryFilter("", "", "dataPermissionId", "dataPermissionId", new ColumnQueryFilter.Property("", "dataPermissionId"))).right(new IdentifierQueryFilter("delDataPerList", delDataPerList)));
                    lCAPRowRuleItemService.deleteBy(new InQueryFilter().left(new ColumnQueryFilter("", "", "dataPermissionId", "dataPermissionId", new ColumnQueryFilter.Property("", "dataPermissionId"))).right(new IdentifierQueryFilter("delDataPerList", delDataPerList)));
                } else {
                } 

            } else {
                LCAP_LOGGER.info(Buildins.function().toString("无删除的实体元数据"));
            } 

        } else {
            logicMetaList = lCAPJudgeDelEntityOrLogicMetaCustomizeServiceMapper.getAnonymousStructure_AE56CB94A33179D0A9EED126A5544B45(saveEntityOrLogicNameList); 
            if (Buildins.function().hasValue(logicMetaList)) {
                LCAP_LOGGER.info(Buildins.function().toString("删除关闭的逻辑元数据和数据权限"));
                entityOrLogicNameList = Buildins.function().listTransform(logicMetaList, (item) -> item.lCAPLogicMeta.logicName); 
                delEntityOrLogicMetaList = Buildins.function().listTransform(logicMetaList, (item) -> item.lCAPLogicMeta.id); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("删除逻辑元数据")).append(Buildins.function().toString(JacksonUtils.toJson(delEntityOrLogicMetaList))).toString()));
                lCAPLogicMetaService.batchDelete(delEntityOrLogicMetaList);
                dataPerNameList = lCAPJudgeDelEntityOrLogicMetaCustomizeServiceMapper.getAnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE1(entityOrLogicNameList); 
                if (Buildins.function().hasValue(dataPerNameList)) {
                    delDataPerList = Buildins.function().listTransform(dataPerNameList, (item) -> item.lCAPDataPermission.id); 
                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("删除数据权限")).append(Buildins.function().toString(JacksonUtils.toJson(delDataPerList))).toString()));
                    lCAPDataPermissionService.batchDelete(delDataPerList);
                    lCAPColumnRuleService.deleteBy(new InQueryFilter().left(new ColumnQueryFilter("", "", "dataPermissionId", "dataPermissionId", new ColumnQueryFilter.Property("", "dataPermissionId"))).right(new IdentifierQueryFilter("delDataPerList", delDataPerList)));
                    lCAPRowRuleItemService.deleteBy(new InQueryFilter().left(new ColumnQueryFilter("", "", "dataPermissionId", "dataPermissionId", new ColumnQueryFilter.Property("", "dataPermissionId"))).right(new IdentifierQueryFilter("delDataPerList", delDataPerList)));
                } else {
                } 

            } else {
                LCAP_LOGGER.info(Buildins.function().toString("无删除的逻辑元数据"));
            } 

        } 

        return ;
    } 

}
