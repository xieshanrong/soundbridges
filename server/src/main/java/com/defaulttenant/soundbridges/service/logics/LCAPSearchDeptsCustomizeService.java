package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3907BED3979E5644F47C01719E0EEE26; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.repository.LCAPSearchDeptsCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPSearchDeptsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPSearchDeptsCustomizeServiceMapper lCAPSearchDeptsCustomizeServiceMapper;

    public AnonymousStructure_3907BED3979E5644F47C01719E0EEE26 lCAPSearchDepts(String name) {
        List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> searchList = new ArrayList<>();
        AnonymousStructure_3907BED3979E5644F47C01719E0EEE26 result = new AnonymousStructure_3907BED3979E5644F47C01719E0EEE26();
        searchList = lCAPSearchDeptsCustomizeServiceMapper.getAnonymousStructure_F9E505C142A6B2F09987EA516634F5CD(name); 
        if ((Buildins.function().length(searchList).compareTo(0L) > 0)) {
            result = Buildins.function().createListPage(Buildins.function().listTransform(searchList, (item) -> item.lCAPDepartment), Buildins.function().length(searchList), AnonymousStructure_3907BED3979E5644F47C01719E0EEE26.class); 
        } else {
        } 

        return result;
    } 

}
