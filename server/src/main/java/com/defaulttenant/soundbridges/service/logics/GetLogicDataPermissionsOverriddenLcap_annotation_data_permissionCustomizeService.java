package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.netease.lowcode.annotation.datapermission.common.structure.ResourceDataPermission; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetLogicDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetLogicDataPermissionsCustomizeService lCAPGetLogicDataPermissionsCustomizeService;

    public List<ResourceDataPermission> getLogicDataPermissionsOverriddenLcap_annotation_data_permission(List<String> logicNames) {
        List<ResourceDataPermission> result = new ArrayList<>();
        result = lCAPGetLogicDataPermissionsCustomizeService.lCAPGetLogicDataPermissions(logicNames); 
        return result;
    } 

}
