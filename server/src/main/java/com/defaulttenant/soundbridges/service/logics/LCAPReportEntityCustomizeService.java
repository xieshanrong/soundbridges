package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityStructure; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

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
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("上报实体数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(entityContextList))).toString()));
        if (CommonFunctionUtil.hasValue(entityContextList)) {
            saveEntityNameList = CommonFunctionUtil.listTransform(entityContextList, (item) -> item.entityName); 
            lCAPJudgeDelEntityOrLogicMetaCustomizeService.lCAPJudgeDelEntityOrLogicMeta(saveEntityNameList, true);
            lCAPJudgeSaveEntityOrLogicMetaCustomizeService.lCAPJudgeSaveEntityOrLogicMeta(entityContextList, saveEntityNameList, null, true);
        } else {
            LCAP_LOGGER.info(CommonFunctionUtil.toString("无数据权限开启，清空实体元数据和数据权限"));
            lCAPDeleteDataPermissionCustomizeService.lCAPDeleteDataPermission(true);
        } 

        result = true; 
        return result;
    } 

}
