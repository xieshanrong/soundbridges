package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_2304164FD6AE076D32CF9BA45567EDAA; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2; 
import com.defaulttenant.soundbridges.repository.LCAPGetPermissionByRoleIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetPermissionByRoleIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPermissionByRoleIdCustomizeServiceMapper lCAPGetPermissionByRoleIdCustomizeServiceMapper;

    public AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2 lCAPGetPermissionByRoleId(Long roleId, Long page, Long size) {
        List<AnonymousStructure_2304164FD6AE076D32CF9BA45567EDAA> search = new ArrayList<>();
        List<Long> rolePermissionMappingIdList = new ArrayList<>();
        AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2 result = new AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2();
        if (Buildins.function().hasValue(roleId)) {
            search = lCAPGetPermissionByRoleIdCustomizeServiceMapper.getAnonymousStructure_2304164FD6AE076D32CF9BA45567EDAA(roleId); 
            if (Buildins.function().hasValue(search)) {
                rolePermissionMappingIdList = Buildins.function().listTransform(search, (item) -> item.lCAPRolePerMapping.permissionId); 
                result = Buildins.function().paginateList(Buildins.function().listTransform(lCAPGetPermissionByRoleIdCustomizeServiceMapper.getAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(rolePermissionMappingIdList), (item) -> item.lCAPPermission), page, size, AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2.class); 
            } else {
                result = Buildins.function().newWithInitiation(new AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2(), _bean1 -> {
    _bean1.list = Buildins.function().New(List.class); 
    _bean1.total = 0L; 
} ); 
            } 

        } else {
            result = Buildins.function().newWithInitiation(new AnonymousStructure_62AC5658D9060A2ECEDFC1CA35DF16A2(), _bean1 -> {
    _bean1.list = Buildins.function().New(List.class); 
    _bean1.total = 0L; 
} ); 
        } 

        return result;
    } 

}
