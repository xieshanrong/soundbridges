package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1DD39FE63E19093105C074B902335D29; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7A5C3BE553991415E60723AFF3CCA678; 
import com.defaulttenant.soundbridges.repository.GetNovelChaptersMgtCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetNovelChaptersMgtCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetNovelChaptersMgtCustomizeServiceMapper getNovelChaptersMgtCustomizeServiceMapper;

    public List<AnonymousStructure_7A5C3BE553991415E60723AFF3CCA678> getNovelChaptersMgt(Long id) {
        List<AnonymousStructure_1DD39FE63E19093105C074B902335D29> list = new ArrayList<>();
        List<AnonymousStructure_7A5C3BE553991415E60723AFF3CCA678> result = new ArrayList<>();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("测试id:")).append(Buildins.function().toString(id)).append(Buildins.function().toString(",user：")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).toString()));
        result = getNovelChaptersMgtCustomizeServiceMapper.getSql1(GlobalContext.getSessionVariable().currentUser, id); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString(result)).toString()));
        list = getNovelChaptersMgtCustomizeServiceMapper.getAnonymousStructure_1DD39FE63E19093105C074B902335D29(id, GlobalContext.getSessionVariable().currentUser); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString(list)).toString()));
        return result;
    } 

}
