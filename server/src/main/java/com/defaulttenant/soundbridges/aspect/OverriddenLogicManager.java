package com.defaulttenant.soundbridges.aspect; 

import com.defaulttenant.soundbridges.service.logics.CreateTokenOverriddenLcap_authCustomizeService; 
import com.defaulttenant.soundbridges.service.logics.GetEntityDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService; 
import com.defaulttenant.soundbridges.service.logics.GetLogicDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService; 
import com.defaulttenant.soundbridges.service.logics.GetLogicPhoneNumberOverriddenAuth_library_wechath5CustomizeService; 
import com.defaulttenant.soundbridges.service.logics.GetUserOverriddenLcap_authCustomizeService; 
import com.defaulttenant.soundbridges.service.logics.RemoveTokenOverriddenLcap_authCustomizeService; 
import com.defaulttenant.soundbridges.service.logics.ReportEntityOverriddenLcap_annotation_data_permissionCustomizeService; 
import com.defaulttenant.soundbridges.service.logics.ReportLogicOverriddenLcap_annotation_data_permissionCustomizeService; 
import com.netease.lowcode.annotation.datapermission.entity.structure.EntityStructure; 
import com.netease.lowcode.annotation.datapermission.logic.structure.LogicStructure; 
import com.netease.lowcode.auth.domain.LCAPUser; 
import java.util.List; 
import javax.annotation.Resource; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.stereotype.Service; 

/**
 * Overridden Help Class
 */
@Service
public class OverriddenLogicManager {

    private final Logger log = LoggerFactory.getLogger(OverriddenLogicManager.class);

    @Resource
    private GetLogicPhoneNumberOverriddenAuth_library_wechath5CustomizeService getLogicPhoneNumberOverriddenAuth_library_wechath5CustomizeService;

    @Resource
    private GetLogicDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService getLogicDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService;

    @Resource
    private ReportLogicOverriddenLcap_annotation_data_permissionCustomizeService reportLogicOverriddenLcap_annotation_data_permissionCustomizeService;

    @Resource
    private GetEntityDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService getEntityDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService;

    @Resource
    private ReportEntityOverriddenLcap_annotation_data_permissionCustomizeService reportEntityOverriddenLcap_annotation_data_permissionCustomizeService;

    @Resource
    private RemoveTokenOverriddenLcap_authCustomizeService removeTokenOverriddenLcap_authCustomizeService;

    @Resource
    private CreateTokenOverriddenLcap_authCustomizeService createTokenOverriddenLcap_authCustomizeService;

    @Resource
    private GetUserOverriddenLcap_authCustomizeService getUserOverriddenLcap_authCustomizeService;

    public Object execute(String className, String methodName, Object... args) {
        log.info("OverriddenLogicManager execute: className={},methodName={}", className, methodName);
        if ("getLogicPhoneNumberOverriddenAuth_library_wechath5CustomizeService".equals(className) && "getLogicPhoneNumberOverriddenAuth_library_wechath5".equals(methodName)) {
            return getLogicPhoneNumberOverriddenAuth_library_wechath5CustomizeService.getLogicPhoneNumberOverriddenAuth_library_wechath5((String) args[0]);
        } 

        if ("getLogicDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService".equals(className) && "getLogicDataPermissionsOverriddenLcap_annotation_data_permission".equals(methodName)) {
            return getLogicDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService.getLogicDataPermissionsOverriddenLcap_annotation_data_permission((List<String>) args[0]);
        } 

        if ("reportLogicOverriddenLcap_annotation_data_permissionCustomizeService".equals(className) && "reportLogicOverriddenLcap_annotation_data_permission".equals(methodName)) {
            return reportLogicOverriddenLcap_annotation_data_permissionCustomizeService.reportLogicOverriddenLcap_annotation_data_permission((List<LogicStructure>) args[0]);
        } 

        if ("getEntityDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService".equals(className) && "getEntityDataPermissionsOverriddenLcap_annotation_data_permission".equals(methodName)) {
            return getEntityDataPermissionsOverriddenLcap_annotation_data_permissionCustomizeService.getEntityDataPermissionsOverriddenLcap_annotation_data_permission((List<String>) args[0]);
        } 

        if ("reportEntityOverriddenLcap_annotation_data_permissionCustomizeService".equals(className) && "reportEntityOverriddenLcap_annotation_data_permission".equals(methodName)) {
            return reportEntityOverriddenLcap_annotation_data_permissionCustomizeService.reportEntityOverriddenLcap_annotation_data_permission((List<EntityStructure>) args[0]);
        } 

        if ("removeTokenOverriddenLcap_authCustomizeService".equals(className) && "removeTokenOverriddenLcap_auth".equals(methodName)) {
            return removeTokenOverriddenLcap_authCustomizeService.removeTokenOverriddenLcap_auth();
        } 

        if ("createTokenOverriddenLcap_authCustomizeService".equals(className) && "createTokenOverriddenLcap_auth".equals(methodName)) {
            return createTokenOverriddenLcap_authCustomizeService.createTokenOverriddenLcap_auth((LCAPUser) args[0]);
        } 

        if ("getUserOverriddenLcap_authCustomizeService".equals(className) && "getUserOverriddenLcap_auth".equals(methodName)) {
            return getUserOverriddenLcap_authCustomizeService.getUserOverriddenLcap_auth();
        } 

        return null;

    } 

}
