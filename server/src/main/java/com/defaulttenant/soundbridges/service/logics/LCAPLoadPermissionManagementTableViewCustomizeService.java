package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPPermission; 
import com.defaulttenant.soundbridges.domain.structure.LCAPGetPermissionResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_11D41AC9F109E288F56A994747CB1159; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A19CC055966714CE3BD426568310EDD2; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C8EEA7952CEC70E57848E8C341D00109; 
import com.defaulttenant.soundbridges.repository.LCAPLoadPermissionManagementTableViewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPLoadPermissionManagementTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadPermissionManagementTableViewCustomizeServiceMapper lCAPLoadPermissionManagementTableViewCustomizeServiceMapper;

    public AnonymousStructure_A19CC055966714CE3BD426568310EDD2 lCAPLoadPermissionManagementTableView(LCAPPermission filter, Long page, Long size) {
        List<AnonymousStructure_C8EEA7952CEC70E57848E8C341D00109> search = new ArrayList<>();
        LambdaParamWrapper<Map<String, List<AnonymousStructure_C8EEA7952CEC70E57848E8C341D00109>>> perAndRoleMap = new LambdaParamWrapper<>(new HashMap<>());
        AnonymousStructure_11D41AC9F109E288F56A994747CB1159 permissionList = new AnonymousStructure_11D41AC9F109E288F56A994747CB1159();
        AnonymousStructure_A19CC055966714CE3BD426568310EDD2 result = new AnonymousStructure_A19CC055966714CE3BD426568310EDD2();
        search = lCAPLoadPermissionManagementTableViewCustomizeServiceMapper.getAnonymousStructure_C8EEA7952CEC70E57848E8C341D00109(filter); 
        if (Buildins.function().hasValue(search)) {
            perAndRoleMap.param = Buildins.function().listGroupBy(search, (item) -> item.lCAPPermission.name); 
            permissionList = Buildins.function().createListPage(lCAPLoadPermissionManagementTableViewCustomizeServiceMapper.getAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(filter, page, size), lCAPLoadPermissionManagementTableViewCustomizeServiceMapper.countAnonymousStructure_70AACC66D504E9FB99B907A5FDB7E895(filter, page, size).intValue(), AnonymousStructure_11D41AC9F109E288F56A994747CB1159.class); 
            result = Buildins.function().createListPage(Buildins.function().listTransform(permissionList.list, (item) -> Buildins.function().newWithInitiation(new LCAPGetPermissionResultStructure(), _bean1 -> {
    _bean1.roleList = Buildins.function().listTransform(Buildins.function().mapGet(perAndRoleMap.param, item.lCAPPermission.name), (item1) -> item1.lCAPRole); 
    _bean1.permission = item.lCAPPermission; 
} )), permissionList.total, AnonymousStructure_A19CC055966714CE3BD426568310EDD2.class); 
        } else {
            result = Buildins.function().createListPage(Buildins.function().New(List.class), Buildins.function().length(search), AnonymousStructure_A19CC055966714CE3BD426568310EDD2.class); 
        } 

        return result;
    } 

}
