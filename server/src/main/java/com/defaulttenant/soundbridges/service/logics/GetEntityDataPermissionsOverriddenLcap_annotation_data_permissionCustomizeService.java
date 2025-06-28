package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.netease.lowcode.annotation.datapermission.common.structure.ResourceDataPermission; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetEntityDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetEntityDataPermissionsCustomizeService lCAPGetEntityDataPermissionsCustomizeService;

    public List<ResourceDataPermission> getEntityDataPermissionsOverriddenLcap_annotation_data_permission(List<String> entityNames) {
        List<ResourceDataPermission> result = new ArrayList<>();
        result = lCAPGetEntityDataPermissionsCustomizeService.lCAPGetEntityDataPermissions(entityNames); 
        return result;
    } 

}
