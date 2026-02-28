package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3907BED3979E5644F47C01719E0EEE26; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.repository.LCAPGetChildDeptsCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetChildDeptsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetChildDeptsCustomizeServiceMapper lCAPGetChildDeptsCustomizeServiceMapper;

    public AnonymousStructure_3907BED3979E5644F47C01719E0EEE26 lCAPGetChildDepts(String deptId) {
        List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> childDeptList = new ArrayList<>();
        AnonymousStructure_3907BED3979E5644F47C01719E0EEE26 result = new AnonymousStructure_3907BED3979E5644F47C01719E0EEE26();
        if (Buildins.function().hasValue(deptId)) {
            childDeptList = lCAPGetChildDeptsCustomizeServiceMapper.getAnonymousStructure_F9E505C142A6B2F09987EA516634F5CD(deptId); 
            if ((Buildins.function().length(childDeptList).compareTo(0L) > 0)) {
                result = Buildins.function().createListPage(Buildins.function().listTransform(childDeptList, (item) -> item.lCAPDepartment), Buildins.function().length(childDeptList), AnonymousStructure_3907BED3979E5644F47C01719E0EEE26.class); 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
