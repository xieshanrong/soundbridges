package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.service.entities.LCAPRolePerMappingService; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper; 

@Service
public class LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper lCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper;

    @Autowired
    private LCAPRolePerMappingService lCAPRolePerMappingService;

    public void lCAPGetMappingDeleteByRoleIdAndPermissionId(Long roleId, Long permissionId) {
        List<Long> search = new ArrayList<>();
        if (CommonFunctionUtil.hasValue(roleId, permissionId)) {
            search = lCAPGetMappingDeleteByRoleIdAndPermissionIdCustomizeServiceMapper.getLong(permissionId, roleId); 
            if (CommonFunctionUtil.hasValue(search)) {
                lCAPRolePerMappingService.batchDelete(search);
            } else {
            } 

        } else {
        } 

        return ;
    } 

}
