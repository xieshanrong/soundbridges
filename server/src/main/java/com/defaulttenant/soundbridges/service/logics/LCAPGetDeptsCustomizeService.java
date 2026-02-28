package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3907BED3979E5644F47C01719E0EEE26; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.repository.LCAPGetDeptsCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetDeptsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDeptsCustomizeServiceMapper lCAPGetDeptsCustomizeServiceMapper;

    public AnonymousStructure_3907BED3979E5644F47C01719E0EEE26 lCAPGetDepts(String deptId) {
        List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> childDeptList = new ArrayList<>();
        List<LCAPDepartment> addList = new ArrayList<>();
        AnonymousStructure_3907BED3979E5644F47C01719E0EEE26 result = new AnonymousStructure_3907BED3979E5644F47C01719E0EEE26();
        if (Buildins.function().hasValue(deptId)) {
            childDeptList = lCAPGetDeptsCustomizeServiceMapper.getAnonymousStructure_F9E505C142A6B2F09987EA516634F5CD(deptId); 
            if ((Buildins.function().length(childDeptList).compareTo(0L) > 0)) {
                Buildins.function().addAll(addList, Buildins.function().listTransform(childDeptList, (item) -> item.lCAPDepartment));
                for (Long index = 0L; index < childDeptList.size(); index++) {
                    AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD item = childDeptList.get(index.intValue());
                    Buildins.function().addAll(addList, this.lCAPGetDepts(item.lCAPDepartment.deptId).list);
                } 

                result = Buildins.function().createListPage(addList, Buildins.function().length(addList), AnonymousStructure_3907BED3979E5644F47C01719E0EEE26.class); 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
