package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE; 
import com.defaulttenant.soundbridges.repository.LCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetDataPermissionIdByRoleIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper lCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper;

    public List<Long> lCAPGetDataPermissionIdByRoleId(Long roleId) {
        List<AnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE> search = new ArrayList<>();
        List<Long> result = new ArrayList<>();
        if (Buildins.function().hasValue(roleId)) {
            search = lCAPGetDataPermissionIdByRoleIdCustomizeServiceMapper.getAnonymousStructure_9F3662E3EF06488B7A9C4A8878E9C4EE(roleId); 
            if (Buildins.function().hasValue(search)) {
                result = Buildins.function().listTransform(search, (item) -> item.lCAPDataPermission.id); 
            } else {
                result = Buildins.function().New(List.class); 
            } 

        } else {
            result = Buildins.function().New(List.class); 
        } 

        return result;
    } 

}
