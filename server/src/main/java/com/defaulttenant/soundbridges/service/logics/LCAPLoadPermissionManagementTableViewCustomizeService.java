package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.HashMap; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.repository.LCAPLoadPermissionManagementTableViewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import java.util.Map; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.domain.structure.LCAPGetPermissionResultStructure; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D5C9C5DD94C4E7386BEED9E75D0F06FA; 
import com.defaulttenant.soundbridges.domain.entities.LCAPPermission; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6BA326473ABCE1D47D16FA8EDBA33335; 

@Service
public class LCAPLoadPermissionManagementTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadPermissionManagementTableViewCustomizeServiceMapper lCAPLoadPermissionManagementTableViewCustomizeServiceMapper;

    public AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893 lCAPLoadPermissionManagementTableView(LCAPPermission filter, Long page, Long size) {
        List<AnonymousStructure_6BA326473ABCE1D47D16FA8EDBA33335> search = new ArrayList<>();
        LambdaParamWrapper<Map<String, List<AnonymousStructure_6BA326473ABCE1D47D16FA8EDBA33335>>> perAndRoleMap = new LambdaParamWrapper<>(new HashMap<>());
        AnonymousStructure_D5C9C5DD94C4E7386BEED9E75D0F06FA permissionList = new AnonymousStructure_D5C9C5DD94C4E7386BEED9E75D0F06FA();
        AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893 result = new AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893();
        search = lCAPLoadPermissionManagementTableViewCustomizeServiceMapper.getAnonymousStructure_6BA326473ABCE1D47D16FA8EDBA33335(filter); 
        if (CommonFunctionUtil.hasValue(search)) {
            perAndRoleMap.param = CommonFunctionUtil.listGroupBy(search, (item) -> item.lCAPPermission.name); 
            permissionList = CommonFunctionUtil.createListPage(lCAPLoadPermissionManagementTableViewCustomizeServiceMapper.getAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(filter, page, size), lCAPLoadPermissionManagementTableViewCustomizeServiceMapper.countAnonymousStructure_92F2372792A8A12DF53175B7AD25D2FD(filter, page, size).intValue(), AnonymousStructure_D5C9C5DD94C4E7386BEED9E75D0F06FA.class); 
            result = CommonFunctionUtil.createListPage(CommonFunctionUtil.listTransform(permissionList.list, (item) -> CommonFunctionUtil.newWithInitiation(new LCAPGetPermissionResultStructure(), _bean1 -> {
    _bean1.roleList = CommonFunctionUtil.listTransform(CommonFunctionUtil.mapGet(perAndRoleMap.param, item.lCAPPermission.name), (item1) -> item1.lCAPRole); 
    _bean1.permission = item.lCAPPermission; 
} )), permissionList.total, AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893.class); 
        } else {
            result = CommonFunctionUtil.createListPage(CommonFunctionUtil.New(List.class), CommonFunctionUtil.length(search), AnonymousStructure_C80044F52C20800A3A9EBD1CF1E9B893.class); 
        } 

        return result;
    } 

}
