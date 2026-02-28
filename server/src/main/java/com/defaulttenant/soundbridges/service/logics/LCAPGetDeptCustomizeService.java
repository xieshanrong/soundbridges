package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.repository.LCAPGetDeptCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetDeptCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDeptCustomizeServiceMapper lCAPGetDeptCustomizeServiceMapper;

    public LCAPDepartment lCAPGetDept(String deptId) {
        List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> searchList = new ArrayList<>();
        LCAPDepartment result = new LCAPDepartment();
        if (Buildins.function().hasValue(deptId)) {
            searchList = lCAPGetDeptCustomizeServiceMapper.getAnonymousStructure_F9E505C142A6B2F09987EA516634F5CD(deptId); 
            if ((Buildins.function().length(searchList).compareTo(0L) > 0)) {
                result = Buildins.function().listHead(searchList).lCAPDepartment; 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
