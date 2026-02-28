package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDataPermission; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE; 
import com.defaulttenant.soundbridges.repository.LCAPGetDataPermissionByResourceNameCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetDataPermissionByResourceNameCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDataPermissionByResourceNameCustomizeServiceMapper lCAPGetDataPermissionByResourceNameCustomizeServiceMapper;

    public LCAPDataPermission lCAPGetDataPermissionByResourceName(String resourceName, String resourceType, Long roleId) {
        List<AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE> search = new ArrayList<>();
        LCAPDataPermission result = new LCAPDataPermission();
        if (Buildins.function().hasValue(roleId, resourceType, resourceName)) {
            search = lCAPGetDataPermissionByResourceNameCustomizeServiceMapper.getAnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE(roleId, resourceName, resourceType); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listHead(search).lCAPDataPermission; 
            } else {
                result = Buildins.function().New(LCAPDataPermission.class); 
            } 

        } else {
            result = Buildins.function().New(LCAPDataPermission.class); 
        } 

        return result;
    } 

}
