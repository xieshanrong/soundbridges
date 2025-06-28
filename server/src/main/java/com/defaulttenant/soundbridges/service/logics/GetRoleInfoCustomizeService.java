package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.repository.GetRoleInfoCustomizeServiceMapper; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.domain.entities.LCAPRole; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetRoleInfoCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetRoleInfoCustomizeServiceMapper getRoleInfoCustomizeServiceMapper;

    public Long getRoleInfo() {
        List<LCAPRole> roleList = new ArrayList<>();
        Long result = 0L;
        roleList = CommonFunctionUtil.listTransform(getRoleInfoCustomizeServiceMapper.getAnonymousStructure_70791B893F53C2EFB9E501591763B020(), (item) -> item.lCAPRole); 
        if ((CommonFunctionUtil.length(roleList).compareTo(0L) > 0)) {
            result = CommonFunctionUtil.listHead(roleList).id; 
        } else {
        } 

        return result;
    } 

}
