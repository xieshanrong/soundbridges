package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.context.UserContext; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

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
        List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> deptList = new ArrayList<>();
        String rootDeptId = "";
        LCAPUserDeptMapping mapping = new LCAPUserDeptMapping();
        Boolean result = false;
        if ((!Buildins.function().hasValue(user.userId))) {
            user.userId = UserContext.generateUserId(user.userName, Buildins.function().enumItemToText(user.source)); 
        } else {
        } 

        if (Buildins.function().hasValue(user.password)) {
            user.password = UserContext.encryptPassword(user.password); 
        } else {
        } 

        user = lCAPUserService.create(user); 
        deptList = lCAPGetDeptListCustomizeService.lCAPGetDeptList(); 
        if (Buildins.function().hasValue(deptList, user.id, user.userId)) {
            rootDeptId = Buildins.function().listHead(deptList).lCAPDepartment.deptId; 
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
