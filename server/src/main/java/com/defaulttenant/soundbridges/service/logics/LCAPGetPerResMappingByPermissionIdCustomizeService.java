package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B52DC2D77F606C0FB00664C43F486E94; 
import com.defaulttenant.soundbridges.repository.LCAPGetPerResMappingByPermissionIdCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetPerResMappingByPermissionIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPerResMappingByPermissionIdCustomizeServiceMapper lCAPGetPerResMappingByPermissionIdCustomizeServiceMapper;

    public List<AnonymousStructure_B52DC2D77F606C0FB00664C43F486E94> lCAPGetPerResMappingByPermissionId(Long permissionId) {
        List<AnonymousStructure_B52DC2D77F606C0FB00664C43F486E94> result = new ArrayList<>();
        result = lCAPGetPerResMappingByPermissionIdCustomizeServiceMapper.getAnonymousStructure_B52DC2D77F606C0FB00664C43F486E94(permissionId); 
        return result;
    } 

}
