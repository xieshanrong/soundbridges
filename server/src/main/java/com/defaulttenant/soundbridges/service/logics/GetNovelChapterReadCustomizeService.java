package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1; 
import com.defaulttenant.soundbridges.repository.GetNovelChapterReadCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetNovelChapterReadCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetNovelChapterReadCustomizeServiceMapper getNovelChapterReadCustomizeServiceMapper;

    public AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1 getNovelChapterRead(Long novelChapterId) {
        List<AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1> list = new ArrayList<>();
        AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1 result = new AnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1();
        list = getNovelChapterReadCustomizeServiceMapper.getAnonymousStructure_1AFDE41899B609758CEE0F8E43277CE1(novelChapterId, GlobalContext.getSessionVariable().currentUser); 
        if (Buildins.function().hasValue(list)) {
            result = Buildins.function().get(list, 0L); 
        } else {
        } 

        return result;
    } 

}
