package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.repository.LCAPGetDeptListCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetDeptListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDeptListCustomizeServiceMapper lCAPGetDeptListCustomizeServiceMapper;

    public List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> lCAPGetDeptList() {
        List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> result = new ArrayList<>();
        result = lCAPGetDeptListCustomizeServiceMapper.getAnonymousStructure_F9E505C142A6B2F09987EA516634F5CD(); 
        return result;
    } 

}
