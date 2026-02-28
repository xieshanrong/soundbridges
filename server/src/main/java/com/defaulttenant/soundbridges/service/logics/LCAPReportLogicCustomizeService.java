package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicStructure; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPReportLogicCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPJudgeDelEntityOrLogicMetaCustomizeService lCAPJudgeDelEntityOrLogicMetaCustomizeService;

    @Autowired
    private LCAPJudgeSaveEntityOrLogicMetaCustomizeService lCAPJudgeSaveEntityOrLogicMetaCustomizeService;

    @Autowired
    private LCAPDeleteDataPermissionCustomizeService lCAPDeleteDataPermissionCustomizeService;

    public Boolean lCAPReportLogic(List<LogicStructure> logicContextList) {
        List<String> saveLogicNameList = new ArrayList<>();
        Boolean result = false;
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("上报逻辑数据：")).append(Buildins.function().toString(JacksonUtils.toJson(logicContextList))).toString()));
        if (Buildins.function().hasValue(logicContextList)) {
            saveLogicNameList = Buildins.function().listTransform(logicContextList, (item) -> item.logicName); 
            lCAPJudgeDelEntityOrLogicMetaCustomizeService.lCAPJudgeDelEntityOrLogicMeta(saveLogicNameList, false);
            lCAPJudgeSaveEntityOrLogicMetaCustomizeService.lCAPJudgeSaveEntityOrLogicMeta(null, saveLogicNameList, logicContextList, false);
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("无数据权限开启，清空逻辑元数据和数据权限"));
            lCAPDeleteDataPermissionCustomizeService.lCAPDeleteDataPermission(false);
        } 

        result = true; 
        return result;
    } 

}
