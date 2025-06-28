package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B; 
import com.defaulttenant.soundbridges.repository.GetLoginInfoRoleCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetLoginInfoRoleCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetLoginInfoRoleCustomizeServiceMapper getLoginInfoRoleCustomizeServiceMapper;

    public Long getLoginInfoRole(String userId) {
        List<AnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B> list = new ArrayList<>();
        Long result = 0L;
        LCAP_LOGGER.info(CommonFunctionUtil.toString(new StringBuilder().append(CommonFunctionUtil.toString("userId:")).append(CommonFunctionUtil.toString(userId)).toString()));
        list = getLoginInfoRoleCustomizeServiceMapper.getAnonymousStructure_B5031BE337A8E75F153A8EDD97EDE05B(userId); 
        if (((CommonFunctionUtil.notEquals(list, null)) && (CommonFunctionUtil.length(list).compareTo(0L) > 0))) {
            result = CommonFunctionUtil.get(list, 0L).lCAPUserRoleMapping.roleId; 
        } else {
        } 

        return result;
    } 

}
