package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F1B8FD6090B839880D387515F2A67452; 
import com.defaulttenant.soundbridges.repository.GetVideoWarCustomizeServiceMapper; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetVideoWarCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetVideoWarCustomizeServiceMapper getVideoWarCustomizeServiceMapper;

    public List<AnonymousStructure_F1B8FD6090B839880D387515F2A67452> getVideoWar(String userId) {
        List<AnonymousStructure_F1B8FD6090B839880D387515F2A67452> result = new ArrayList<>();
        result = getVideoWarCustomizeServiceMapper.getAnonymousStructure_F1B8FD6090B839880D387515F2A67452(userId); 
        return result;
    } 

}
