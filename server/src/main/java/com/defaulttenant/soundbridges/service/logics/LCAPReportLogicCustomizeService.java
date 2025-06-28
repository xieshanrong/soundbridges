package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicStructure; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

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
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("上报逻辑数据：")).append(CommonFunctionUtil.toString(JacksonUtils.toJson(logicContextList))).toString()));
        if (CommonFunctionUtil.hasValue(logicContextList)) {
            saveLogicNameList = CommonFunctionUtil.listTransform(logicContextList, (item) -> item.logicName); 
            lCAPJudgeDelEntityOrLogicMetaCustomizeService.lCAPJudgeDelEntityOrLogicMeta(saveLogicNameList, false);
            lCAPJudgeSaveEntityOrLogicMetaCustomizeService.lCAPJudgeSaveEntityOrLogicMeta(null, saveLogicNameList, logicContextList, false);
        } else {
            LCAP_LOGGER.info(CommonFunctionUtil.toString("无数据权限开启，清空逻辑元数据和数据权限"));
            lCAPDeleteDataPermissionCustomizeService.lCAPDeleteDataPermission(false);
        } 

        result = true; 
        return result;
    } 

}
