package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267; 
import com.defaulttenant.soundbridges.repository.GetLoginInfoRoleCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetLoginInfoRoleCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetLoginInfoRoleCustomizeServiceMapper getLoginInfoRoleCustomizeServiceMapper;

    public Long getLoginInfoRole(String userId) {
        List<AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267> list = new ArrayList<>();
        Long result = 0L;
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("userId:")).append(Buildins.function().toString(userId)).toString()));
        list = getLoginInfoRoleCustomizeServiceMapper.getAnonymousStructure_C1B33B5C38A667CD7DA74841C0965267(userId); 
        if (((Buildins.function().notEquals(list, null)) && (Buildins.function().length(list).compareTo(0L) > 0))) {
            result = Buildins.function().get(list, 0L).lCAPUserRoleMapping.roleId; 
        } else {
        } 

        return result;
    } 

}
