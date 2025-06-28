package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.repository.LCAPSearchDeptsCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0897AFAA83AFC224C278930E426A5B0C; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202; 

@Service
public class LCAPSearchDeptsCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPSearchDeptsCustomizeServiceMapper lCAPSearchDeptsCustomizeServiceMapper;

    public AnonymousStructure_0897AFAA83AFC224C278930E426A5B0C lCAPSearchDepts(String name) {
        List<AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202> searchList = new ArrayList<>();
        AnonymousStructure_0897AFAA83AFC224C278930E426A5B0C result = new AnonymousStructure_0897AFAA83AFC224C278930E426A5B0C();
        searchList = lCAPSearchDeptsCustomizeServiceMapper.getAnonymousStructure_FF3D47421C85AD91C2FDAE6821984202(name); 
        if ((CommonFunctionUtil.length(searchList).compareTo(0L) > 0)) {
            result = CommonFunctionUtil.createListPage(CommonFunctionUtil.listTransform(searchList, (item) -> item.lCAPDepartment), CommonFunctionUtil.length(searchList), AnonymousStructure_0897AFAA83AFC224C278930E426A5B0C.class); 
        } else {
        } 

        return result;
    } 

}
