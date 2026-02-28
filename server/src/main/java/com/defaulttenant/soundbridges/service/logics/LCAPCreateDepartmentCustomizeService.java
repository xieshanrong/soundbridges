package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.service.entities.LCAPDepartmentService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPCreateDepartmentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPDepartmentService lCAPDepartmentService;

    public void lCAPCreateDepartment(LCAPDepartment department) {
        if ((!Buildins.function().hasValue(department.id))) {
            lCAPDepartmentService.create(department);
        } else {
        } 

        return ;
    } 

}
