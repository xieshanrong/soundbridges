package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPRolePerMappingService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper lCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper;

    @Autowired
    private LCAPRolePerMappingService lCAPRolePerMappingService;

    public void lCAPGetMappingDeleteByRoleIdAndPermissionId(Long roleId, Long permissionId) {
        List<Long> search = new ArrayList<>();
        if (Buildins.function().hasValue(roleId, permissionId)) {
            search = lCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper.getLong(permissionId, roleId); 
            if (Buildins.function().hasValue(search)) {
                lCAPRolePerMappingService.batchDelete(search);
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
