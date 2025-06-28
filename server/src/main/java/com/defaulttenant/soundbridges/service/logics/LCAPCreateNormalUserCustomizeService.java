package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.context.UserContext; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 

@Service
public class LCAPCreateNormalUserCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private LCAPGetDeptListCustomizeService lCAPGetDeptListCustomizeService;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public Boolean lCAPCreateNormalUser(LCAPUser user) {
        List<AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202> deptList = new ArrayList<>();
        String rootDeptId = "";
        LCAPUserDeptMapping mapping = new LCAPUserDeptMapping();
        Boolean result = false;
        if ((!CommonFunctionUtil.hasValue(user.userId))) {
            user.userId = UserContext.generateUserId(user.userName, CommonFunctionUtil.enumItemToText(user.source)); 
        } else {
        } 

        if (CommonFunctionUtil.hasValue(user.password)) {
            user.password = UserContext.encryptPassword(user.password); 
        } else {
        } 

        user = lCAPUserService.create(user); 
        deptList = lCAPGetDeptListCustomizeService.lCAPGetDeptList(); 
        if (CommonFunctionUtil.hasValue(deptList, user.id, user.userId)) {
            rootDeptId = CommonFunctionUtil.listHead(deptList).lCAPDepartment.deptId; 
            mapping.userId = user.userId; 
            mapping.deptId = rootDeptId; 
            mapping.isDeptLeader = 0L; 

            lCAPUserDeptMappingService.create(mapping);
        } else {
        } 

        result = true; 
        return result;
    } 

}
