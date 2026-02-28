package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0481B806CBDD1EED1F21958553624279; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66; 
import com.defaulttenant.soundbridges.repository.DelContentListCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.MaterialDetailEntityService; 
import com.defaulttenant.soundbridges.service.entities.ReadingMaterialCategoryEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelContentListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelContentListCustomizeServiceMapper delContentListCustomizeServiceMapper;

    @Autowired
    private MaterialDetailEntityService materialDetailEntityService;

    @Autowired
    private ReadingMaterialCategoryEntityService readingMaterialCategoryEntityService;

    public Long delContentList(Long dId) {
        List<AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66> list = new ArrayList<>();
        List<Long> delIdList = new ArrayList<>();
        List<AnonymousStructure_0481B806CBDD1EED1F21958553624279> res = new ArrayList<>();
        List<Long> fIdList = new ArrayList<>();
        Long result = 0L;
        list = delContentListCustomizeServiceMapper.getAnonymousStructure_C39ED7CEC5487479E2775D92C703BD66(dId); 
        if ((Buildins.function().length(list).compareTo(0L) > 0)) {
            for (Long index = 0L; index < list.size(); index++) {
                AnonymousStructure_C39ED7CEC5487479E2775D92C703BD66 item = list.get(index.intValue());
                Buildins.function().add(delIdList, item.materialDetail.id);
            } 

            materialDetailEntityService.batchDelete(delIdList);
        } else {
        } 

        result = readingMaterialCategoryEntityService.delete(dId); 
        return result;
    } 

}
