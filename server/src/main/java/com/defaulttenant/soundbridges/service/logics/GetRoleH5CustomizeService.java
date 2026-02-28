package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.domain.structure.RoleInfoDataStructure; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.stereotype.Service; 

@Service
public class GetRoleH5CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    public RoleInfoDataStructure getRoleH5(LCAPRole roleInfo) {
        RoleInfoDataStructure result = new RoleInfoDataStructure();
        if (Buildins.function().hasValue(roleInfo.id)) {
            result.id = roleInfo.id; 
        } else {
        } 

        if (Buildins.function().hasValue(roleInfo.uuid)) {
            result.uuid = roleInfo.uuid; 
        } else {
        } 

        if (Buildins.function().hasValue(roleInfo.name)) {
            result.roleName = roleInfo.name; 
        } else {
        } 

        return result;
    } 

}
