package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.NovelChaptersEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_649E948143876FEB26A5B8037A29C7CB; 
import com.defaulttenant.soundbridges.repository.GetNovelChapterBySort_ytCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetNovelChapterBySort_ytCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetNovelChapterBySort_ytCustomizeServiceMapper getNovelChapterBySort_ytCustomizeServiceMapper;

    public NovelChaptersEntity getNovelChapterBySort_yt(String sort, Long chapterId) {
        List<AnonymousStructure_649E948143876FEB26A5B8037A29C7CB> dataList = new ArrayList<>();
        NovelChaptersEntity result = new NovelChaptersEntity();
        dataList = getNovelChapterBySort_ytCustomizeServiceMapper.getAnonymousStructure_649E948143876FEB26A5B8037A29C7CB(chapterId, sort); 
        if (Buildins.function().hasValue(dataList)) {
            result = Buildins.function().get(dataList, 0L).novelChapters; 
        } else {
        } 

        return result;
    } 

}
