package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityStructure; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPReportEntityCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPJudgeDelEntityOrLogicMetaCustomizeService lCAPJudgeDelEntityOrLogicMetaCustomizeService;

    @Autowired
    private LCAPJudgeSaveEntityOrLogicMetaCustomizeService lCAPJudgeSaveEntityOrLogicMetaCustomizeService;

    @Autowired
    private LCAPDeleteDataPermissionCustomizeService lCAPDeleteDataPermissionCustomizeService;

    public Boolean lCAPReportEntity(List<EntityStructure> entityContextList) {
        List<String> saveEntityNameList = new ArrayList<>();
        Boolean result = false;
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上报实体数据：")).append(Buildins.function().toString(JacksonUtils.toJson(entityContextList))).toString()));
        if (Buildins.function().hasValue(entityContextList)) {
            saveEntityNameList = Buildins.function().listTransform(entityContextList, (item) -> item.entityName); 
            lCAPJudgeDelEntityOrLogicMetaCustomizeService.lCAPJudgeDelEntityOrLogicMeta(saveEntityNameList, true);
            lCAPJudgeSaveEntityOrLogicMetaCustomizeService.lCAPJudgeSaveEntityOrLogicMeta(entityContextList, saveEntityNameList, null, true);
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("无数据权限开启，清空实体元数据和数据权限"));
            lCAPDeleteDataPermissionCustomizeService.lCAPDeleteDataPermission(true);
        } 

        result = true; 
        return result;
    } 

}
