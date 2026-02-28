package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityStructure; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class ReportEntityOverriddenLcap_annotation_data_permissionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPReportEntityCustomizeService lCAPReportEntityCustomizeService;

    public Boolean reportEntityOverriddenLcap_annotation_data_permission(List<EntityStructure> entityContextList) {
        Boolean result = false;
        result = lCAPReportEntityCustomizeService.lCAPReportEntity(entityContextList); 
        return result;
    } 

}
