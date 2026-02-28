package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.QueryNovelContentLengthCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class QueryNovelContentLengthCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private QueryNovelContentLengthCustomizeServiceMapper queryNovelContentLengthCustomizeServiceMapper;

    public Long queryNovelContentLength(Long novelId) {
        Long result = 0L;
        result = Buildins.function().length(queryNovelContentLengthCustomizeServiceMapper.getAnonymousStructure_1AECE38821558C97073F0EAF91CF3DF4(novelId)); 
        return result;
    } 

}
