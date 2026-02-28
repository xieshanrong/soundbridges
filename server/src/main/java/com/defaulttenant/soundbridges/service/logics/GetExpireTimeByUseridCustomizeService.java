package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591; 
import com.defaulttenant.soundbridges.repository.GetExpireTimeByUseridCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetExpireTimeByUseridCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetExpireTimeByUseridCustomizeServiceMapper getExpireTimeByUseridCustomizeServiceMapper;

    public Boolean getExpireTimeByUserid(String userId) {
        List<AnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591> res = new ArrayList<>();
        Boolean result = false;
        res = getExpireTimeByUseridCustomizeServiceMapper.getAnonymousStructure_C626CACBC58BA06887EEAAA70FAD3591(userId); 
        if (Buildins.function().hasValue(res)) {
            result = true; 
        } else {
            result = false; 
        } 

        return result;
    } 

}
