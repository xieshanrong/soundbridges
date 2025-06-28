package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0BEDB0995BFCA53599844050FD259620; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1C8D1250B6DC21B85363C7974FAD68BD; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.LCAPGetPermissionByRoleIdCustomizeServiceMapper; 

@Service
public class LCAPGetPermissionByRoleIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetPermissionByRoleIdCustomizeServiceMapper lCAPGetPermissionByRoleIdCustomizeServiceMapper;

    public AnonymousStructure_0BEDB0995BFCA53599844050FD259620 lCAPGetPermissionByRoleId(Long roleId, Long page, Long size) {
        List<AnonymousStructure_1C8D1250B6DC21B85363C7974FAD68BD> search = new ArrayList<>();
        List<Long> rolePermissionMappingIdList = new ArrayList<>();
        AnonymousStructure_0BEDB0995BFCA53599844050FD259620 result = new AnonymousStructure_0BEDB0995BFCA53599844050FD259620();
        if (CommonFunctionUtil.hasValue(roleId)) {
            search = lCAPGetPermissionByRoleIdCustomizeServiceMapper.getAnonymousStructure_1C8D1250B6DC21B85363C7974FAD68BD(roleId); 
            if (CommonFunctionUtil.hasValue(search)) {
                rolePermissionMappingIdList = CommonFunctionUtil.listTransform(search, (item) -> item.lCAPRolePerMapping.permissionId); 
                result = CommonFunctionUtil.paginateList(CommonFunctionUtil.listTransform(lCAPGetPermissionByRoleIdCustomizeServiceMapper.getAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(rolePermissionMappingIdList), (item) -> item.lCAPPermission), page, size, AnonymousStructure_0BEDB0995BFCA53599844050FD259620.class); 
            } else {
                result = CommonFunctionUtil.newWithInitiation(new AnonymousStructure_0BEDB0995BFCA53599844050FD259620(), _bean1 -> {
    _bean1.list = CommonFunctionUtil.New(List.class); 
    _bean1.total = 0L; 
} ); 
            } 

        } else {
            result = CommonFunctionUtil.newWithInitiation(new AnonymousStructure_0BEDB0995BFCA53599844050FD259620(), _bean1 -> {
    _bean1.list = CommonFunctionUtil.New(List.class); 
    _bean1.total = 0L; 
} ); 
        } 

        return result;
    } 

}
