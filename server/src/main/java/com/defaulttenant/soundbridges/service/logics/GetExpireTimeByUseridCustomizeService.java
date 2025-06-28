package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.repository.GetExpireTimeByUseridCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class GetExpireTimeByUseridCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetExpireTimeByUseridCustomizeServiceMapper getExpireTimeByUseridCustomizeServiceMapper;

    public Boolean getExpireTimeByUserid(String userId) {
        List<AnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138> res = new ArrayList<>();
        Boolean result = false;
        res = getExpireTimeByUseridCustomizeServiceMapper.getAnonymousStructure_77099D2E65E5815F41E8F5A3D2D84138(userId); 
        if (CommonFunctionUtil.hasValue(res)) {
            result = true; 
        } else {
            result = false; 
        } 

        return result;
    } 

}
