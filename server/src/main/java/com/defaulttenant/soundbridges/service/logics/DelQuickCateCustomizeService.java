package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF; 
import com.defaulttenant.soundbridges.repository.DelQuickCateCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.QuickCateContentEntityService; 
import com.defaulttenant.soundbridges.service.entities.QuickCateEntityService; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelQuickCateCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelQuickCateCustomizeServiceMapper delQuickCateCustomizeServiceMapper;

    @Autowired
    private QuickCateContentEntityService quickCateContentEntityService;

    @Autowired
    private QuickCateEntityService quickCateEntityService;

    public Boolean delQuickCate(Long cId) {
        List<AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF> list = new ArrayList<>();
        List<AnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D> list1 = new ArrayList<>();
        List<Long> ids = new ArrayList<>();
        Boolean result = false;
        list1 = delQuickCateCustomizeServiceMapper.getAnonymousStructure_6610419D2DD86CE1DEEA300F43788C6D(GlobalContext.getSessionVariable().currentUser); 
        if ((Buildins.function().length(list1).compareTo(1L) > 0)) {
            list = delQuickCateCustomizeServiceMapper.getAnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF(cId); 
            if ((Buildins.function().length(list).compareTo(0L) > 0)) {
                for (Long index = 0L; index < list.size(); index++) {
                    AnonymousStructure_AE1EDA9E7CC929734F800CA9DAB4E5FF item = list.get(index.intValue());
                    Buildins.function().add(ids, item.quickCateContent.id);
                } 

                quickCateContentEntityService.batchDelete(ids);
            } else {
            } 

            quickCateEntityService.delete(cId);
            result = true; 
        } else {
            result = false; 
        } 

        return result;
    } 

}
