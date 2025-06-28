package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF; 
import com.defaulttenant.soundbridges.repository.LCAPGetPerResMappingByPermissionIdCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetPerResMappingByPermissionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPerResMappingByPermissionIdCustomizeServiceMapper lCAPGetPerResMappingByPermissionIdCustomizeServiceMapper;

    public List<AnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF> lCAPGetPerResMappingByPermissionId(Long permissionId) {
        List<AnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF> result = new ArrayList<>();
        result = lCAPGetPerResMappingByPermissionIdCustomizeServiceMapper.getAnonymousStructure_D99966CE0A06FAAEEADD3A36C43F7DFF(permissionId); 
        return result;
    } 

}
