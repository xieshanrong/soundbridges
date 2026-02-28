package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.repository.GetNovelChapterTotalByNovelIdCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetNovelChapterTotalByNovelIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetNovelChapterTotalByNovelIdCustomizeServiceMapper getNovelChapterTotalByNovelIdCustomizeServiceMapper;

    public Long getNovelChapterTotalByNovelId(Long novelId) {
        Long total = 0L;
        total = Buildins.function().length(getNovelChapterTotalByNovelIdCustomizeServiceMapper.getAnonymousStructure_649E948143876FEB26A5B8037A29C7CB(novelId)); 
        return total;
    } 

}
