package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicStructure; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ReportLogicOverriddenLcap_annotation_data_permissionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPReportLogicCustomizeService lCAPReportLogicCustomizeService;

    public Boolean reportLogicOverriddenLcap_annotation_data_permission(List<LogicStructure> logicContextList) {
        Boolean result = false;
        result = lCAPReportLogicCustomizeService.lCAPReportLogic(logicContextList); 
        return result;
    } 

}
